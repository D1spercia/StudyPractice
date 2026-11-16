package org.example.service.check;

public class FileInfo {

    private final String name;
    private final String extension;
    private final long size;

    public FileInfo(String name, String extension, long size) {
        this.name = name;
        this.extension = extension;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public String getExtension() {
        return extension;
    }

    public long getSize() {
        return size;
    }
}
