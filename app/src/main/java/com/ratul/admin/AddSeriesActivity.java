package com.ratul.admin;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.Typeface;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.*;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.bumptech.glide.Glide;
import com.github.angads25.filepicker.*;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.button.*;
import com.google.android.material.textfield.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonElement;

public class AddSeriesActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String fontName = "";
	private String typeace = "";
	private String Api_key = "";
	private double ID = 0;
	private String seasons = "";
	private HashMap<String, Object> resultMap = new HashMap<>();
	private String PushKey = "";
	private String EpisodesStoring = "";
	private HashMap<String, Object> map = new HashMap<>();
	private double number_Seasons = 0;
	private double current_Season = 0;
	private String Key = "";
	private String tmdbID = "";
	private HashMap<String, Object> notification_Map = new HashMap<>();
	private String onSuccess = "";
	private String onError = "";
	private String accessToken = "";
	private String accessTokenError = "";
	private String ProjectID = "";
	private HashMap<String, Object> logo_Map = new HashMap<>();
	private double num_Logo = 0;
	private String deleteKey = "";
	private String Link = "";
	
	private ArrayList<HashMap<String, Object>> series_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> allEpisodesArray = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> logo_Listmap = new ArrayList<>();
	
	private LinearLayout linear_background;
	private LinearLayout linear_logobar;
	private ScrollView vscroll_main;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private ImageView imageview1;
	private TextView textview_m;
	private TextView textview_o;
	private TextView textview_v;
	private TextView textview_i;
	private TextView textview_e;
	private TextView textview_1;
	private LinearLayout linear_base;
	private TextView textview_Account;
	private LinearLayout linear_search;
	private LinearLayout linear_progress;
	private RecyclerView recyclerview_series;
	private TextInputLayout textinputlayout_seriesName;
	private TextInputLayout textinputlayout_tmdbID;
	private MaterialButton materialbutton_search;
	private EditText edittext_seriesName;
	private EditText edittext_tmdbID;
	private ProgressBar progressbar_episodes;
	private TextView textview_progress;
	
	private SharedPreferences Keys;
	private RequestNetwork Tmdb_Series_Name;
	private RequestNetwork.RequestListener _Tmdb_Series_Name_request_listener;
	private RequestNetwork Tmdb_Series_ID;
	private RequestNetwork.RequestListener _Tmdb_Series_ID_request_listener;
	private DatabaseReference Series = _firebase.getReference("Series");
	private ChildEventListener _Series_child_listener;
	private AlertDialog.Builder d;
	private RequestNetwork Tmdb_Get_Episodes;
	private RequestNetwork.RequestListener _Tmdb_Get_Episodes_request_listener;
	private Intent intent = new Intent();
	private SharedPreferences Activity_Switch;
	private DatabaseReference Episodes = _firebase.getReference("Episodes");
	private ChildEventListener _Episodes_child_listener;
	private  dynamic;
	private OnCompleteListener cloudMessage_onCompleteListener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.add_series);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_background = findViewById(R.id.linear_background);
		linear_logobar = findViewById(R.id.linear_logobar);
		vscroll_main = findViewById(R.id.vscroll_main);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		imageview1 = findViewById(R.id.imageview1);
		textview_m = findViewById(R.id.textview_m);
		textview_o = findViewById(R.id.textview_o);
		textview_v = findViewById(R.id.textview_v);
		textview_i = findViewById(R.id.textview_i);
		textview_e = findViewById(R.id.textview_e);
		textview_1 = findViewById(R.id.textview_1);
		linear_base = findViewById(R.id.linear_base);
		textview_Account = findViewById(R.id.textview_Account);
		linear_search = findViewById(R.id.linear_search);
		linear_progress = findViewById(R.id.linear_progress);
		recyclerview_series = findViewById(R.id.recyclerview_series);
		textinputlayout_seriesName = findViewById(R.id.textinputlayout_seriesName);
		textinputlayout_tmdbID = findViewById(R.id.textinputlayout_tmdbID);
		materialbutton_search = findViewById(R.id.materialbutton_search);
		edittext_seriesName = findViewById(R.id.edittext_seriesName);
		edittext_tmdbID = findViewById(R.id.edittext_tmdbID);
		progressbar_episodes = findViewById(R.id.progressbar_episodes);
		textview_progress = findViewById(R.id.textview_progress);
		Keys = getSharedPreferences("Keys", Activity.MODE_PRIVATE);
		Tmdb_Series_Name = new RequestNetwork(this);
		Tmdb_Series_ID = new RequestNetwork(this);
		d = new AlertDialog.Builder(this);
		Tmdb_Get_Episodes = new RequestNetwork(this);
		Activity_Switch = getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		
		materialbutton_search.setOnClickListener(_v -> {
			if (edittext_seriesName.getText().toString().equals("")) {
				if (edittext_tmdbID.getText().toString().equals("")) {
					SketchwareUtil.showMessage(getApplicationContext(), "Series ID Is Required");
				} else {
					Tmdb_Series_ID.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/tv/".concat(edittext_tmdbID.getText().toString().concat("?api_key=".concat(Api_key.concat("&append_to_response=images,credits,videos")))), "", _Tmdb_Series_ID_request_listener);
					textview_progress.setText("Progress : ".concat("0/0"));
					linear_progress.setVisibility(View.VISIBLE);
					_TransitionManager(linear_background, 300);
				}
			} else {
				Tmdb_Series_Name.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/search/tv?api_key=".concat(Api_key.concat("&page=1&query=".concat(edittext_seriesName.getText().toString()))), "", _Tmdb_Series_Name_request_listener);
				textview_progress.setText("Progress : ".concat("0/0"));
				linear_progress.setVisibility(View.VISIBLE);
				_TransitionManager(linear_background, 300);
			}
		});
		
		textview_progress.setOnClickListener(_v -> ((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", textview_progress.getText().toString())));
		
		_Tmdb_Series_Name_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				Gson gson = new Gson();
				try {
					JsonObject jsonObject = JsonParser.parseString(_response).getAsJsonObject();
					int totalResults = jsonObject.get("total_results").getAsInt();
					if (totalResults == 0) {
						ID = 0;
					} else {
						JsonArray resultsArray = jsonObject.getAsJsonArray("results");
						
						if (resultsArray.size() > 0) {
							JsonObject firstItem = resultsArray.get(0).getAsJsonObject();
							ID = firstItem.get("id").getAsInt();
						} else {
							ID = 0;
						}
					}
					if (ID == 0) {
						SketchwareUtil.showMessage(getApplicationContext(), "Series not found, try using TMDB ID!");
						linear_progress.setVisibility(View.GONE);
						_TransitionManager(linear_background, 300);
					} else {
						Tmdb_Series_ID.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/tv/".concat(String.valueOf((long)(ID)).concat("?api_key=".concat(Api_key.concat("&append_to_response=images,credits,videos")))), "", _Tmdb_Series_ID_request_listener);
					}
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
					linear_progress.setVisibility(View.GONE);
					_TransitionManager(linear_background, 300);
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_Tmdb_Series_ID_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				Gson gson = new Gson();
				try {
					PushKey = Series.push().getKey();
					JsonObject jsonObject = JsonParser.parseString(_response).getAsJsonObject();
					if (!jsonObject.get("poster_path").isJsonNull()) {
						resultMap.put("Poster", jsonObject.get("poster_path").getAsString());
					} else {
						resultMap.put("Poster", "n/a");
					}
					if (!jsonObject.get("backdrop_path").isJsonNull()) {
						resultMap.put("Backdrop", jsonObject.get("backdrop_path").getAsString());
					} else {
						resultMap.put("Backdrop", "n/a");
					}
					if (!jsonObject.get("adult").isJsonNull()) {
						resultMap.put("Adult", jsonObject.get("adult").getAsString());
					} else {
						resultMap.put("Adult", "n/a");
					}
					if (!jsonObject.get("original_language").isJsonNull()) {
						resultMap.put("Language", jsonObject.get("original_language").getAsString());
					} else {
						resultMap.put("Language", "n/a");
					}
					if (!jsonObject.get("vote_average").isJsonNull()) {
						resultMap.put("Vote", jsonObject.get("vote_average").getAsString());
					} else {
						resultMap.put("Vote", "n/a");
					}
					if (!jsonObject.get("tagline").isJsonNull()) {
						resultMap.put("Tagline", jsonObject.get("tagline").getAsString());
					} else {
						resultMap.put("Tagline", "n/a");
					}
					if (!jsonObject.get("name").isJsonNull()) {
						resultMap.put("Title", jsonObject.get("name").getAsString());
					} else {
						if (!jsonObject.get("original_name").isJsonNull()) {
							resultMap.put("Title", jsonObject.get("original_name").getAsString());
						} else {
							resultMap.put("Title", "n/a");
						}
					}
					if (!jsonObject.get("overview").isJsonNull()) {
						resultMap.put("Overview", jsonObject.get("overview").getAsString());
					} else {
						resultMap.put("Overview", "n/a");
					}
					if (!jsonObject.get("id").isJsonNull()) {
						resultMap.put("tmdbID", jsonObject.get("id").getAsString());
					} else {
						resultMap.put("tmdbID", "n/a");
					}
					if (!jsonObject.get("number_of_seasons").isJsonNull()) {
						resultMap.put("NumberOfSeasons", jsonObject.get("number_of_seasons").getAsString());
					} else {
						resultMap.put("NumberOfSeasons", "n/a");
					}
					if (!jsonObject.get("number_of_episodes").isJsonNull()) {
						resultMap.put("NumberOfEpisodes", jsonObject.get("number_of_episodes").getAsString());
					} else {
						resultMap.put("NumberOfEpisodes", "n/a");
					}
					if (!jsonObject.get("last_air_date").isJsonNull()) {
						// Extract the year part from the date (first 4 characters)
						String fullDate = jsonObject.get("last_air_date").getAsString();
						String year = fullDate.substring(0, 4);
						resultMap.put("Year", year);
					} else {
						resultMap.put("Year", "n/a");
					}
					if (!jsonObject.get("status").isJsonNull()) {
						resultMap.put("SeriesStatus", jsonObject.get("status").getAsString());
					} else {
						resultMap.put("SeriesStatus", "n/a");
					}
					JsonArray genresArray = jsonObject.get("genres").getAsJsonArray();
					java.util.List<String> genreNames = new java.util.ArrayList<>();
					for (int i = 0; i < genresArray.size(); i++) {
						JsonObject genreObject = genresArray.get(i).getAsJsonObject();
						genreNames.add(genreObject.get("name").getAsString());
					}
					resultMap.put("Genres", genreNames);
					JsonArray seasonsArray = jsonObject.getAsJsonArray("seasons");
					java.util.List<java.util.Map<String, String>> seasonsList = new ArrayList<>();
					
					for (JsonElement seasonsElement : seasonsArray) {
						JsonObject seasonsObject = seasonsElement.getAsJsonObject();
						
						java.util.Map<String, String> seasonsItems = new java.util.HashMap<>();
						
						if (!seasonsObject.get("name").isJsonNull()) {
							seasonsItems.put("name", seasonsObject.get("name").getAsString());
						} else {
							seasonsItems.put("name", "n/a");
						}
						
						if (!seasonsObject.get("episode_count").isJsonNull()) {
							seasonsItems.put("episode_count", seasonsObject.get("episode_count").getAsString());
						} else {
							seasonsItems.put("episode_count", "n/a");
						}
						
						if (!seasonsObject.get("overview").isJsonNull()) {
							seasonsItems.put("overview", seasonsObject.get("overview").getAsString());
						} else {
							seasonsItems.put("overview", "n/a");
						}
						
						if (!seasonsObject.get("poster_path").isJsonNull()) {
							seasonsItems.put("poster_path", seasonsObject.get("poster_path").getAsString());
						} else {
							seasonsItems.put("poster_path", "n/a");
						}
						
						if (!seasonsObject.get("season_number").isJsonNull()) {
							seasonsItems.put("season_number", seasonsObject.get("season_number").getAsString());
						} else {
							seasonsItems.put("season_number", "n/a");
						}
						
						if (!seasonsObject.get("id").isJsonNull()) {
							seasonsItems.put("id", seasonsObject.get("id").getAsString());
						} else {
							seasonsItems.put("id", "n/a");
						}
						
						if (!seasonsObject.get("air_date").isJsonNull()) {
							seasonsItems.put("air_date", seasonsObject.get("air_date").getAsString());
						} else {
							seasonsItems.put("air_date", "n/a");
						}
						
						if (!seasonsObject.get("vote_average").isJsonNull()) {
							seasonsItems.put("vote_average", seasonsObject.get("vote_average").getAsString());
						} else {
							seasonsItems.put("vote_average", "n/a");
						}
						
						// Check if season_number is "0" and skip adding it to the list
						if (!"0".equals(seasonsItems.get("season_number"))) {
							seasonsList.add(seasonsItems);
						}
					}
					
					// Example of how to put seasonsList into a map
					resultMap.put("Seasons", seasonsList);
					
					JsonObject videosObject = jsonObject.getAsJsonObject("videos");
					JsonArray resultsArray = videosObject.getAsJsonArray("results");
					java.util.List<String> trailerKeys = new ArrayList<>();
					
					resultMap.put("Trailer", "n/a");
					
					for (JsonElement resultElement : resultsArray) {
						JsonObject resultObject = resultElement.getAsJsonObject();
						String type = resultObject.get("type").getAsString();
						String key = resultObject.get("key").getAsString();
						
						if ("Trailer".equals(type)) {
							resultMap.put("Trailer", key);
							break;
						}
					}
					JsonObject creditsObject = jsonObject.getAsJsonObject("credits");
					JsonArray castArray = creditsObject.getAsJsonArray("cast");
					java.util.List<java.util.Map<String, String>> castList = new ArrayList<>();
					
					for (JsonElement castElement : castArray) {
						JsonObject castObject = castElement.getAsJsonObject();
						
						java.util.Map<String, String> castMember = new java.util.HashMap<>();
						// For the "character" field in castObject
						// Repeat the same pattern for other fields as needed
						if (!castObject.get("name").isJsonNull()) {
							castMember.put("name", castObject.get("name").getAsString());
						} else {
							castMember.put("name", "n/a");
						}
						
						if (!castObject.get("original_name").isJsonNull()) {
							castMember.put("original_name", castObject.get("original_name").getAsString());
						} else {
							castMember.put("original_name", "n/a");
						}
						
						if (!castObject.get("profile_path").isJsonNull()) {
							castMember.put("profile_path", castObject.get("profile_path").getAsString());
						} else {
							castMember.put("profile_path", "n/a");
						}
						
						if (!castObject.get("character").isJsonNull()) {
							castMember.put("character", castObject.get("character").getAsString());
						} else {
							castMember.put("character", "n/a");
						}
						
						
						castList.add(castMember);
					}
					resultMap.put("Cast", castList);
					try {
						List<Map<String, String>> logosList = new ArrayList<>();
						
						if (jsonObject.has("images")) {
							// Get the "images" object
							JsonObject images = jsonObject.getAsJsonObject("images");
							
							// Check if the "logos" array exists inside the "images" object
							if (images.has("logos")) {
								// Get the "logos" array
								JsonArray logosArray = images.getAsJsonArray("logos");
								
								// Iterate through the "logos" array
								for (JsonElement logoElement : logosArray) {
									JsonObject logoObject = logoElement.getAsJsonObject();
									
									// Check if iso_639_1 exists and equals "en"
									if (logoObject.has("iso_639_1") && "en".equals(logoObject.get("iso_639_1").getAsString())) {
										// Create a map to store logo details
										Map<String, String> logoMap = new HashMap<>();
										logoMap.put("file_path", logoObject.get("file_path").getAsString());
										logoMap.put("vote_average", logoObject.get("vote_average").getAsString());
										
										// Add the map to the list
										logosList.add(logoMap);
										// Convert logosList to a JSON string using Gson 
										String logosJson = new Gson().toJson(logosList);
										logo_Map.put("Logo", logosJson);
									}
								}
							} else {
								// If the "logos" array is not found
								logo_Map.put("Logo", "n/a");
							}
						} else {
							// If the "images" object is not found
							logo_Map.put("Logo", "n/a");
						}
						if (logo_Map.get("Logo").toString().equals("n/a")) {
							resultMap.put("Logo", "n/a");
						} else {
							logo_Listmap = new Gson().fromJson(logo_Map.get("Logo").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
							if (logo_Listmap.size() > 0) {
								num_Logo = 0;
								for(int _repeat218 = 0; _repeat218 < (int)(logo_Listmap.size()); _repeat218++) {
									if (logo_Listmap.get((int) num_Logo).get("file_path").toString().contains(".svg")) {
										resultMap.put("Logo", "n/a");
										num_Logo++;
									} else {
										resultMap.put("Logo", logo_Listmap.get((int) num_Logo).get("file_path").toString());
										break;
									}
								}
							} else {
								if (logo_Listmap.get((int)0).containsKey("file_path")) {
									if (logo_Listmap.get(0).get("file_path").toString().contains(".svg")) resultMap.put("Logo", "n/a"); else resultMap.put("Logo", logo_Listmap.get(0).get("file_path").toString());
								} else {
									resultMap.put("Logo", "n/a");
								}
							}
						}
					} catch (Exception e) {
						resultMap.put("Logo", "n/a");
					}
					resultMap.put("PushKey", PushKey);
					Series.child(PushKey).updateChildren(resultMap);
					SketchwareUtil.showMessage(getApplicationContext(), "Series Added, Generating Episodes !");
					Key = PushKey;
					tmdbID = resultMap.get("tmdbID").toString();
					number_Seasons = Double.parseDouble(resultMap.get("NumberOfSeasons").toString());
					current_Season = 1;
					Tmdb_Get_Episodes.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/tv/".concat(tmdbID.concat("/season/".concat(String.valueOf((long)(current_Season)).concat("?api_key=".concat(Api_key.concat("&language=en-US")))))), "", _Tmdb_Get_Episodes_request_listener);
					edittext_seriesName.setText("");
					edittext_tmdbID.setText("");
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
					linear_progress.setVisibility(View.GONE);
					_TransitionManager(linear_background, 300);
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_Series_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				series_Listmap.clear();
				Series.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						series_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								series_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						Collections.reverse(series_Listmap);
						recyclerview_series.setAdapter(new Recyclerview_seriesAdapter(series_Listmap));
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				series_Listmap.clear();
				Series.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						series_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								series_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						Collections.reverse(series_Listmap);
						recyclerview_series.setAdapter(new Recyclerview_seriesAdapter(series_Listmap));
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				series_Listmap.clear();
				Series.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						series_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								series_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						Collections.reverse(series_Listmap);
						recyclerview_series.setAdapter(new Recyclerview_seriesAdapter(series_Listmap));
					}
					@Override
					public void onCancelled(DatabaseError _databaseError) {
					}
				});
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Series.addChildEventListener(_Series_child_listener);
		
		_Tmdb_Get_Episodes_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				Gson gson = new Gson();
				try {
					JsonObject jsonObject = JsonParser.parseString(_response).getAsJsonObject();
					JsonArray episodesArray = jsonObject.getAsJsonArray("episodes");
					
					// Loop through each episode in the JSON array
					for (JsonElement episodeElement : episodesArray) {
						// Convert JsonObject (episode) to HashMap<String, Object>
						HashMap<String, Object> episodeMap = gson.fromJson(episodeElement, HashMap.class);
						
						// Append the episode to the global list
						allEpisodesArray.add(episodeMap);
					}
					map = new HashMap<>();
					map.put("PushKey", Key);
					map.put("Episodes", allEpisodesArray);
					current_Season++;
					if ((current_Season < number_Seasons) || (current_Season == number_Seasons)) {
						Tmdb_Get_Episodes.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/tv/".concat(tmdbID.concat("/season/".concat(String.valueOf((long)(current_Season)).concat("?api_key=".concat(Api_key.concat("&language=en-US")))))), "", _Tmdb_Get_Episodes_request_listener);
					} else {
						Episodes.child(Key).updateChildren(map);
						allEpisodesArray.clear();
						map.clear();
						linear_progress.setVisibility(View.GONE);
						_TransitionManager(linear_background, 300);
					}
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
					linear_progress.setVisibility(View.GONE);
					_TransitionManager(linear_background, 300);
				}
				textview_progress.setText("Progress : ".concat(String.valueOf((long)(current_Season - 1)).concat("/".concat(String.valueOf((long)(number_Seasons))))));
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_Episodes_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Episodes.addChildEventListener(_Episodes_child_listener);
	}
	
	private void initializeLogic() {
		_UI();
		if (Keys.contains("TMDB")) Api_key = Keys.getString("TMDB", ""); else Api_key = "n/a";
		try {
			try {
				// Convert InputStream to byte[]
				InputStream originalInputStream = getAssets().open("service-account.json");
				byte[] inputStreamBytes = SketchwareUtil.copyFromInputStream(originalInputStream).getBytes();
				originalInputStream.close();
				
				// First usage: Create a new InputStream from byte[] for first operation
				try (InputStream inputStream = new ByteArrayInputStream(inputStreamBytes)) {
					String jsonString = SketchwareUtil.copyFromInputStream(inputStream);
					HashMap<String, Object> map = new Gson().fromJson(
					jsonString,
					new TypeToken<HashMap<String, Object>>(){}.getType()
					);
					ProjectID = map.get("project_id").toString();
				}
				
				// Second usage: Create a new InputStream from byte[] for the second operation
				try (InputStream inputStream = new ByteArrayInputStream(inputStreamBytes)) {
					AccessTokenGenerator.generateToken(inputStream, new AccessTokenGenerator.onTokenResponse() {
						@Override
						public void onSuccess(String token) {
							JsonObject jsonResponse = JsonParser.parseString(token).getAsJsonObject();
							if (jsonResponse.has("access_token")) {
								accessToken = jsonResponse.get("access_token").getAsString();
							} else {
								accessToken = "error getting accessToken";
							}
							
						}
						
						@Override
						public void onError(String error) {
							accessTokenError = error;
							
						}
					});
				}
			} catch (Exception e) {
				accessTokenError = "Error: " + e.getMessage();
			}
		} catch (Exception e) {
			SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
		}
	}
	
	public void _changeActivityFont(final String _fontname) {
		fontName = "fonts/".concat(_fontname.concat(".ttf"));
		overrideFonts(this,getWindow().getDecorView()); 
	} 
	private void overrideFonts(final android.content.Context context, final View v) {
		
		try {
			Typeface 
			typeace = Typeface.createFromAsset(getAssets(), fontName);;
			if ((v instanceof ViewGroup)) {
				ViewGroup vg = (ViewGroup) v;
				for (int i = 0;
				i < vg.getChildCount();
				i++) {
					View child = vg.getChildAt(i);
					overrideFonts(context, child);
				}
			} else {
				if ((v instanceof TextView)) {
					((TextView) v).setTypeface(typeace);
				} else {
					if ((v instanceof EditText )) {
						((EditText) v).setTypeface(typeace);
					} else {
						if ((v instanceof EditText )) {
							((EditText) v).setTypeface(typeace);
						} else {
							if ((v instanceof Button)) {
								((Button) v).setTypeface(typeace);
							}
						}
					}
				}
			}
		}
		catch(Exception e)
		
		{
			SketchwareUtil.showMessage(getApplicationContext(), "Error Loading Font");
		};
	}
	
	
	public void _UI() {
		if (Build.VERSION.SDK_INT > Build.VERSION_CODES.LOLLIPOP) { 
			Window w = this.getWindow();	
			w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
			w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
			w.setStatusBarColor(Color.parseColor("#FF111111"));	
			w.setNavigationBarColor(Color.parseColor("#FF111111"));
		}
		_changeActivityFont("font");
		recyclerview_series.setLayoutManager(new LinearLayoutManager(this));
		linear_background.setBackgroundColor(0xFF111111);
		linear_logobar.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_search.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		recyclerview_series.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_progress.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_progress.setVisibility(View.GONE);
		textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
	}
	
	
	public void _ImageView_Loading(final ImageView _view, final double _strokewidth, final double _centerradius, final String _url) {
		
		androidx.swiperefreshlayout.widget.CircularProgressDrawable iTicon = new androidx.swiperefreshlayout.widget.CircularProgressDrawable(getApplicationContext());
		iTicon.setStrokeWidth((int)_strokewidth);
		iTicon.setCenterRadius((int)_centerradius);
		iTicon.start();
		Glide.with(getApplicationContext())
		.load(Uri.parse(_url))
		.placeholder(iTicon)
		.into(_view);
	}
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
	}
	
	public class Recyclerview_seriesAdapter extends RecyclerView.Adapter<Recyclerview_seriesAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Recyclerview_seriesAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.series, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			
			final RelativeLayout linear_background = _view.findViewById(R.id.linear_background);
			final androidx.cardview.widget.CardView cardview_image = _view.findViewById(R.id.cardview_image);
			final LinearLayout linear_shadow = _view.findViewById(R.id.linear_shadow);
			final ImageView imageview_poster = _view.findViewById(R.id.imageview_poster);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final LinearLayout linear4 = _view.findViewById(R.id.linear4);
			final TextView textview_title = _view.findViewById(R.id.textview_title);
			final TextView textview_genres = _view.findViewById(R.id.textview_genres);
			final TextView textview_seasons = _view.findViewById(R.id.textview_seasons);
			final TextView textview_episodes = _view.findViewById(R.id.textview_episodes);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			textview_title.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview_seasons.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview_episodes.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview_genres.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			if (_data.get((int)_position).containsKey("Title")) {
				if (_data.get((int) _position).get("Title").toString().equals("n/a")) textview_title.setText("n/a"); else textview_title.setText(_data.get((int) _position).get("Title").toString());
			} else {
				textview_title.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("NumberOfSeasons")) {
				if (_data.get((int) _position).get("NumberOfSeasons").toString().equals("n/a")) textview_seasons.setText("Seasons : n/a"); else textview_seasons.setText("Seasons : ".concat(_data.get((int) _position).get("NumberOfSeasons").toString()));
			} else {
				textview_seasons.setText("Seasons : n/a");
			}
			if (_data.get((int)_position).containsKey("NumberOfEpisodes")) {
				if (_data.get((int) _position).get("NumberOfEpisodes").toString().equals("n/a")) textview_episodes.setText("Episodes : n/a"); else textview_episodes.setText("Episodes : ".concat(_data.get((int) _position).get("NumberOfEpisodes").toString()));
			} else {
				textview_episodes.setText("Episodes : n/a");
			}
			if (_data.get((int)_position).containsKey("Backdrop")) {
				if (_data.get((int) _position).get("Backdrop").toString().equals("n/a")) {
					if (_data.get((int)_position).containsKey("Poster")) {
						if (_data.get((int) _position).get("Poster").toString().equals("n/a")) imageview_poster.setImageResource(R.drawable.logoadmin); else _ImageView_Loading(imageview_poster, 15, 80, "https://image.tmdb.org/t/p/w500".concat(_data.get((int) _position).get("Poster").toString()));
					} else {
						imageview_poster.setImageResource(R.drawable.logoadmin);
					}
				} else {
					_ImageView_Loading(imageview_poster, 15, 80, "https://image.tmdb.org/t/p/w500".concat(_data.get((int) _position).get("Backdrop").toString()));
				}
			} else {
				if (_data.get((int)_position).containsKey("Poster")) {
					if (_data.get((int) _position).get("Poster").toString().equals("n/a")) imageview_poster.setImageResource(R.drawable.logoadmin); else _ImageView_Loading(imageview_poster, 15, 80, "https://image.tmdb.org/t/p/w500".concat(_data.get((int) _position).get("Poster").toString()));
				} else {
					imageview_poster.setImageResource(R.drawable.logoadmin);
				}
			}
			if (_data.get((int)_position).containsKey("Genres")) {
				if (_data.get((int) _position).get("Genres").toString().equals("n/a")) textview_genres.setText("Genres : n/a"); else textview_genres.setText(_data.get((int) _position).get("Genres").toString().replace("[", "").replace("]", "").replace(",", "▫️"));
			} else {
				textview_genres.setText("Genres : n/a");
			}
			linear_background.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					linear_background.startAnimation(fade_in);
					PopupMenu popup = new PopupMenu(AddSeriesActivity.this, linear_background);
					Menu menu = popup.getMenu();
					menu.add("Send Notification").setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);
					menu.add("Update Episodes").setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);
					menu.add("Delete").setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);
					popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
						public boolean onMenuItemClick(MenuItem item) {
							switch (item.getTitle().toString()) {
								case "Send Notification":
								notification_Map = new HashMap<>();
								notification_Map.put("title", _data.get((int) _position).get("Title").toString());
								notification_Map.put("body", "🎬 Exciting News! A new series has just been added to our collection. Check out ".concat(_data.get((int) _position).get("Title").toString().concat(" now and enjoy the latest blockbuster!\"")));
								notification_Map.put("image", "https://image.tmdb.org/t/p/original".concat(_data.get((int) _position).get("Backdrop").toString()));
								notification_Map.put("idseries", _data.get((int) _position).get("PushKey").toString());
								FCMNotificationSender.sendNotification( notification_Map, "all", "", ProjectID, accessToken, new FCMNotificationSender.onResponse() {
									@Override
									public void onSuccess(String response) {
										// Handle success
										onSuccess = response;
										SketchwareUtil.showMessage(getApplicationContext(), "Notification Sent");
									}
									
									@Override
									public void onError(String error) {
										// Handle error
										onError = error;
										SketchwareUtil.showMessage(getApplicationContext(), onError);
									}
								});
								
								return true;		
								case "Update Episodes":
								intent.setClass(getApplicationContext(), UpdateEpisodesActivity.class);
								Activity_Switch.edit().putString("Series_Map", new Gson().toJson(_data.get((int)(_position)))).commit();
								startActivity(intent);
								return true;		
								case "Delete":
								deleteKey = _data.get((int) _position).get("PushKey").toString();
								Series.child(deleteKey).removeValue();
								Episodes.child(deleteKey).removeValue();
								return true;		
								default:
								return false;
							}
						}
					});
					popup.show();
				}
			});
		}
		
		@Override
		public int getItemCount() {
			return _data.size();
		}
		
		public class ViewHolder extends RecyclerView.ViewHolder {
			public ViewHolder(View v) {
				super(v);
			}
		}
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx)) _result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}