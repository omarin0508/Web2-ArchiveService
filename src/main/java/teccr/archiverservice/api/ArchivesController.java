package teccr.archiverservice.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import teccr.archiverservice.data.ArchiveRequest;
import teccr.archiverservice.service.ArchiveService;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/archives")
public class ArchivesController {

    private final ArchiveService archiveService;

    public ArchivesController(ArchiveService archiveService) {
        this.archiveService = archiveService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void archiveContent(@RequestBody ArchiveRequest request) {
        try {
            archiveService.archiveContent(request.getCategory(), request.getId(), request.getContent());
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to archive content", e);
        }
    }
}
