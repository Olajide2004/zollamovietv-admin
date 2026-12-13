package com.ratul.admin;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.SharedPreferences;
import android.content.res.*;
import android.graphics.*;
import android.graphics.Typeface;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.os.*;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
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
import com.google.android.material.button.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.text.*;
import java.text.DecimalFormat;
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

public class UpdateEpisodesActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String fontName = "";
	private String typeace = "";
	private String SeasonsData = "";
	private HashMap<String, Object> series_Map = new HashMap<>();
	private String EpisodesData = "";
	private String PushKey = "";
	private double selectedSeason = 0;
	private double selectedPosition = 0;
	private String tmdbID = "";
	private double current_Num_Season = 0;
	private double current_Num_Episodes = 0;
	private String Api_key = "";
	private double new_Num_Seasons = 0;
	private double new_Num_Episodes = 0;
	private HashMap<String, Object> resultMap = new HashMap<>();
	private double current_Season = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private double deleteNum = 0;
	private HashMap<String, Object> firebaseMap = new HashMap<>();
	private boolean editName = false;
	private double numLink = 0;
	private double episode_Count_Num = 0;
	private double countEpisode = 0;
	private double previousEpisods = 0;
	private double count = 0;
	private String seriesID = "";
	private boolean episodesLoading = false;
	
	private ArrayList<HashMap<String, Object>> seasons_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> episodes_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> allEpisodesArray = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> link_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> episode_Count = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> episodes_Update = new ArrayList<>();
	
	private LinearLayout linear_background;
	private LinearLayout linear_logobar;
	private LinearLayout linear_episodes;
	private CardView cardview_poster;
	private LinearLayout linear1;
	private LinearLayout linear_buttons;
	private ImageView imageview_logo;
	private LinearLayout linear2;
	private TextView textview_current_season_episode;
	private TextView textview_new_season_episodes;
	private TextView textview_seriesname;
	private EditText edittext_seriesname;
	private Button button_editname;
	private Button button_checknew_episodes;
	private ProgressBar progressbar_Loading;
	private LinearLayout linear_base;
	private LinearLayout linear_seasons;
	private LinearLayout linear_Url;
	private LinearLayout linear_episodeslist;
	private LinearLayout linear_season_recycal;
	private RecyclerView recyclerview_seasons;
	private LinearLayout linear_url;
	private LinearLayout linear_edit_buttons;
	private TextView textview_episode_season_numbers;
	private EditText edittext_Url;
	private Button button_clear;
	private MaterialButton button_Update;
	private LinearLayout linear_info;
	private LinearLayout linear_recycle_episodes;
	private TextView textview_episodes;
	private ProgressBar progressbar_episodes_loading;
	private RecyclerView recyclerview_episodes;
	
	private SharedPreferences Activity_Switch;
	private SharedPreferences Keys;
	private RequestNetwork Tmdb_Series_ID;
	private RequestNetwork.RequestListener _Tmdb_Series_ID_request_listener;
	private RequestNetwork Tmdb_Get_Episodes;
	private RequestNetwork.RequestListener _Tmdb_Get_Episodes_request_listener;
	private DatabaseReference Series = _firebase.getReference("Series");
	private ChildEventListener _Series_child_listener;
	private DatabaseReference Episodes = _firebase.getReference("Episodes");
	private ChildEventListener _Episodes_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.update_episodes);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_background = findViewById(R.id.linear_background);
		linear_logobar = findViewById(R.id.linear_logobar);
		linear_episodes = findViewById(R.id.linear_episodes);
		cardview_poster = findViewById(R.id.cardview_poster);
		linear1 = findViewById(R.id.linear1);
		linear_buttons = findViewById(R.id.linear_buttons);
		imageview_logo = findViewById(R.id.imageview_logo);
		linear2 = findViewById(R.id.linear2);
		textview_current_season_episode = findViewById(R.id.textview_current_season_episode);
		textview_new_season_episodes = findViewById(R.id.textview_new_season_episodes);
		textview_seriesname = findViewById(R.id.textview_seriesname);
		edittext_seriesname = findViewById(R.id.edittext_seriesname);
		button_editname = findViewById(R.id.button_editname);
		button_checknew_episodes = findViewById(R.id.button_checknew_episodes);
		progressbar_Loading = findViewById(R.id.progressbar_Loading);
		linear_base = findViewById(R.id.linear_base);
		linear_seasons = findViewById(R.id.linear_seasons);
		linear_Url = findViewById(R.id.linear_Url);
		linear_episodeslist = findViewById(R.id.linear_episodeslist);
		linear_season_recycal = findViewById(R.id.linear_season_recycal);
		recyclerview_seasons = findViewById(R.id.recyclerview_seasons);
		linear_url = findViewById(R.id.linear_url);
		linear_edit_buttons = findViewById(R.id.linear_edit_buttons);
		textview_episode_season_numbers = findViewById(R.id.textview_episode_season_numbers);
		edittext_Url = findViewById(R.id.edittext_Url);
		button_clear = findViewById(R.id.button_clear);
		button_Update = findViewById(R.id.button_Update);
		linear_info = findViewById(R.id.linear_info);
		linear_recycle_episodes = findViewById(R.id.linear_recycle_episodes);
		textview_episodes = findViewById(R.id.textview_episodes);
		progressbar_episodes_loading = findViewById(R.id.progressbar_episodes_loading);
		recyclerview_episodes = findViewById(R.id.recyclerview_episodes);
		Activity_Switch = getSharedPreferences("Activity_Switch", Activity.MODE_PRIVATE);
		Keys = getSharedPreferences("Keys", Activity.MODE_PRIVATE);
		Tmdb_Series_ID = new RequestNetwork(this);
		Tmdb_Get_Episodes = new RequestNetwork(this);
		
		button_editname.setOnClickListener(_v -> {
			if (editName) {
				edittext_seriesname.setVisibility(View.VISIBLE);
				textview_seriesname.setVisibility(View.GONE);
				button_editname.setText("Save");
				editName = false;
			} else {
				if (edittext_seriesname.getText().toString().equals("")) {
					SketchwareUtil.showMessage(getApplicationContext(), "Title Is Required!!");
				} else {
					firebaseMap = new HashMap<>();
					firebaseMap.put("Title", edittext_seriesname.getText().toString());
					Series.child(PushKey).updateChildren(firebaseMap);
					firebaseMap.clear();
					textview_seriesname.setText(edittext_seriesname.getText().toString());
					SketchwareUtil.showMessage(getApplicationContext(), "Title Updated!");
					edittext_seriesname.setVisibility(View.GONE);
					textview_seriesname.setVisibility(View.VISIBLE);
					button_editname.setText("Edit");
					editName = true;
				}
			}
		});
		
		button_checknew_episodes.setOnClickListener(_v -> {
			if (tmdbID.equals("n/a")) {
				SketchwareUtil.showMessage(getApplicationContext(), "TmdbID Not Found!");
			} else {
				progressbar_Loading.setVisibility(View.VISIBLE);
				Tmdb_Series_ID.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/tv/".concat(tmdbID.concat("?api_key=".concat(Api_key))), "", _Tmdb_Series_ID_request_listener);
			}
		});
		
		button_clear.setOnClickListener(_v -> edittext_Url.setText(""));
		
		button_Update.setOnClickListener(_v -> {
			if (edittext_Url.getText().toString().equals("")) {
				linear_Url.setVisibility(View.INVISIBLE);
			} else {
				episodes_Update = new Gson().fromJson(EpisodesData, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
				episodes_Listmap.get((int)selectedPosition).put("link", edittext_Url.getText().toString());
				selectedPosition = selectedPosition + previousEpisods;
				episodes_Update.get((int)selectedPosition).put("link", edittext_Url.getText().toString());
				firebaseMap = new HashMap<>();
				firebaseMap.put("Episodes", episodes_Update);
				Episodes.child(PushKey).updateChildren(firebaseMap);
				firebaseMap.clear();
				EpisodesData = new Gson().toJson(episodes_Update);
				Recyclerview_episodesAdapter adapter = (Recyclerview_episodesAdapter) recyclerview_episodes.getAdapter();
				
				if (adapter != null) {
					adapter.notifyDataSetChanged();  // Notify the adapter of data change
				}
				
				edittext_Url.setText("");
				linear_Url.setVisibility(View.INVISIBLE);
			}
		});
		
		_Tmdb_Series_ID_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				Gson gson = new Gson();
				try {
					JsonObject jsonObject = JsonParser.parseString(_response).getAsJsonObject();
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
					new_Num_Seasons = Double.parseDouble(resultMap.get("NumberOfSeasons").toString());
					new_Num_Episodes = Double.parseDouble(resultMap.get("NumberOfEpisodes").toString());
					textview_new_season_episodes.setText("New = S : ".concat(resultMap.get("NumberOfSeasons").toString().concat(" E : ".concat(resultMap.get("NumberOfEpisodes").toString()))));
					if (new_Num_Seasons == current_Num_Season) {
						if (new_Num_Episodes == current_Num_Episodes) {
							//No New Season Or Episodes
							SketchwareUtil.showMessage(getApplicationContext(), "No New Season Or Episodes");
							progressbar_Loading.setVisibility(View.INVISIBLE);
						} else {
							//Only New Episodes
							SketchwareUtil.showMessage(getApplicationContext(), "New Episodes Found");
							firebaseMap = new HashMap<>();
							firebaseMap.put("NumberOfEpisodes", resultMap.get("NumberOfEpisodes").toString());
							Series.child(PushKey).updateChildren(firebaseMap);
							firebaseMap.clear();
							current_Season = 1;
							Tmdb_Get_Episodes.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/tv/".concat(tmdbID.concat("/season/".concat(String.valueOf((long)(current_Season)).concat("?api_key=".concat(Api_key.concat("&language=en-US")))))), "", _Tmdb_Get_Episodes_request_listener);
						}
					} else {
						if (new_Num_Episodes == current_Num_Episodes) {
							//No New Episodes Only New Season
							firebaseMap = new HashMap<>();
							firebaseMap.put("NumberOfSeasons", resultMap.get("NumberOfSeasons").toString());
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
							firebaseMap.put("Seasons", seasonsList);
							
							Series.child(PushKey).updateChildren(firebaseMap);
							SketchwareUtil.showMessage(getApplicationContext(), "Updated Please Reload The Page To See The Changes!");
							firebaseMap.clear();
							progressbar_Loading.setVisibility(View.INVISIBLE);
						} else {
							//New Seasons And Episodes Found
							SketchwareUtil.showMessage(getApplicationContext(), "New Season And Episodes Found");
							firebaseMap = new HashMap<>();
							firebaseMap.put("NumberOfEpisodes", resultMap.get("NumberOfEpisodes").toString());
							firebaseMap.put("NumberOfSeasons", resultMap.get("NumberOfSeasons").toString());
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
							firebaseMap.put("Seasons", seasonsList);
							
							Series.child(PushKey).updateChildren(firebaseMap);
							firebaseMap.clear();
							current_Season = 1;
							Tmdb_Get_Episodes.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/tv/".concat(tmdbID.concat("/season/".concat(String.valueOf((long)(current_Season)).concat("?api_key=".concat(Api_key.concat("&language=en-US")))))), "", _Tmdb_Get_Episodes_request_listener);
						}
					}
				} catch (Exception e) {
					progressbar_Loading.setVisibility(View.GONE);
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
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
					map.put("Episodes", allEpisodesArray);
					current_Season++;
					if ((current_Season < new_Num_Seasons) || (current_Season == new_Num_Seasons)) {
						Tmdb_Get_Episodes.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/tv/".concat(tmdbID.concat("/season/".concat(String.valueOf((long)(current_Season)).concat("?api_key=".concat(Api_key.concat("&language=en-US")))))), "", _Tmdb_Get_Episodes_request_listener);
					} else {
						int numberOfEpisodesToRemove = episodes_Listmap.size();
						
						if (allEpisodesArray.size() > numberOfEpisodesToRemove) {
							allEpisodesArray.subList(0, numberOfEpisodesToRemove).clear();
						}
						
						episodes_Listmap.addAll(allEpisodesArray); 
						
						firebaseMap = new HashMap<>();
						firebaseMap.put("Episodes", episodes_Listmap);
						Episodes.child(PushKey).updateChildren(firebaseMap);
						firebaseMap.clear();
						allEpisodesArray.clear();
						recyclerview_episodes.setAdapter(new Recyclerview_episodesAdapter(episodes_Listmap));
						SketchwareUtil.showMessage(getApplicationContext(), "Updated Please Reload The Page To See The Changes!");
						progressbar_Loading.setVisibility(View.INVISIBLE);
					}
				} catch (Exception e) {
					progressbar_Loading.setVisibility(View.GONE);
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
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
		Series.addChildEventListener(_Series_child_listener);
		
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
		selectedSeason = 1;
		if (Activity_Switch.contains("Series_Map")) {
			try {
				series_Map = new Gson().fromJson(Activity_Switch.getString("Series_Map", ""), new TypeToken<HashMap<String, Object>>(){}.getType());
				if (series_Map.containsKey("Title")) {
					textview_seriesname.setText(series_Map.get("Title").toString());
					edittext_seriesname.setText(series_Map.get("Title").toString());
				} else {
					textview_seriesname.setText("n/a");
					edittext_seriesname.setText("n/a");
				}
				if (series_Map.containsKey("tmdbID")) {
					tmdbID = series_Map.get("tmdbID").toString();
				} else {
					//Blank
				}
				if (series_Map.containsKey("Poster")) _ImageView_Loading(imageview_logo, 15, 80, "https://image.tmdb.org/t/p/w500".concat(series_Map.get("Poster").toString())); else imageview_logo.setImageResource(R.drawable.logoadmin);
				if (series_Map.containsKey("NumberOfSeasons")) {
					textview_current_season_episode.setText("Current = S : ".concat(series_Map.get("NumberOfSeasons").toString().concat(" E : ".concat(series_Map.get("NumberOfEpisodes").toString()))));
					current_Num_Season = Double.parseDouble(series_Map.get("NumberOfSeasons").toString());
					current_Num_Episodes = Double.parseDouble(series_Map.get("NumberOfEpisodes").toString());
				} else {
					textview_current_season_episode.setText("n/a");
				}
				PushKey = series_Map.get("PushKey").toString();
				seriesID = series_Map.get("PushKey").toString();
				//Getting Seasons
				if (series_Map.containsKey("Seasons")) {
					SeasonsData = (new Gson()).toJson(series_Map.get("Seasons"), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					seasons_Listmap = new Gson().fromJson(SeasonsData, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
					recyclerview_seasons.setAdapter(new Recyclerview_seasonsAdapter(seasons_Listmap));
				} else {
					SketchwareUtil.showMessage(getApplicationContext(), "No Seasons Found");
				}
				//Getting Episodes
				DatabaseReference episodesRef = FirebaseDatabase.getInstance().getReference("Episodes");
				episodesRef.orderByKey().equalTo(seriesID).addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot dataSnapshot) {
						if (dataSnapshot.exists()) {
							ArrayList<HashMap<String, Object>> episodes_Listmap = new ArrayList<>();
							
							for (DataSnapshot seriesSnapshot : dataSnapshot.getChildren()) {
								// Loop through the episodes under the matched seriesID
								for (DataSnapshot episodeSnapshot : seriesSnapshot.child("Episodes").getChildren()) {
									HashMap<String, Object> episodeMap = (HashMap<String, Object>) episodeSnapshot.getValue();
									episodes_Listmap.add(episodeMap);  // Add each episode to the list
								}
								
								EpisodesData = new Gson().toJson(episodes_Listmap);
								episodes_Update = new Gson().fromJson(EpisodesData, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
								// Get the length of the episodes list
								int length = episodes_Listmap.size();
								
								// Cast selected_Season to an integer for comparison
								int targetSeasonNumber = (int) selectedSeason;
								
								// Use an iterator to safely remove items from the list
								Iterator<HashMap<String, Object>> iterator = episodes_Listmap.iterator();
								
								while (iterator.hasNext()) {
									HashMap<String, Object> episode = iterator.next();
									
									// Get the episode's season number as a double and convert it to an integer
									int episodeSeasonNumber = (int) Double.parseDouble(episode.get("season_number").toString());
									
									// Remove episodes that don't match the target season number
									if (episodeSeasonNumber != targetSeasonNumber) {
										iterator.remove();
									}
								}
								recyclerview_episodes.setAdapter(new Recyclerview_episodesAdapter(episodes_Listmap));
								recyclerview_episodes.setVisibility(View.VISIBLE);
								episodesLoading = true;
								progressbar_episodes_loading.setVisibility(View.GONE);
							}
						} else {
							// Handle case where seriesID does not exist
							SketchwareUtil.showMessage(getApplicationContext(), "No episodes found for seriesID: " + seriesID);
						}
					}
					
					@Override
					public void onCancelled(DatabaseError databaseError) {
						// Handle possible errors
						
						SketchwareUtil.showMessage(getApplicationContext(), "Error loading episodes: " + databaseError.getMessage());
					}
				});
			} catch (Exception e) {
				SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
			}
		} else {
			finish();
		}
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
		linear_Url.setVisibility(View.INVISIBLE);
		progressbar_Loading.setVisibility(View.INVISIBLE);
		linear_background.setBackgroundColor(0xFF111111);
		linear_logobar.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_Url.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		recyclerview_episodes.setVisibility(View.INVISIBLE);
		progressbar_episodes_loading.setVisibility(View.VISIBLE);
		editName = true;
		episodesLoading = false;
		edittext_seriesname.setVisibility(View.GONE);
		recyclerview_seasons.setVerticalScrollBarEnabled(false);
		recyclerview_seasons.setHorizontalScrollBarEnabled(false);
		recyclerview_episodes.setVerticalScrollBarEnabled(false);
		recyclerview_episodes.setHorizontalScrollBarEnabled(false);
		recyclerview_seasons.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL, false));
		recyclerview_episodes.setLayoutManager(new LinearLayoutManager(this));
		if (Keys.contains("TMDB")) Api_key = Keys.getString("TMDB", ""); else Api_key = "n/a";
		_setProgressBarColor(progressbar_Loading, "#F71B24");
		_setProgressBarColor(progressbar_episodes_loading, "#F71B24");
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
	
	
	public void _setProgressBarColor(final ProgressBar _progressbar, final String _color) {
		if (android.os.Build.VERSION.SDK_INT >= 21) {
			_progressbar.getIndeterminateDrawable().setColorFilter(Color.parseColor(_color), PorterDuff.Mode.SRC_IN);
		}
	}
	
	public class Recyclerview_seasonsAdapter extends RecyclerView.Adapter<Recyclerview_seasonsAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Recyclerview_seasonsAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.seasons, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			
			final LinearLayout linear_base = _view.findViewById(R.id.linear_base);
			final TextView textview_seasons_count = _view.findViewById(R.id.textview_seasons_count);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			textview_seasons_count.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			linear_base.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)15, 0xFF292929));
			if (_data.get((int)_position).containsKey("season_number")) textview_seasons_count.setText(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("season_number").toString()))); else textview_seasons_count.setText("n/a");
			linear_base.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					linear_base.startAnimation(fade_in);
					if (episodesLoading) {
						recyclerview_episodes.setVisibility(View.INVISIBLE);
						progressbar_episodes_loading.setVisibility(View.VISIBLE);
						selectedSeason = Double.parseDouble(_data.get((int) _position).get("season_number").toString());
						episodes_Listmap = new Gson().fromJson(EpisodesData, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						// Get the length of the episodes list
						int length = episodes_Listmap.size();
						
						// Cast selected_Season to an integer for comparison
						int targetSeasonNumber = (int) selectedSeason;
						
						// Use an iterator to safely remove items from the list
						Iterator<HashMap<String, Object>> iterator = episodes_Listmap.iterator();
						
						while (iterator.hasNext()) {
							HashMap<String, Object> episode = iterator.next();
							
							// Get the episode's season number as a double and convert it to an integer
							int episodeSeasonNumber = (int) Double.parseDouble(episode.get("season_number").toString());
							
							// Remove episodes that don't match the target season number
							if (episodeSeasonNumber != targetSeasonNumber) {
								iterator.remove();
							}
						}
						if (selectedSeason == 1) {
							previousEpisods = 0;
						} else {
							previousEpisods = 0;
							count = 0;
							
							for (int i = 0; i < seasons_Listmap.size(); i++) {
								int seasonNumber = Integer.parseInt(seasons_Listmap.get(i).get("season_number").toString());
								
								if (seasonNumber < selectedSeason) {
									previousEpisods += Integer.parseInt(seasons_Listmap.get(i).get("episode_count").toString());
								}
								
								// No need to check further once we reach or exceed the selected season
								if (seasonNumber >= selectedSeason) {
									break;
								}
							}
						}
						recyclerview_episodes.setAdapter(new Recyclerview_episodesAdapter(episodes_Listmap));
						recyclerview_episodes.setVisibility(View.VISIBLE);
						progressbar_episodes_loading.setVisibility(View.GONE);
					} else {
						SketchwareUtil.showMessage(getApplicationContext(), "Episodes Not Received !");
					}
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
	
	public class Recyclerview_episodesAdapter extends RecyclerView.Adapter<Recyclerview_episodesAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Recyclerview_episodesAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.episodes, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			
			final LinearLayout linear_basemain = _view.findViewById(R.id.linear_basemain);
			final androidx.cardview.widget.CardView cardview_poster = _view.findViewById(R.id.cardview_poster);
			final LinearLayout linear_Data = _view.findViewById(R.id.linear_Data);
			final ImageView imageview_poster = _view.findViewById(R.id.imageview_poster);
			final TextView textview_name = _view.findViewById(R.id.textview_name);
			final TextView textview_season_episode = _view.findViewById(R.id.textview_season_episode);
			final TextView textview_Date = _view.findViewById(R.id.textview_Date);
			final TextView textview_Link = _view.findViewById(R.id.textview_Link);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			textview_season_episode.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview_name.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview_Date.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview_Link.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			linear_Data.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)15, 0xFF292929));
			if (_data.get((int)_position).containsKey("name")) textview_name.setText(_data.get((int) _position).get("name").toString()); else textview_name.setText("n/a");
			if (_data.get((int)_position).containsKey("episode_number")) textview_season_episode.setText("S : ".concat(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("season_number").toString())).concat(" E : ".concat(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("episode_number").toString())))))); else textview_season_episode.setText("n/a");
			if (_data.get((int)_position).containsKey("air_date")) textview_Date.setText(_data.get((int) _position).get("air_date").toString().substring(0, 4)); else textview_Date.setText("n/a");
			if (_data.get((int)_position).containsKey("still_path")) _ImageView_Loading(imageview_poster, 15, 80, "https://image.tmdb.org/t/p/w500".concat(_data.get((int) _position).get("still_path").toString())); else imageview_poster.setImageResource(R.drawable.logoadmin);
			if (_data.get((int)_position).containsKey("link")) {
				textview_name.setTextColor(0xFF28A745);
				textview_Link.setText("URL : ".concat(_data.get((int) _position).get("link").toString()));
			} else {
				textview_name.setTextColor(0xFFF71B24);
				textview_Link.setText("URL : ".concat("n/a"));
			}
			linear_basemain.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					linear_basemain.startAnimation(fade_in);
					if (_data.get((int)_position).containsKey("link")) {
						textview_episode_season_numbers.setText("S : ".concat(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("season_number").toString())).concat(" E : ".concat(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("episode_number").toString()))))));
						edittext_Url.setText(_data.get((int) _position).get("link").toString());
						selectedPosition = _position;
						linear_Url.setVisibility(View.VISIBLE);
					} else {
						textview_episode_season_numbers.setText("S : ".concat(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("season_number").toString())).concat(" E : ".concat(new DecimalFormat("00").format(Double.parseDouble(_data.get((int) _position).get("episode_number").toString()))))));
						selectedPosition = _position;
						linear_Url.setVisibility(View.VISIBLE);
					}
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