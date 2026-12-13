package com.ratul.admin;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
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
import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AlertDialog;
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
import com.google.android.material.textfield.*;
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

public class EditMoviesActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String fontName = "";
	private String typeace = "";
	private HashMap<String, Object> map = new HashMap<>();
	private boolean Adult = false;
	private boolean MB_GB = false;
	private String PushKey = "";
	private boolean validationTitle = false;
	private boolean validationYears = false;
	private boolean validationRuntime = false;
	private boolean validationVote = false;
	private boolean validationGenres = false;
	private boolean validationLanguage = false;
	private boolean validationTrailer = false;
	private boolean validationOverview = false;
	private boolean validationPoster = false;
	private boolean validationBackdrop = false;
	private boolean validationSize = false;
	private boolean validationMovieUrl = false;
	private HashMap<String, Object> link_Map = new HashMap<>();
	private String linkData = "";
	private boolean fromAPI = false;
	private HashMap<String, Object> Header = new HashMap<>();
	private double bytes = 0;
	private String Size = "";
	private String tmdbID = "";
	private String Api_key = "";
	private HashMap<String, Object> logo_Map = new HashMap<>();
	
	private ArrayList<HashMap<String, Object>> link_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> logo_Listmap = new ArrayList<>();
	
	private LinearLayout linear_background;
	private LinearLayout linear2;
	private LinearLayout linear_base;
	private LinearLayout linear3;
	private ImageView imageview1;
	private TextView textview_m;
	private TextView textview_o;
	private TextView textview_v;
	private TextView textview_i;
	private TextView textview_e;
	private TextView textview_1;
	private ScrollView vscroll_main;
	private LinearLayout linear_vbase;
	private LinearLayout linear_topimage_search;
	private LinearLayout linear_add_movie;
	private CardView cardview_poster;
	private LinearLayout linear_topbar_text;
	private ImageView imageview_poster;
	private TextView textview_title;
	private TextView textview_year;
	private TextView textview_vote;
	private TextInputLayout textinputlayout_title;
	private TextInputLayout textinputlayout_year;
	private TextInputLayout textinputlayout_runtime;
	private TextInputLayout textinputlayout_vote;
	private TextInputLayout textinputlayout_genres;
	private TextInputLayout textinputlayout_language;
	private TextInputLayout textinputlayout_trailerkey;
	private TextInputLayout textinputlayout_overview;
	private TextInputLayout textinputlayout_poster;
	private TextInputLayout textinputlayout_backdrop;
	private TextInputLayout textinputlayout_logo;
	private LinearLayout linear_size;
	private TextInputLayout textinputlayout_url;
	private Switch switch_adult;
	private LinearLayout linear_buttons;
	private LinearLayout linear_logoselect;
	private LinearLayout linear_search_Link;
	private EditText edittext_title;
	private EditText edittext_year;
	private EditText edittext_runtime;
	private EditText edittext_vote;
	private EditText edittext_genres;
	private EditText edittext_language;
	private EditText edittext_trailerkey;
	private EditText edittext_overview;
	private EditText edittext_poster;
	private EditText edittext_backdrop;
	private EditText edittext_logo;
	private TextInputLayout textinputlayout_size;
	private TextView textview_mb_gb;
	private Switch switch_mb_gb;
	private Button button_calculate;
	private EditText edittext_size;
	private EditText edittext_url;
	private MaterialButton materialbutton_submit;
	private MaterialButton materialbutton_Getlinks;
	private ProgressBar progressbar_links;
	private MaterialButton materialbutton_getlogo;
	private ProgressBar progressbar_logo;
	private TextView textview_info3;
	private RecyclerView recyclerview_logo;
	private RecyclerView recyclerview_Links;
	
	private DatabaseReference Movies = _firebase.getReference("Movies");
	private ChildEventListener _Movies_child_listener;
	private RequestNetwork Get_Links;
	private RequestNetwork.RequestListener _Get_Links_request_listener;
	private AlertDialog.Builder d;
	private Intent intent = new Intent();
	private SharedPreferences Keys;
	private RequestNetwork Get_Logos;
	private RequestNetwork.RequestListener _Get_Logos_request_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.edit_movies);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_background = findViewById(R.id.linear_background);
		linear2 = findViewById(R.id.linear2);
		linear_base = findViewById(R.id.linear_base);
		linear3 = findViewById(R.id.linear3);
		imageview1 = findViewById(R.id.imageview1);
		textview_m = findViewById(R.id.textview_m);
		textview_o = findViewById(R.id.textview_o);
		textview_v = findViewById(R.id.textview_v);
		textview_i = findViewById(R.id.textview_i);
		textview_e = findViewById(R.id.textview_e);
		textview_1 = findViewById(R.id.textview_1);
		vscroll_main = findViewById(R.id.vscroll_main);
		linear_vbase = findViewById(R.id.linear_vbase);
		linear_topimage_search = findViewById(R.id.linear_topimage_search);
		linear_add_movie = findViewById(R.id.linear_add_movie);
		cardview_poster = findViewById(R.id.cardview_poster);
		linear_topbar_text = findViewById(R.id.linear_topbar_text);
		imageview_poster = findViewById(R.id.imageview_poster);
		textview_title = findViewById(R.id.textview_title);
		textview_year = findViewById(R.id.textview_year);
		textview_vote = findViewById(R.id.textview_vote);
		textinputlayout_title = findViewById(R.id.textinputlayout_title);
		textinputlayout_year = findViewById(R.id.textinputlayout_year);
		textinputlayout_runtime = findViewById(R.id.textinputlayout_runtime);
		textinputlayout_vote = findViewById(R.id.textinputlayout_vote);
		textinputlayout_genres = findViewById(R.id.textinputlayout_genres);
		textinputlayout_language = findViewById(R.id.textinputlayout_language);
		textinputlayout_trailerkey = findViewById(R.id.textinputlayout_trailerkey);
		textinputlayout_overview = findViewById(R.id.textinputlayout_overview);
		textinputlayout_poster = findViewById(R.id.textinputlayout_poster);
		textinputlayout_backdrop = findViewById(R.id.textinputlayout_backdrop);
		textinputlayout_logo = findViewById(R.id.textinputlayout_logo);
		linear_size = findViewById(R.id.linear_size);
		textinputlayout_url = findViewById(R.id.textinputlayout_url);
		switch_adult = findViewById(R.id.switch_adult);
		linear_buttons = findViewById(R.id.linear_buttons);
		linear_logoselect = findViewById(R.id.linear_logoselect);
		linear_search_Link = findViewById(R.id.linear_search_Link);
		edittext_title = findViewById(R.id.edittext_title);
		edittext_year = findViewById(R.id.edittext_year);
		edittext_runtime = findViewById(R.id.edittext_runtime);
		edittext_vote = findViewById(R.id.edittext_vote);
		edittext_genres = findViewById(R.id.edittext_genres);
		edittext_language = findViewById(R.id.edittext_language);
		edittext_trailerkey = findViewById(R.id.edittext_trailerkey);
		edittext_overview = findViewById(R.id.edittext_overview);
		edittext_poster = findViewById(R.id.edittext_poster);
		edittext_backdrop = findViewById(R.id.edittext_backdrop);
		edittext_logo = findViewById(R.id.edittext_logo);
		textinputlayout_size = findViewById(R.id.textinputlayout_size);
		textview_mb_gb = findViewById(R.id.textview_mb_gb);
		switch_mb_gb = findViewById(R.id.switch_mb_gb);
		button_calculate = findViewById(R.id.button_calculate);
		edittext_size = findViewById(R.id.edittext_size);
		edittext_url = findViewById(R.id.edittext_url);
		materialbutton_submit = findViewById(R.id.materialbutton_submit);
		materialbutton_Getlinks = findViewById(R.id.materialbutton_Getlinks);
		progressbar_links = findViewById(R.id.progressbar_links);
		materialbutton_getlogo = findViewById(R.id.materialbutton_getlogo);
		progressbar_logo = findViewById(R.id.progressbar_logo);
		textview_info3 = findViewById(R.id.textview_info3);
		recyclerview_logo = findViewById(R.id.recyclerview_logo);
		recyclerview_Links = findViewById(R.id.recyclerview_Links);
		Get_Links = new RequestNetwork(this);
		d = new AlertDialog.Builder(this);
		Keys = getSharedPreferences("Keys", Activity.MODE_PRIVATE);
		Get_Logos = new RequestNetwork(this);
		
		switch_adult.setOnCheckedChangeListener((_buttonView, _isChecked) -> {
			if (_isChecked) {
				Adult = true;
				switch_adult.setChecked(true);
			} else {
				Adult = false;
				switch_adult.setChecked(false);
			}
		});
		
		edittext_title.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_title.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_year.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_year.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_runtime.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_runtime.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_vote.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_vote.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_genres.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_genres.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_language.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_language.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_trailerkey.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_trailerkey.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_overview.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_overview.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_poster.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_poster.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_backdrop.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_backdrop.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		switch_mb_gb.setOnCheckedChangeListener((_buttonView, _isChecked) -> {
			if (_isChecked) {
				MB_GB = true;
				textview_mb_gb.setText("MB");
				switch_mb_gb.setChecked(true);
			} else {
				MB_GB = false;
				textview_mb_gb.setText("GB");
				switch_mb_gb.setChecked(false);
			}
		});
		
		button_calculate.setOnClickListener(_v -> {
			bytes = Double.parseDouble(edittext_size.getText().toString());
			if (bytes < 1024) {
				Size = bytes + " B";
			} else if (bytes < (1024 * 1024)) {
				Size = String.format("%.2f KB", bytes / 1024.0);
			} else if (bytes < (1024 * 1024 * 1024)) {
				Size = String.format("%.2f", bytes / (1024.0 * 1024.0));
				switch_mb_gb.setChecked(true);
			} else {
				Size = String.format("%.2f", bytes / (1024.0 * 1024.0 * 1024.0));
				switch_mb_gb.setChecked(false);
			}
			
			edittext_size.setText(Size);
		});
		
		edittext_size.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_size.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_url.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_url.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		materialbutton_submit.setOnClickListener(_v -> {
			_validationManual();
			if (validationTitle && (validationYears && (validationRuntime && (validationVote && (validationGenres && (validationLanguage && (validationTrailer && (validationOverview && (validationPoster && (validationBackdrop && (validationSize && validationMovieUrl))))))))))) {
				map.put("Title", edittext_title.getText().toString());
				map.put("Year", edittext_year.getText().toString());
				map.put("Vote", edittext_vote.getText().toString());
				map.put("Runtime", edittext_runtime.getText().toString());
				map.put("Overview", edittext_overview.getText().toString());
				map.put("Genres", edittext_genres.getText().toString());
				map.put("Trailer", edittext_trailerkey.getText().toString());
				map.put("Language", edittext_language.getText().toString());
				map.put("Poster", edittext_poster.getText().toString());
				map.put("Backdrop", edittext_backdrop.getText().toString());
				if (Adult) map.put("Adult", "true"); else map.put("Adult", "false");
				if (fromAPI) {
					map.put("Size", edittext_size.getText().toString());
				} else {
					if (MB_GB) map.put("Size", edittext_size.getText().toString().concat(" MB")); else map.put("Size", edittext_size.getText().toString().concat(" GB"));
				}
				map.put("Link", edittext_url.getText().toString());
				map.put("Logo", edittext_logo.getText().toString());
				Movies.child(PushKey).updateChildren(map);
				map.clear();
				SketchwareUtil.showMessage(getApplicationContext(), "Movie Updated ✅️");
				finish();
			}
		});
		
		materialbutton_Getlinks.setOnClickListener(_v -> {
			if (linear_logoselect.getVisibility() == View.VISIBLE) {
				linear_logoselect.setVisibility(View.GONE);
				_TransitionManager(linear_background, 300);
			}
			materialbutton_Getlinks.setVisibility(View.GONE);
			progressbar_links.setVisibility(View.VISIBLE);
			Header = new HashMap<>();
			Header.put("X-RapidAPI-Key", "388f6aeb7emsh39b7c961a6b384dp16c43ejsnc7055ae371dd");
			Header.put("X-RapidAPI-Host", "filepursuit.p.rapidapi.com");
			Get_Links.setHeaders(Header);
			Get_Links.startRequestNetwork(RequestNetworkController.GET, "https://filepursuit.p.rapidapi.com/?q=".concat(map.get("Title").toString().concat("&type=video")), "", _Get_Links_request_listener);
			_TransitionManager(linear_background, 300);
		});
		
		materialbutton_getlogo.setOnClickListener(_v -> {
			if (linear_search_Link.getVisibility() == View.VISIBLE) {
				linear_search_Link.setVisibility(View.GONE);
				_TransitionManager(linear_background, 300);
			}
			materialbutton_getlogo.setVisibility(View.GONE);
			progressbar_logo.setVisibility(View.VISIBLE);
			Get_Logos.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/movie/".concat(tmdbID.concat("?api_key=".concat(Api_key.concat("&append_to_response=images")))), "", _Get_Logos_request_listener);
		});
		
		_Movies_child_listener = new ChildEventListener() {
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
		Movies.addChildEventListener(_Movies_child_listener);
		
		_Get_Links_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				link_Listmap.clear();
				link_Map.clear();
				link_Map = new Gson().fromJson(_response, new TypeToken<HashMap<String, Object>>(){}.getType());
				try {
					if (link_Map.containsKey("status")) {
						if (link_Map.get("status").toString().equals("success")) {
							if (link_Map.containsKey("files_found")) {
								linkData = (new Gson()).toJson(link_Map.get("files_found"), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
								link_Listmap = new Gson().fromJson(linkData, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
								recyclerview_Links.setAdapter(new Recyclerview_LinksAdapter(link_Listmap));
								setRecyclerViewHeightBasedOnItems(recyclerview_Links);
								linear_search_Link.setVisibility(View.VISIBLE);
								_TransitionManager(linear_background, 300);
								materialbutton_Getlinks.setVisibility(View.VISIBLE);
								progressbar_links.setVisibility(View.GONE);
							} else {
								SketchwareUtil.showMessage(getApplicationContext(), "Failed To Find The File Your Searching For!!!");
								materialbutton_Getlinks.setVisibility(View.VISIBLE);
								progressbar_links.setVisibility(View.GONE);
								_TransitionManager(linear_background, 300);
							}
						} else {
							SketchwareUtil.showMessage(getApplicationContext(), "Failed To Find The File Your Searching For!!!");
							materialbutton_Getlinks.setVisibility(View.VISIBLE);
							progressbar_links.setVisibility(View.GONE);
							_TransitionManager(linear_background, 300);
						}
					} else {
						SketchwareUtil.showMessage(getApplicationContext(), "Failed To Find The File Your Searching For!!!");
						materialbutton_Getlinks.setVisibility(View.VISIBLE);
						progressbar_links.setVisibility(View.GONE);
						_TransitionManager(linear_background, 300);
					}
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), "Failed To Find The File Your Searching For!!!");
					materialbutton_Getlinks.setVisibility(View.VISIBLE);
					progressbar_links.setVisibility(View.GONE);
					_TransitionManager(linear_background, 300);
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_Get_Logos_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				Gson gson = new Gson();
				try {
					JsonObject jsonObject = JsonParser.parseString(_response).getAsJsonObject();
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
						edittext_logo.setText(logo_Map.get("Logo").toString());
					} else {
						logo_Listmap = new Gson().fromJson(logo_Map.get("Logo").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
						if (logo_Listmap.size() > 1) {
							recyclerview_logo.setAdapter(new Recyclerview_logoAdapter(logo_Listmap));
							linear_logoselect.setVisibility(View.VISIBLE);
							_TransitionManager(linear_background, 300);
							materialbutton_getlogo.setVisibility(View.VISIBLE);
							progressbar_logo.setVisibility(View.GONE);
						} else {
							if (logo_Listmap.get((int)0).containsKey("file_path")) {
								edittext_logo.setText(logo_Listmap.get(0).get("file_path").toString());
								SketchwareUtil.showMessage(getApplicationContext(), "Only One Logo Found");
								materialbutton_getlogo.setVisibility(View.VISIBLE);
								progressbar_logo.setVisibility(View.GONE);
								_TransitionManager(linear_background, 300);
							} else {
								edittext_logo.setText("n/a");
								SketchwareUtil.showMessage(getApplicationContext(), "Not Found");
								materialbutton_getlogo.setVisibility(View.VISIBLE);
								progressbar_logo.setVisibility(View.GONE);
								_TransitionManager(linear_background, 300);
							}
						}
					}
				} catch (Exception e) {
					edittext_logo.setText("n/a");
					SketchwareUtil.showMessage(getApplicationContext(), "Not Found");
					materialbutton_getlogo.setVisibility(View.VISIBLE);
					progressbar_logo.setVisibility(View.GONE);
					_TransitionManager(linear_background, 300);
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
	}
	
	private void initializeLogic() {
		_UI();
		if (Keys.contains("TMDB")) Api_key = Keys.getString("TMDB", ""); else Api_key = "n/a";
		fromAPI = false;
		edittext_logo.setEnabled(false);
		if (getIntent().hasExtra("Map")) {
			map = new Gson().fromJson(getIntent().getStringExtra("Map"), new TypeToken<HashMap<String, Object>>(){}.getType());
			if (map.get("Poster").toString().equals("n/a")) {
				imageview_poster.setImageResource(R.drawable.logoadmin);
			} else {
				if (map.get("Type").toString().equals("TMDB")) _ImageView_Loading(imageview_poster, 15, 80, "https://image.tmdb.org/t/p/w500".concat(map.get("Poster").toString())); else _ImageView_Loading(imageview_poster, 15, 80, map.get("Poster").toString());
			}
			textview_title.setText(map.get("Title").toString());
			textview_year.setText(map.get("Year").toString());
			textview_vote.setText(map.get("Vote").toString());
			edittext_title.setText(map.get("Title").toString());
			edittext_year.setText(map.get("Year").toString());
			edittext_runtime.setText(map.get("Runtime").toString());
			edittext_vote.setText(map.get("Vote").toString());
			if (map.containsKey("Genres")) edittext_genres.setText(map.get("Genres").toString()); else edittext_genres.setText("n/a");
			edittext_language.setText(map.get("Language").toString());
			edittext_trailerkey.setText(map.get("Trailer").toString());
			edittext_overview.setText(map.get("Overview").toString());
			edittext_poster.setText(map.get("Poster").toString());
			edittext_backdrop.setText(map.get("Backdrop").toString());
			edittext_url.setText(map.get("Link").toString());
			edittext_logo.setText(map.get("Logo").toString());
			tmdbID = map.get("tmdbID").toString();
			if (map.get("Size").toString().contains("MB")) {
				MB_GB = true;
				textview_mb_gb.setText("MB");
				switch_mb_gb.setChecked(true);
				edittext_size.setText(map.get("Size").toString().replace(" MB", ""));
			} else {
				MB_GB = false;
				textview_mb_gb.setText("GB");
				switch_mb_gb.setChecked(false);
				edittext_size.setText(map.get("Size").toString().replace(" GB", ""));
			}
			if (map.get("Adult").toString().equals("true")) {
				Adult = true;
				switch_adult.setChecked(true);
			} else {
				Adult = false;
				switch_adult.setChecked(false);
			}
			PushKey = map.get("PushKey").toString();
			if (map.get("Type").toString().equals("TMDB")) {
				edittext_poster.setEnabled(false);
				edittext_backdrop.setEnabled(false);
			} else {
				edittext_poster.setEnabled(true);
				edittext_backdrop.setEnabled(true);
			}
		} else {
			finish();
		}
	}
	
	@Override
	public void onBackPressed() {
		finish();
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
		vscroll_main.setVerticalScrollBarEnabled(false);
		vscroll_main.setHorizontalScrollBarEnabled(false);
		linear_background.setBackgroundColor(0xFF111111);
		linear2.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_base.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_search_Link.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_logoselect.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF111111));
		recyclerview_Links.setLayoutManager(new LinearLayoutManager(this));
		recyclerview_logo.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL, false));
		linear_logoselect.setVisibility(View.GONE);
		linear_search_Link.setVisibility(View.GONE);
		progressbar_logo.setVisibility(View.GONE);
		progressbar_links.setVisibility(View.GONE);
		textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		_setProgressBarColor(progressbar_logo, "#F71B24");
		_setProgressBarColor(progressbar_links, "#F71B24");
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
	
	
	public void _validationManual() {
		if (edittext_title.getText().toString().equals("")) {
			textinputlayout_title.setErrorEnabled(true);
			textinputlayout_title.setError("Title is required!");
			validationTitle = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_title.setErrorEnabled(false);
			validationTitle = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_year.getText().toString().equals("")) {
			textinputlayout_year.setErrorEnabled(true);
			textinputlayout_year.setError("Year is required!");
			validationYears = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_year.setErrorEnabled(false);
			validationYears = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_runtime.getText().toString().equals("")) {
			textinputlayout_runtime.setErrorEnabled(true);
			textinputlayout_runtime.setError("Runtime is required!");
			validationRuntime = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_runtime.setErrorEnabled(false);
			validationRuntime = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_vote.getText().toString().equals("")) {
			textinputlayout_vote.setErrorEnabled(true);
			textinputlayout_vote.setError("Vote is required!");
			validationVote = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_vote.setErrorEnabled(false);
			validationVote = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_genres.getText().toString().equals("")) {
			textinputlayout_genres.setErrorEnabled(true);
			textinputlayout_genres.setError("Genres is required!");
			validationGenres = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_genres.setErrorEnabled(false);
			validationGenres = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_language.getText().toString().equals("")) {
			textinputlayout_language.setErrorEnabled(true);
			textinputlayout_language.setError("Language is required!");
			validationLanguage = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_language.setErrorEnabled(false);
			validationLanguage = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_trailerkey.getText().toString().equals("")) {
			textinputlayout_trailerkey.setErrorEnabled(true);
			textinputlayout_trailerkey.setError("Trailer Key is required!");
			validationTrailer = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_trailerkey.setErrorEnabled(false);
			validationTrailer = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_overview.getText().toString().equals("")) {
			textinputlayout_overview.setErrorEnabled(true);
			textinputlayout_overview.setError("Overview is required!");
			validationOverview = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_overview.setErrorEnabled(false);
			validationOverview = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_poster.getText().toString().equals("")) {
			textinputlayout_poster.setErrorEnabled(true);
			textinputlayout_poster.setError("Poster is required!");
			validationPoster = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_poster.setErrorEnabled(false);
			validationPoster = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_backdrop.getText().toString().equals("")) {
			textinputlayout_backdrop.setErrorEnabled(true);
			textinputlayout_backdrop.setError("Backdrop is required!");
			validationBackdrop = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_backdrop.setErrorEnabled(false);
			validationBackdrop = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_size.getText().toString().equals("")) {
			textinputlayout_size.setErrorEnabled(true);
			textinputlayout_size.setError("Size is required!");
			validationSize = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_size.setErrorEnabled(false);
			validationSize = true;
			_TransitionManager(linear_background, 300);
		}
		if (edittext_url.getText().toString().equals("")) {
			textinputlayout_url.setErrorEnabled(true);
			textinputlayout_url.setError("Movie Url is required!");
			validationMovieUrl = false;
			_TransitionManager(linear_background, 300);
		}
		else {
			textinputlayout_url.setErrorEnabled(false);
			validationMovieUrl = true;
			_TransitionManager(linear_background, 300);
		}
	}
	
	
	public void _SetHeight() {
	}
	private void setRecyclerViewHeightBasedOnItems(RecyclerView recyclerView) {
		RecyclerView.Adapter<?> adapter = recyclerView.getAdapter();
		if (adapter == null) return;
		
		int totalHeight = 0;
		ViewGroup.MarginLayoutParams layoutParams = (ViewGroup.MarginLayoutParams) recyclerView.getLayoutParams();
		
		// Measure each item including margins
		for (int i = 0; i < adapter.getItemCount(); i++) {
			View itemView = adapter.createViewHolder(recyclerView, adapter.getItemViewType(i)).itemView;
			itemView.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
			int itemHeight = itemView.getMeasuredHeight();
			
			// Add bottom margin for each item except the last one
			if (i < adapter.getItemCount() - 1) {
				itemHeight += ((ViewGroup.MarginLayoutParams) itemView.getLayoutParams()).bottomMargin;
			}
			
			totalHeight += itemHeight;
		}
		
		// Add padding of RecyclerView
		totalHeight += recyclerView.getPaddingTop() + recyclerView.getPaddingBottom();
		
		// Set RecyclerView height
		ViewGroup.LayoutParams params = recyclerView.getLayoutParams();
		params.height = totalHeight;
		recyclerView.setLayoutParams(params);
		
		// Optionally disable scrolling
		recyclerView.setNestedScrollingEnabled(false);
	}
	{
	}
	
	
	public void _setProgressBarColor(final ProgressBar _progressbar, final String _color) {
		if (android.os.Build.VERSION.SDK_INT >= 21) {
			_progressbar.getIndeterminateDrawable().setColorFilter(Color.parseColor(_color), PorterDuff.Mode.SRC_IN);
		}
	}
	
	public class Recyclerview_logoAdapter extends RecyclerView.Adapter<Recyclerview_logoAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Recyclerview_logoAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.logos, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			
			final RelativeLayout linear_base = _view.findViewById(R.id.linear_base);
			final ImageView imageview_logo = _view.findViewById(R.id.imageview_logo);
			final LinearLayout linear_notsupport = _view.findViewById(R.id.linear_notsupport);
			final TextView textview_notsupported = _view.findViewById(R.id.textview_notsupported);
			
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_view.setLayoutParams(_lp);
			linear_base.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)15, 0xFF292929));
			if (_data.get((int)_position).containsKey("file_path")) {
				if (_data.get((int) _position).get("file_path").toString().contains(".svg")) {
					textview_notsupported.setVisibility(View.VISIBLE);
					imageview_logo.setImageResource(R.drawable.logoadmin);
				} else {
					textview_notsupported.setVisibility(View.INVISIBLE);
					_ImageView_Loading(imageview_logo, 15, 80, "https://image.tmdb.org/t/p/original".concat(_data.get((int) _position).get("file_path").toString()));
				}
			} else {
				imageview_logo.setImageResource(R.drawable.logoadmin);
			}
			imageview_logo.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					imageview_logo.startAnimation(fade_in);
					if (_data.get((int) _position).get("file_path").toString().contains(".svg")) SketchwareUtil.showMessage(getApplicationContext(), "Not Supported"); else edittext_logo.setText(_data.get((int) _position).get("file_path").toString());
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
	
	public class Recyclerview_LinksAdapter extends RecyclerView.Adapter<Recyclerview_LinksAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Recyclerview_LinksAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.link_cus, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			
			final LinearLayout linear_base = _view.findViewById(R.id.linear_base);
			final TextView file_nametxt = _view.findViewById(R.id.file_nametxt);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final TextView file_linktxt = _view.findViewById(R.id.file_linktxt);
			final TextView file_typtxt = _view.findViewById(R.id.file_typtxt);
			final TextView textview5 = _view.findViewById(R.id.textview5);
			final TextView file_sizetxt = _view.findViewById(R.id.file_sizetxt);
			
			linear_base.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)15, 0xFF111111));
			file_nametxt.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			file_linktxt.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			file_typtxt.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview5.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			file_sizetxt.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			if (_data.get((int)_position).containsKey("file_name")) file_nametxt.setText(_data.get((int) _position).get("file_name").toString()); else file_nametxt.setText("N/A");
			if (_data.get((int)_position).containsKey("file_type")) file_typtxt.setText(_data.get((int) _position).get("file_type").toString()); else file_typtxt.setText("N/A");
			if (_data.get((int)_position).containsKey("file_size")) file_sizetxt.setText(_data.get((int) _position).get("file_size").toString()); else file_sizetxt.setText("N/A");
			if (_data.get((int)_position).containsKey("file_link")) file_linktxt.setText(_data.get((int) _position).get("file_link").toString()); else file_linktxt.setText("N/A");
			linear_base.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					linear_base.startAnimation(fade_in);
					d.setTitle("Set Or Play?");
					d.setPositiveButton("Set", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							if (_data.get((int)_position).containsKey("file_link")) edittext_url.setText(_data.get((int) _position).get("file_link").toString()); else SketchwareUtil.showMessage(getApplicationContext(), "Link Is Not Available For The Selected File!!!");
							if (_data.get((int)_position).containsKey("file_size")) {
								fromAPI = true;
								edittext_size.setText(_data.get((int) _position).get("file_size").toString());
							} else {
								SketchwareUtil.showMessage(getApplicationContext(), "Size Is Not Available For The Selected File!!!");
							}
						}
					});
					d.setNegativeButton("Play", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							if (_data.get((int)_position).containsKey("file_link")) {
								intent.setClass(getApplicationContext(), WebPlayerActivity.class);
								intent.putExtra("Poster", edittext_poster.getText().toString());
								intent.putExtra("Link", _data.get((int) _position).get("file_link").toString());
								startActivity(intent);
							} else {
								SketchwareUtil.showMessage(getApplicationContext(), "Link Is Not Available For The Selected File!!!");
							}
						}
					});
					d.create().show();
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