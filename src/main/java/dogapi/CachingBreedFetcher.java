package dogapi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * This BreedFetcher caches fetch request results to improve performance and
 * lessen the load on the underlying data source. An implementation of BreedFetcher
 * must be provided. The number of calls to the underlying fetcher are recorded.
 *
 * If a call to getSubBreeds produces a BreedNotFoundException, then it is NOT cached
 * in this implementation. The provided tests check for this behaviour.
 *
 * The cache maps the name of a breed to its list of sub breed names.
 */
public class CachingBreedFetcher implements BreedFetcher {
    // Task 2: Complete this class
    private int callsMade = 0;
    private final BreedFetcher delegate;
    private final Map<String, List<String>> cache;

    public CachingBreedFetcher(BreedFetcher fetcher) {
        this.delegate = fetcher;
        this.cache = new HashMap<>();
    }

    @Override
    // Task 4: Add throws clause
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException {
        if (cache.containsKey(breed)) {
            return cache.get(breed);
        }

        try {
            callsMade++;
            List<String> subBreeds = delegate.getSubBreeds(breed);
            cache.put(breed, subBreeds);
            return subBreeds;
        } catch (BreedNotFoundException e) {
            // Per instructions, do not cache exceptions
            throw e;
        }
    }

    public int getCallsMade() {
        return callsMade;
    }
}