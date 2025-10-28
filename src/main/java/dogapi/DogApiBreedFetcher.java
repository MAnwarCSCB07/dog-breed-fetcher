package dogapi;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * BreedFetcher implementation that relies on the dog.ceo API.
 * Note that all failures get reported as BreedNotFoundException
 * exceptions to align with the requirements of the BreedFetcher interface.
 */
public class DogApiBreedFetcher implements BreedFetcher {
    private final OkHttpClient client = new OkHttpClient();

    /**
     * Fetch the list of sub breeds for the given breed from the dog.ceo API.
     * @param breed the breed to fetch sub breeds for
     * @return list of sub breeds for the given breed
     * @throws BreedNotFoundException if the breed does not exist (or if the API call fails for any reason)
     */
    @Override
    // Task 4: Add throws clause
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException {
        // Task 1: Complete this method
        String url = "https://dog.ceo/api/breed/" + breed + "/list";

        Request request = new Request.Builder()
                .url(url)
                .build();

        try (Response response = client.newCall(request).execute()) {

            if (!response.isSuccessful()) {
                throw new BreedNotFoundException("API call failed for breed: " + breed + " (HTTP status " + response.code() + ")");
            }

            String responseBody = response.body().string();
            JSONObject json = new JSONObject(responseBody);
            String status = json.getString("status");

            if (!"success".equals(status)) {
                throw new BreedNotFoundException("API reported error for breed: " + breed + " - " + json.getString("message"));
            }

            JSONArray subBreedsArray = json.getJSONArray("message");
            List<String> subBreedsList = new ArrayList<>();

            for (int i = 0; i < subBreedsArray.length(); i++) {
                subBreedsList.add(subBreedsArray.getString(i));
            }

            return subBreedsList;

        } catch (IOException | JSONException e) {
            throw new BreedNotFoundException("Failed to fetch or parse sub-breeds for: " + breed, e);
        }
    }
}