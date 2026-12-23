package com.movies.movies.controllers;

import com.movies.movies.entities.DirectorEntity;
import com.movies.movies.exceptions.DirectorNotFoundException;
import com.movies.movies.models.Director;
import com.movies.movies.models.DirectorToSave;
import com.movies.movies.models.Error;
import com.movies.movies.services.DirectorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Directors API")
@RestController
@RequestMapping("/directors")
public class DirectorController {

    @Autowired
    private DirectorService directorService;

    // GET ALL
    @Operation(summary = "Get directors list", description = "Get directors list")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Directors list",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = Director.class))))
    })
    @GetMapping
    public List<Director> getDirectorsList() {
        return this.directorService.getDirectorsList();
    }

    // GET ONE
    @Operation(summary = "Get one director", description = "Get one director")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Director",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Director.class))),
            @ApiResponse(responseCode = "404", description = "Director does not be found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = com.movies.movies.models.Error.class)))
    })
    @GetMapping("/{id}")
    public Director getDirector(@PathVariable int id) {
        return this.directorService.getDirector(id);
    }

    // POST
    @Operation(summary = "Create a director", description = "Create a director")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Add a director",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Director.class))),
            @ApiResponse(responseCode = "400", description = "Director already exists",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Error.class)))
    })
    @PostMapping
    public Director postDirector(@RequestBody @Valid DirectorToSave directorToSave) {
        return this.directorService.createDirector(directorToSave);
    }

    // PUT
    @Operation(summary = "Update a director", description = "Update director")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Director is updated",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = Director.class))),
            @ApiResponse(responseCode = "400", description = "Director name already exists",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Error.class))),
        @ApiResponse(responseCode = "404", description = "Director does not be found",
                content = @Content(mediaType = "application/json",
                        schema = @Schema(implementation = Error.class)))
    })
    @PutMapping("/{id}")
    public Director putDirector(@PathVariable int id, @RequestBody @Valid DirectorToSave directorToSave) {
        return this.directorService.updateDirector(id, directorToSave);
    }

    // DELETE
    @Operation(summary = "Delete a director", description = "Delete director")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Director is deleted",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Director.class))),
            @ApiResponse(responseCode = "404", description = "Director does not be found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Error.class)))
    })
    @DeleteMapping("/{id}")
    public void deleteDirector(@PathVariable int id) {
        this.directorService.deleteDirector(id);
    }
}
