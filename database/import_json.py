import json
import sqlite3
import sys
from pathlib import Path

BASE_DIR = Path(__file__).resolve().parent
JSON_PATH = Path(sys.argv[1]) if len(sys.argv) > 1 else BASE_DIR.parent / "data" / "database.json"
DB_PATH = Path(sys.argv[2]) if len(sys.argv) > 2 else BASE_DIR / "studio.db"

TABLES = [
    ("CLIENT", "client", ["client_id", "client_name", "contact_info"]),
    ("PRICE_LIST", "price_list", ["price_id", "asset_type", "complexity", "base_price"]),
    ("ORDER_STAGE", "order_stage", ["stage_id", "stage_name", "stage_description"]),
    ("ORDER", "customer_order", ["order_id", "client_id", "price_id", "stage_id", "quantity",
                                 "unit_price", "total_price", "order_date", "deadline", "status"]),
    ("THREE_D_ASSET", "three_d_asset", ["asset_id", "order_id", "asset_name", "directory_path"]),
    ("CHECK", "asset_check", ["check_id", "asset_id", "check_date", "overall_status"]),
    ("FILE", "stored_file", ["file_id", "check_id", "file_name", "extension", "size_bytes"]),
    ("CRITERION", "criterion", ["criterion_id", "criterion_name", "criterion_description"]),
    ("CHECK_RESULT", "check_result", ["result_id", "check_id", "criterion_id",
                                      "result_status", "comment"]),
]


def main():
    data = json.loads(JSON_PATH.read_text(encoding="utf-8"))

    if DB_PATH.exists():
        DB_PATH.unlink()

    conn = sqlite3.connect(DB_PATH)
    conn.execute("PRAGMA foreign_keys = ON")
    conn.executescript((BASE_DIR / "schema.sql").read_text(encoding="utf-8"))

    try:
        for section, table, columns in TABLES:
            for record in data.get(section, []):
                values = [record.get(column) for column in columns]
                values = [int(v) if isinstance(v, bool) else v for v in values]
                placeholders = ", ".join("?" for _ in columns)
                try:
                    conn.execute(
                        f"INSERT INTO {table} ({', '.join(columns)}) VALUES ({placeholders})",
                        values)
                except sqlite3.IntegrityError as error:
                    print(f"ОШИБКА в таблице {table}: {error}")
                    print(f"  запись: {record}")
                    conn.rollback()
                    conn.close()
                    DB_PATH.unlink()
                    sys.exit(1)
        conn.commit()
    finally:
        try:
            conn.close()
        except sqlite3.ProgrammingError:
            pass

    conn = sqlite3.connect(DB_PATH)
    print(f"База создана: {DB_PATH}")
    for _, table, _ in TABLES:
        count = conn.execute(f"SELECT COUNT(*) FROM {table}").fetchone()[0]
        print(f"  {table:15} {count} зап.")
    conn.close()


if __name__ == "__main__":
    main()
