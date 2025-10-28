package dogapi;

import java.util.List;

public interface BreedFetcher {
    /**
     * Fetch the list of sub breeds for the given breed.
     * @param breed the breed to fetch sub breeds for
     * @return list of sub breeds for the given breed
     * @throws BreedNotFoundException if the breed does not exist
     */
    // Task 4: Add throws clause
    List<String> getSubBreeds(String breed) throws BreedNotFoundException;

    /**
     * Exception for when a breed cannot be found.
     */
    // Task 4: Change from RuntimeException to Exception
    class BreedNotFoundException extends Exception {
        public BreedNotFoundException(String message) {
            super(message);
        }

        public BreedNotFoundException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}