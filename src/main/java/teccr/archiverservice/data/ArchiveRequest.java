package teccr.archiverservice.data;

import lombok.Data;

@Data
public class ArchiveRequest {

    private String category;
    private String id;
    private String content;
}
