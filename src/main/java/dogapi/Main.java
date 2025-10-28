package dogapi;

// Task 4: Add import for the nested exception
import dogapi.BreedFetcher.BreedNotFoundException;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        String breed = "hound";
        BreedFetcher breedFetcher = new CachingBreedFetcher(new BreedFetcherForLocalTesting());
        int result = getNumberOfSubBreeds(breed, breedFetcher);
        System.out.println(breed + " has " + result + " sub breeds");

        breed = "cat";
        result = getNumberOfSubBreeds(breed, breedFetcher);
        System.out.println(breed + " has " + result + " sub breeds");
    }

    /**
     * Return the number of sub breeds that the given dog breed has according to the
     * provided fetcher.
     * @param breed the name of the dog breed
     * @param breedFetcher the breedFetcher to use
     * @return the number of sub breeds. Zero should be returned if there are no sub breeds
     * returned by the fetcher
     */
    public static int getNumberOfSubBreeds(String breed, BreedFetcher breedFetcher) {
        // Task 3: Implement this method
        try {
            // This call now requires a try/catch (Task 4)
            List<String> subBreeds = breedFetcher.getSubBreeds(breed);
            return subBreeds.size();
        } catch (BreedNotFoundException e) {
            // Per documentation, return 0 if breed is not found
            return 0;
        }
    }
}