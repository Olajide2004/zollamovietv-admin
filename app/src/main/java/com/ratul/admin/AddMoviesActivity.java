package com.ratul.admin;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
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
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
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

public class AddMoviesActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String fontName = "";
	private String typeace = "";
	private String jsonData = "";
	private HashMap<String, Object> resultMap = new HashMap<>();
	private String Trailer_Key = "";
	private boolean validationTmdbID = false;
	private boolean validationName = false;
	private boolean validationYear = false;
	private String jsonResponse = "";
	private double ID = 0;
	private String Api_key = "";
	private boolean MB_GB = false;
	private boolean Adult = false;
	private boolean Manual_TMDB = false;
	private boolean validationSize = false;
	private boolean validationMovieUrl = false;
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
	private HashMap<String, Object> map = new HashMap<>();
	private String PushKey = "";
	private String Cast = "";
	private HashMap<String, Object> logo_Map = new HashMap<>();
	private String logoPath = "";
	private String linkData = "";
	private HashMap<String, Object> link_Map = new HashMap<>();
	private HashMap<String, Object> Header = new HashMap<>();
	private boolean fromAPI = false;
	private double displayWidth = 0;
	private double displayHeight = 0;
	private String moviesArray = "";
	
	private ArrayList<HashMap<String, Object>> castList = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> logo_Listmap = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> link_Listmap = new ArrayList<>();
	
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
	private LinearLayout linear_vbase;
	private LinearLayout linear_manual_auto;
	private TextView textview_info;
	private TextView textview_search1;
	private LinearLayout linear_Seach_name;
	private TextView textview_search2;
	private LinearLayout linear_search_ID;
	private LinearLayout linear_topimage_search;
	private LinearLayout linear_add_movie;
	private LinearLayout linear_switch;
	private TextView textview_info1;
	private Switch switch_manual_auto;
	private TextView textview_info2;
	private TextInputLayout textinputlayout_movie_name;
	private TextInputLayout textinputlayout_year_name;
	private LinearLayout linear_searchbutton_Name;
	private EditText edittext_movie_name;
	private EditText edittext_Year;
	private ImageView imageview_search_name;
	private TextInputLayout textinputlayout_tmdb_id;
	private LinearLayout linear_searchbutton_ID;
	private EditText edittext_tmdb_id;
	private ImageView imageview_search_id;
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
	private LinearLayout linear_size;
	private TextInputLayout textinputlayout_url;
	private TextInputLayout textinputlayout_logo;
	private LinearLayout linear_logoselect;
	private Switch switch_adult;
	private LinearLayout linear_Buttons;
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
	private TextInputLayout textinputlayout_size;
	private TextView textview_mb_gb;
	private Switch switch_mb_gb;
	private EditText edittext_size;
	private EditText edittext_url;
	private EditText edittext_logo;
	private TextView textview_info3;
	private RecyclerView recyclerview_logo;
	private MaterialButton materialbutton_submit;
	private MaterialButton materialbutton_Getlinks;
	private ProgressBar progressbar_loading;
	private RecyclerView recyclerview_Links;
	
	private RequestNetwork Tmdb_Request;
	private RequestNetwork.RequestListener _Tmdb_Request_request_listener;
	private RequestNetwork Tmdb_Request_Name;
	private RequestNetwork.RequestListener _Tmdb_Request_Name_request_listener;
	private DatabaseReference Movies = _firebase.getReference("Movies");
	private ChildEventListener _Movies_child_listener;
	private SharedPreferences Keys;
	private RequestNetwork Get_Links;
	private RequestNetwork.RequestListener _Get_Links_request_listener;
	private AlertDialog.Builder d;
	private Intent intent = new Intent();
	private  dynamic;
	private OnCompleteListener cloudMessage_onCompleteListener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.add_movies);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE}, 1000);} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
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
		linear_vbase = findViewById(R.id.linear_vbase);
		linear_manual_auto = findViewById(R.id.linear_manual_auto);
		textview_info = findViewById(R.id.textview_info);
		textview_search1 = findViewById(R.id.textview_search1);
		linear_Seach_name = findViewById(R.id.linear_Seach_name);
		textview_search2 = findViewById(R.id.textview_search2);
		linear_search_ID = findViewById(R.id.linear_search_ID);
		linear_topimage_search = findViewById(R.id.linear_topimage_search);
		linear_add_movie = findViewById(R.id.linear_add_movie);
		linear_switch = findViewById(R.id.linear_switch);
		textview_info1 = findViewById(R.id.textview_info1);
		switch_manual_auto = findViewById(R.id.switch_manual_auto);
		textview_info2 = findViewById(R.id.textview_info2);
		textinputlayout_movie_name = findViewById(R.id.textinputlayout_movie_name);
		textinputlayout_year_name = findViewById(R.id.textinputlayout_year_name);
		linear_searchbutton_Name = findViewById(R.id.linear_searchbutton_Name);
		edittext_movie_name = findViewById(R.id.edittext_movie_name);
		edittext_Year = findViewById(R.id.edittext_Year);
		imageview_search_name = findViewById(R.id.imageview_search_name);
		textinputlayout_tmdb_id = findViewById(R.id.textinputlayout_tmdb_id);
		linear_searchbutton_ID = findViewById(R.id.linear_searchbutton_ID);
		edittext_tmdb_id = findViewById(R.id.edittext_tmdb_id);
		imageview_search_id = findViewById(R.id.imageview_search_id);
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
		linear_size = findViewById(R.id.linear_size);
		textinputlayout_url = findViewById(R.id.textinputlayout_url);
		textinputlayout_logo = findViewById(R.id.textinputlayout_logo);
		linear_logoselect = findViewById(R.id.linear_logoselect);
		switch_adult = findViewById(R.id.switch_adult);
		linear_Buttons = findViewById(R.id.linear_Buttons);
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
		textinputlayout_size = findViewById(R.id.textinputlayout_size);
		textview_mb_gb = findViewById(R.id.textview_mb_gb);
		switch_mb_gb = findViewById(R.id.switch_mb_gb);
		edittext_size = findViewById(R.id.edittext_size);
		edittext_url = findViewById(R.id.edittext_url);
		edittext_logo = findViewById(R.id.edittext_logo);
		textview_info3 = findViewById(R.id.textview_info3);
		recyclerview_logo = findViewById(R.id.recyclerview_logo);
		materialbutton_submit = findViewById(R.id.materialbutton_submit);
		materialbutton_Getlinks = findViewById(R.id.materialbutton_Getlinks);
		progressbar_loading = findViewById(R.id.progressbar_loading);
		recyclerview_Links = findViewById(R.id.recyclerview_Links);
		Tmdb_Request = new RequestNetwork(this);
		Tmdb_Request_Name = new RequestNetwork(this);
		Keys = getSharedPreferences("Keys", Activity.MODE_PRIVATE);
		Get_Links = new RequestNetwork(this);
		d = new AlertDialog.Builder(this);
		
		switch_manual_auto.setOnCheckedChangeListener((_buttonView, _isChecked) -> {
			if (_isChecked) {
				Manual_TMDB = true;
				linear_Seach_name.setVisibility(View.VISIBLE);
				linear_search_ID.setVisibility(View.VISIBLE);
				textview_search1.setVisibility(View.VISIBLE);
				textview_search2.setVisibility(View.VISIBLE);
				edittext_title.setEnabled(true);
				edittext_year.setEnabled(false);
				edittext_runtime.setEnabled(false);
				edittext_vote.setEnabled(false);
				edittext_genres.setEnabled(false);
				edittext_language.setEnabled(false);
				edittext_trailerkey.setEnabled(false);
				switch_adult.setEnabled(false);
				edittext_poster.setEnabled(false);
				edittext_backdrop.setEnabled(false);
				edittext_overview.setEnabled(false);
				_TransitionManager(linear_background, 300);
			} else {
				Manual_TMDB = false;
				linear_Seach_name.setVisibility(View.GONE);
				linear_search_ID.setVisibility(View.GONE);
				textview_search1.setVisibility(View.GONE);
				textview_search2.setVisibility(View.GONE);
				edittext_title.setEnabled(true);
				edittext_year.setEnabled(true);
				edittext_runtime.setEnabled(true);
				edittext_vote.setEnabled(true);
				edittext_genres.setEnabled(true);
				edittext_language.setEnabled(true);
				edittext_trailerkey.setEnabled(true);
				switch_adult.setEnabled(true);
				edittext_poster.setEnabled(true);
				edittext_backdrop.setEnabled(true);
				edittext_overview.setEnabled(true);
				_TransitionManager(linear_background, 300);
			}
		});
		
		linear_searchbutton_Name.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_searchbutton_Name.startAnimation(fade_in);
			if (edittext_movie_name.getText().toString().equals("")) {
				textinputlayout_movie_name.setErrorEnabled(true);
				textinputlayout_movie_name.setError("Name Is Required!");
				validationName = false;
				_TransitionManager(linear_background, 300);
			}
			else {
				textinputlayout_movie_name.setErrorEnabled(false);
				validationName = true;
				_TransitionManager(linear_background, 300);
			}
			if (edittext_Year.getText().toString().equals("")) {
				textinputlayout_year_name.setErrorEnabled(true);
				textinputlayout_year_name.setError("Year is Required!");
				validationYear = false;
				_TransitionManager(linear_background, 300);
			}
			else {
				textinputlayout_year_name.setErrorEnabled(false);
				validationYear = true;
				_TransitionManager(linear_background, 300);
			}
			if (validationName && validationYear) {
				linear_logoselect.setVisibility(View.GONE);
				_TransitionManager(linear_background, 300);
				Tmdb_Request_Name.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/search/movie?api_key=".concat(Api_key.concat("&page=1&primary_release_year=".concat(edittext_Year.getText().toString().concat("&sort_by=popularity.desc".concat("&query=".concat(edittext_movie_name.getText().toString())))))), "", _Tmdb_Request_Name_request_listener);
			}
		});
		
		edittext_movie_name.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_movie_name.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		edittext_Year.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_year_name.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		linear_searchbutton_ID.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_searchbutton_ID.startAnimation(fade_in);
			if (edittext_tmdb_id.getText().toString().equals("")) {
				textinputlayout_tmdb_id.setErrorEnabled(true);
				textinputlayout_tmdb_id.setError("Tmdb ID Required!");
				validationTmdbID = false;
				_TransitionManager(linear_background, 300);
			}
			else {
				textinputlayout_tmdb_id.setErrorEnabled(false);
				validationTmdbID = true;
				_TransitionManager(linear_background, 300);
			}
			if (validationTmdbID) {
				linear_logoselect.setVisibility(View.GONE);
				_TransitionManager(linear_background, 300);
				Tmdb_Request.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/movie/".concat(Uri.parse(edittext_tmdb_id.getText().toString()).getLastPathSegment().concat("?api_key=".concat(Api_key.concat("&append_to_response=videos,credits,images")))), "", _Tmdb_Request_request_listener);
			}
		});
		
		edittext_tmdb_id.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				textinputlayout_tmdb_id.setErrorEnabled(false);
				_TransitionManager(linear_background, 300);
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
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
			if (Manual_TMDB) {
				//Adding Through TMDB
				_validationTmdb();
				if (validationSize && validationMovieUrl) {
					PushKey = Movies.push().getKey();
					map = new HashMap<>();
					map.put("Title", resultMap.get("Title").toString());
					if (resultMap.get("Year").toString().equals("n/a")) map.put("Year", resultMap.get("Year").toString()); else map.put("Year", resultMap.get("Year").toString().substring(0, 4));
					map.put("Vote", resultMap.get("Vote").toString());
					map.put("Runtime", resultMap.get("Runtime").toString());
					map.put("Overview", resultMap.get("Overview").toString());
					if (resultMap.get("Genres").toString().equals("")) {
						map.put("Genres", "n/a");
					} else {
						if (resultMap.get("Genres").toString().equals("n/a")) map.put("Genres", resultMap.get("Genres").toString()); else map.put("Genres", resultMap.get("Genres").toString().replace("[", "").replace("]", ""));
					}
					map.put("Trailer", resultMap.get("Trailer").toString());
					map.put("Language", resultMap.get("Language").toString().trim());
					map.put("Poster", resultMap.get("Poster").toString());
					map.put("Backdrop", resultMap.get("Backdrop").toString());
					map.put("Adult", resultMap.get("Adult").toString());
					if (fromAPI) {
						map.put("Size", edittext_size.getText().toString());
					} else {
						if (MB_GB) map.put("Size", edittext_size.getText().toString().concat(" MB")); else map.put("Size", edittext_size.getText().toString().concat(" GB"));
					}
					map.put("Link", edittext_url.getText().toString());
					map.put("Tagline", resultMap.get("Tagline").toString());
					map.put("tmdbID", resultMap.get("tmdbID").toString());
					map.put("imdbID", resultMap.get("imdbID").toString());
					Gson gson = new Gson();
					try {
						JsonObject jsonObject = JsonParser.parseString(jsonData).getAsJsonObject();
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
						map.put("Cast", castList);
					} catch (Exception e) {
						map.put("Cast", "[]");
					}
					if (edittext_logo.getText().toString().equals("n/a")) map.put("Logo", "n/a"); else map.put("Logo", logoPath);
					map.put("PushKey", PushKey);
					map.put("Type", "TMDB");
					map.put("Status", "Active");
					Movies.child(PushKey).updateChildren(map);
					map.clear();
					SketchwareUtil.showMessage(getApplicationContext(), "Movie Added ✅️");
					_ClearAll();
				}
			} else {
				//Adding Manually
				_validationManual();
				if (validationTitle && (validationYears && (validationRuntime && (validationVote && (validationGenres && (validationLanguage && (validationTrailer && (validationOverview && (validationPoster && (validationBackdrop && (validationSize && validationMovieUrl))))))))))) {
					PushKey = Movies.push().getKey();
					map = new HashMap<>();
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
					if (MB_GB) map.put("Size", edittext_size.getText().toString().concat(" MB")); else map.put("Size", edittext_size.getText().toString().concat(" GB"));
					map.put("Link", edittext_url.getText().toString());
					map.put("Logo", "n/a");
					map.put("Tagline", "n/a");
					map.put("Cast", "[]");
					map.put("tmdbID", "n/a");
					map.put("imdbID", "n/a");
					map.put("PushKey", PushKey);
					map.put("Type", "Manual");
					map.put("Status", "Active");
					Movies.child(PushKey).updateChildren(map);
					map.clear();
					SketchwareUtil.showMessage(getApplicationContext(), "Movie Added ✅️");
					_ClearAll();
				}
			}
		});
		
		materialbutton_Getlinks.setOnClickListener(_v -> {
			Header = new HashMap<>();
			Header.put("X-RapidAPI-Key", "388f6aeb7emsh39b7c961a6b384dp16c43ejsnc7055ae371dd");
			Header.put("X-RapidAPI-Host", "filepursuit.p.rapidapi.com");
			Get_Links.setHeaders(Header);
			Get_Links.startRequestNetwork(RequestNetworkController.GET, "https://filepursuit.p.rapidapi.com/?q=".concat(edittext_title.getText().toString().concat(" ".concat(edittext_year.getText().toString())).concat("&type=video")), "", _Get_Links_request_listener);
			materialbutton_Getlinks.setVisibility(View.GONE);
			progressbar_loading.setVisibility(View.VISIBLE);
			_TransitionManager(linear_background, 300);
		});
		
		_Tmdb_Request_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				resultMap.clear();
				jsonData = _response;
				Gson gson = new Gson();
				try {
					JsonObject jsonObject = JsonParser.parseString(jsonData).getAsJsonObject();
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
					if (!jsonObject.get("title").isJsonNull()) {
						resultMap.put("Title", jsonObject.get("title").getAsString());
					} else {
						if (!jsonObject.get("original_title").isJsonNull()) {
							resultMap.put("Title", jsonObject.get("original_title").getAsString());
						} else {
							resultMap.put("Title", "n/a");
						}
					}
					if (!jsonObject.get("imdb_id").isJsonNull()) {
						resultMap.put("imdbID", jsonObject.get("imdb_id").getAsString());
					} else {
						resultMap.put("imdbID", "n/a");
					}
					if (!jsonObject.get("original_language").isJsonNull()) {
						resultMap.put("Language", jsonObject.get("original_language").getAsString());
					} else {
						resultMap.put("Language", "n/a");
					}
					if (!jsonObject.get("tagline").isJsonNull()) {
						resultMap.put("Tagline", jsonObject.get("tagline").getAsString());
					} else {
						resultMap.put("Tagline", "n/a");
					}
					if (!jsonObject.get("id").isJsonNull()) {
						resultMap.put("tmdbID", jsonObject.get("id").getAsString());
					} else {
						resultMap.put("tmdbID", "n/a");
					}
					if (!jsonObject.get("runtime").isJsonNull()) {
						resultMap.put("Runtime", jsonObject.get("runtime").getAsString());
					} else {
						resultMap.put("Runtime", "n/a");
					}
					if (!jsonObject.get("vote_average").isJsonNull()) {
						resultMap.put("Vote", jsonObject.get("vote_average").getAsString());
					} else {
						resultMap.put("Vote", "n/a");
					}
					if (!jsonObject.get("adult").isJsonNull()) {
						resultMap.put("Adult", jsonObject.get("adult").getAsString());
					} else {
						resultMap.put("Adult", "n/a");
					}
					if (!jsonObject.get("release_date").isJsonNull()) {
						resultMap.put("Year", jsonObject.get("release_date").getAsString());
					} else {
						resultMap.put("Year", "n/a");
					}
					if (!jsonObject.get("overview").isJsonNull()) {
						resultMap.put("Overview", jsonObject.get("overview").getAsString());
					} else {
						resultMap.put("Overview", "n/a");
					}
					JsonArray genresArray = jsonObject.get("genres").getAsJsonArray();
					java.util.List<String> genreNames = new java.util.ArrayList<>();
					for (int i = 0; i < genresArray.size(); i++) {
						JsonObject genreObject = genresArray.get(i).getAsJsonObject();
						genreNames.add(genreObject.get("name").getAsString());
					}
					resultMap.put("Genres", genreNames);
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
							edittext_logo.setText(logo_Map.get("Logo").toString());
						} else {
							logo_Listmap = new Gson().fromJson(logo_Map.get("Logo").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
							if (logo_Listmap.size() > 0) {
								recyclerview_logo.setAdapter(new Recyclerview_logoAdapter(logo_Listmap));
								linear_logoselect.setVisibility(View.VISIBLE);
								_TransitionManager(linear_background, 300);
							} else {
								if (logo_Listmap.get((int)0).containsKey("file_path")) {
									if (logo_Listmap.get(0).get("file_path").toString().contains(".svg")) {
										edittext_logo.setText("n/a");
										logoPath = "n/a";
									} else {
										edittext_logo.setText("https://image.tmdb.org/t/p/original".concat(logo_Listmap.get(0).get("file_path").toString()));
										logoPath = logo_Listmap.get(0).get("file_path").toString();
									}
								} else {
									edittext_logo.setText("n/a");
									logoPath = "n/a";
								}
							}
						}
					} catch (Exception e) {
						edittext_logo.setText("n/a");
					}
					edittext_tmdb_id.setText("");
					edittext_movie_name.setText("");
					edittext_Year.setText("");
					linear_topimage_search.setVisibility(View.VISIBLE);
					textview_title.setText(resultMap.get("Title").toString());
					if (resultMap.get("Year").toString().equals("n/a")) textview_year.setText(resultMap.get("Year").toString()); else textview_year.setText(resultMap.get("Year").toString().substring(0, 4));
					textview_vote.setText(resultMap.get("Vote").toString());
					_ImageView_Loading(imageview_poster, 15, 80, "https://image.tmdb.org/t/p/original".concat(resultMap.get("Poster").toString()));
					_TransitionManager(linear_background, 300);
					edittext_title.setText(resultMap.get("Title").toString());
					if (resultMap.get("Year").toString().equals("n/a")) edittext_year.setText(resultMap.get("Year").toString()); else edittext_year.setText(resultMap.get("Year").toString().substring(0, 4));
					edittext_runtime.setText(resultMap.get("Runtime").toString());
					edittext_vote.setText(resultMap.get("Vote").toString());
					if (resultMap.get("Genres").toString().equals("n/a")) edittext_genres.setText(resultMap.get("Genres").toString()); else edittext_genres.setText(resultMap.get("Genres").toString().replace("[", "").replace("]", ""));
					edittext_language.setText(resultMap.get("Language").toString().trim());
					edittext_trailerkey.setText(resultMap.get("Trailer").toString());
					edittext_overview.setText(resultMap.get("Overview").toString());
					edittext_poster.setText("https://image.tmdb.org/t/p/original".concat(resultMap.get("Poster").toString()));
					edittext_backdrop.setText("https://image.tmdb.org/t/p/original".concat(resultMap.get("Backdrop").toString()));
					if (resultMap.get("Adult").toString().equals("n/a")) {
						Adult = false;
						switch_adult.setChecked(false);
					} else {
						if (resultMap.get("Adult").toString().equals("true")) {
							Adult = true;
							switch_adult.setChecked(true);
						} else {
							Adult = false;
							switch_adult.setChecked(false);
						}
					}
					materialbutton_Getlinks.setEnabled(true);
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), "Movie not found!");
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_Tmdb_Request_Name_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				jsonResponse = _response;
				Gson gson = new Gson();
				try {
					JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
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
					if (ID == 0) SketchwareUtil.showMessage(getApplicationContext(), "Movie not found, try using TMDB ID!"); else Tmdb_Request.startRequestNetwork(RequestNetworkController.GET, "https://api.themoviedb.org/3/movie/".concat(Uri.parse(String.valueOf((long)(ID))).getLastPathSegment().concat("?api_key=".concat(Api_key.concat("&append_to_response=videos,credits,images")))), "", _Tmdb_Request_request_listener);
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
				}
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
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
				try {
					link_Map = new Gson().fromJson(_response, new TypeToken<HashMap<String, Object>>(){}.getType());
					if (link_Map.containsKey("status")) {
						if (link_Map.get("status").toString().equals("success")) {
							if (link_Map.containsKey("files_found")) {
								linkData = (new Gson()).toJson(link_Map.get("files_found"), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
								link_Listmap = new Gson().fromJson(linkData, new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
								recyclerview_Links.setAdapter(new Recyclerview_LinksAdapter(link_Listmap));
								linear_search_Link.setVisibility(View.VISIBLE);
								materialbutton_Getlinks.setVisibility(View.VISIBLE);
								progressbar_loading.setVisibility(View.GONE);
								_TransitionManager(linear_background, 300);
								((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", _response));
							} else {
								SketchwareUtil.showMessage(getApplicationContext(), "Failed To Find The File Your Searching For!!!");
								materialbutton_Getlinks.setVisibility(View.VISIBLE);
								progressbar_loading.setVisibility(View.GONE);
								_TransitionManager(linear_background, 300);
							}
						} else {
							SketchwareUtil.showMessage(getApplicationContext(), "Failed To Find The File Your Searching For!!!");
							materialbutton_Getlinks.setVisibility(View.VISIBLE);
							progressbar_loading.setVisibility(View.GONE);
							_TransitionManager(linear_background, 300);
						}
					} else {
						SketchwareUtil.showMessage(getApplicationContext(), "Failed To Find The File Your Searching For!!!");
						materialbutton_Getlinks.setVisibility(View.VISIBLE);
						progressbar_loading.setVisibility(View.GONE);
						_TransitionManager(linear_background, 300);
					}
				} catch (Exception e) {
					SketchwareUtil.showMessage(getApplicationContext(), "Failed To Find The File Your Searching For!!!");
					materialbutton_Getlinks.setVisibility(View.VISIBLE);
					progressbar_loading.setVisibility(View.GONE);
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
		Manual_TMDB = false;
		_UI();
		if (Keys.contains("TMDB")) {
			if (Keys.getString("TMDB", "").equals("")) {
				switch_manual_auto.setEnabled(false);
			} else {
				Api_key = Keys.getString("TMDB", "");
				switch_manual_auto.setEnabled(true);
			}
		} else {
			switch_manual_auto.setEnabled(false);
		}
		DisplayMetrics displayMetrics = new DisplayMetrics();
		getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
		displayHeight = displayMetrics.heightPixels;
		displayWidth = displayMetrics.widthPixels;
		MB_GB = false;
		Adult = false;
		fromAPI = false;
		switch_adult.setChecked(false);
		switch_mb_gb.setChecked(false);
		edittext_logo.setEnabled(false);
		materialbutton_Getlinks.setEnabled(false);
		textview_mb_gb.setText("GB");
		linear_logoselect.setVisibility(View.GONE);
		linear_search_Link.setVisibility(View.GONE);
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
		textview_search1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_search2.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_info.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_info1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		switch_manual_auto.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_info2.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_title.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_year.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_vote.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		switch_adult.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		materialbutton_submit.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_mb_gb.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		switch_mb_gb.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_info3.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
		textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		vscroll_main.setVerticalScrollBarEnabled(false);
		vscroll_main.setHorizontalScrollBarEnabled(false);
		linear_topimage_search.setVisibility(View.GONE);
		linear_background.setBackgroundColor(0xFF111111);
		linear_logobar.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_search_ID.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_searchbutton_ID.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_topimage_search.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_Seach_name.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_searchbutton_Name.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_add_movie.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_manual_auto.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_logoselect.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF111111));
		recyclerview_logo.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL, false));
		linear_search_Link.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		recyclerview_Links.setLayoutManager(new LinearLayoutManager(this));
		linear_Seach_name.setVisibility(View.GONE);
		linear_search_ID.setVisibility(View.GONE);
		textview_search1.setVisibility(View.GONE);
		textview_search2.setVisibility(View.GONE);
		progressbar_loading.setVisibility(View.GONE);
		_setProgressBarColor(progressbar_loading, "#F71B24");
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
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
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
	
	
	public void _validationTmdb() {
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
	
	
	public void _ClearAll() {
		MB_GB = false;
		Adult = false;
		logo_Listmap.clear();
		switch_adult.setChecked(false);
		switch_mb_gb.setChecked(false);
		linear_logoselect.setVisibility(View.GONE);
		linear_topimage_search.setVisibility(View.GONE);
		imageview_poster.setImageResource(R.drawable.logoadmin);
		linear_search_Link.setVisibility(View.GONE);
		textview_mb_gb.setText("GB");
		edittext_title.setText("");
		edittext_year.setText("");
		edittext_runtime.setText("");
		edittext_vote.setText("");
		edittext_genres.setText("");
		edittext_language.setText("");
		edittext_trailerkey.setText("");
		edittext_overview.setText("");
		edittext_poster.setText("");
		edittext_backdrop.setText("");
		edittext_size.setText("");
		edittext_url.setText("");
		textview_title.setText("");
		textview_year.setText("");
		textview_vote.setText("");
		edittext_logo.setText("");
		_TransitionManager(linear_background, 300);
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
				_ImageView_Loading(imageview_logo, 15, 80, "https://image.tmdb.org/t/p/original".concat(_data.get((int) _position).get("file_path").toString()));
				if (_data.get((int) _position).get("file_path").toString().contains(".svg")) textview_notsupported.setVisibility(View.VISIBLE); else textview_notsupported.setVisibility(View.INVISIBLE);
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
					if (_data.get((int) _position).get("file_path").toString().contains(".svg")) {
						SketchwareUtil.showMessage(getApplicationContext(), "Not Supported");
					} else {
						edittext_logo.setText("https://image.tmdb.org/t/p/original".concat(_data.get((int) _position).get("file_path").toString()));
						logoPath = _data.get((int) _position).get("file_path").toString();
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