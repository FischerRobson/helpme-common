package com.helpme.common.amqp;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class FileChunkMessage {
    private String ticketId;
    private String fileId;
    private int chunkNumber;
    private int totalChunks;
    private byte[] chunkData;
    private String fileName;
    private String contentType;
}
