package com.movies.movies.services;

import com.movies.movies.entities.DirectorEntity;
import com.movies.movies.entities.DirectorEntityList;
import com.movies.movies.exceptions.DirectorNotFoundException;
import com.movies.movies.models.Director;
import com.movies.movies.repositories.DirectorRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

public class DirectorServiceTest {
    @Mock
    private DirectorRepository directorRepository;

    private DirectorService directorService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        directorService = new DirectorService(directorRepository);
    }

    @Test
    public void shouldReturnAllDirectors() {
        // Given
        Mockito.when(directorRepository.findAll()).thenReturn(DirectorEntityList.ALL);

        // When
        List<Director> allDirectors = directorService.getDirectorsList();

        // Then
        Assertions.assertThat(allDirectors)
                .extracting("lastName")
                .containsExactly("Bidon", "Factice", "Exemple");
    }

    @Test
    public void shouldRetrieveDirector() {
        // Given
        int id = 1;
        Mockito.when(directorRepository.findById(id)).thenReturn(Optional.of(DirectorEntityList.BRUNO_FACTICE));

        // When
        Director retrievedDirector = directorService.getDirector(id);

        // Then
        Assertions.assertThat(retrievedDirector.firstName()).isEqualTo("Bruno");
        Assertions.assertThat(retrievedDirector.lastName()).isEqualTo("Factice");
    }

    @Test
    public void shouldFailToRetrieve_WhenDirectorDoesNotExist() {
        // Given
        int unknownDirector = 999999999;

        Mockito.when(directorRepository.findById(unknownDirector)).thenReturn(Optional.empty());

        // When / Then
        Exception exception = org.junit.jupiter.api.Assertions.assertThrows(DirectorNotFoundException.class, () -> {
            directorService.getDirector(unknownDirector);
        });
        Assertions.assertThat(exception.getMessage()).isEqualTo(("Director with ID " + unknownDirector + " does not be found"));
    }
}
