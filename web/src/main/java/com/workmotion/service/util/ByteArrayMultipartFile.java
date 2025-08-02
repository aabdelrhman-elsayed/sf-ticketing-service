package com.workmotion.service.util;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import lombok.Value;
import org.springframework.web.multipart.MultipartFile;

@Value
public class ByteArrayMultipartFile implements MultipartFile {
  String fileName;
  String contentType;
  byte[] bytes;

  public boolean isEmpty() {
    return bytes.length == 0;
  }

  public long getSize() {
    return bytes.length;
  }

  public InputStream getInputStream() {
    return new ByteArrayInputStream(this.bytes);
  }

  public void transferTo(File destination) throws IOException {
    try (FileOutputStream outputStream = new FileOutputStream(destination)) {
      outputStream.write(this.bytes);
    }
  }

  public String getName() {
    return fileName;
  }

  public String getOriginalFilename() {
    return fileName;
  }

  public String getContentType() {
    return this.contentType;
  }

  public byte[] getBytes() {
    return this.bytes;
  }
}
