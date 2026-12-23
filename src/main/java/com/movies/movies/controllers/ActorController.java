package com.movies.movies.controllers;

import com.movies.movies.models.Actor;
import com.movies.movies.models.ActorToSave;
import com.movies.movies.models.Error;
import com.movies.movies.services.ActorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Actors API")
@RestController
@RequestMapping("/actors")
public class ActorController {
    @Autowired
    private ActorService actorService;

    @Operation(summary = "Get actors list", description = "Get actors list")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "All actors",
                    content = @Content(mediaType = "application/json",
                            array = @ArraySchema(schema = @Schema(implementation = Actor.class)))),
    })
    @GetMapping
    public List<Actor> getAllActors() {
        return this.actorService.getActorsList();
    }

    @Operation(summary = "Get one actor", description = "Get one actor")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "One actor",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Actor.class))),
            @ApiResponse(responseCode = "404", description = "Actor does not be found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Error.class)))
    })
    @GetMapping("/{id}")
    public Actor getActor(@PathVariable int id) {
        return this.actorService.getActor(id);
    }

    @Operation(summary = "Create an actor", description = "Create an actor")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actor is created",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Actor.class))),
            @ApiResponse(responseCode = "400", description = "Actor already exists",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Error.class))),
    })
    @PostMapping
    public Actor createActor(@RequestBody @Valid ActorToSave actorToSave) {
        return this.actorService.createActor(actorToSave);
    }

    @Operation(summary = "Update an actor", description = "Update an actor")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actor was been updated",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Actor.class))),
            @ApiResponse(responseCode = "400", description = "Actor name already exists",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Error.class))),
            @ApiResponse(responseCode = "404", description = "Actor does not be found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Error.class)))
    })
    @PutMapping("/{id}")
    public Actor updateActor(@PathVariable int id, @RequestBody @Valid ActorToSave actorToSave) {
        return this.actorService.updateActor(id, actorToSave);
    }

    @Operation(summary = "Delete an actor", description = "Delete an actor")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Actor was been deleted",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Actor.class))),
            @ApiResponse(responseCode = "404", description = "Actor does not be found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Error.class)))
    })
    @DeleteMapping("/{id}")
    public void deleteActor(@PathVariable int id) {
        this.actorService.deleteActor(id);
    }
}
