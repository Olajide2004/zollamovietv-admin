package com.ratul.admin;

import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.content.*;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.github.angads25.filepicker.*;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import java.io.*;
import java.text.*;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;
import android.content.pm.PackageManager;
import android.Manifest;

public class MainActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String fontName = "";
	private String typeace = "";
	
	private ArrayList<String> no_Movies = new ArrayList<>();
	private ArrayList<String> no_Users = new ArrayList<>();
	private ArrayList<String> no_Bugs = new ArrayList<>();
	private ArrayList<String> no_Requests = new ArrayList<>();
	private ArrayList<String> no_Series = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> lmMovies = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> lmUsers = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> lmRequests = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> lmBug = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> lmSeries = new ArrayList<>();
	
	private LinearLayout linear_background;
	private LinearLayout linear_icon;
	private LinearLayout linear_spacer;
	private ScrollView vscroll_buttons;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private ImageView imageview9;
	private TextView textview_m;
	private TextView textview_o;
	private TextView textview_v;
	private TextView textview_i;
	private TextView textview_e;
	private TextView textview_1;
	private LinearLayout linear_scroll;
	private LinearLayout linear_series;
	private LinearLayout linear_movies;
	private LinearLayout linear_vieworedit;
	private LinearLayout linear_users;
	private LinearLayout linear_update;
	private LinearLayout linear_request;
	private LinearLayout linear_Notification;
	private LinearLayout linear_admin;
	private LinearLayout linear_bug;
	private LinearLayout linear_seriesicon;
	private TextView textview_series;
	private TextView textview_no_series;
	private ImageView imageview1;
	private LinearLayout linear_moviesicon;
	private TextView textview_movies;
	private ImageView imageview2;
	private LinearLayout linear_vieworediticon;
	private TextView textview_vieworedit;
	private TextView textview_no_movies;
	private ImageView imageview3;
	private LinearLayout linear_usersicon;
	private TextView textview_users;
	private TextView textview_no_users;
	private ImageView imageview7;
	private LinearLayout linear_updateicon;
	private TextView textview_update;
	private ImageView imageview5;
	private LinearLayout linear_requesticon;
	private TextView textview_request;
	private TextView textview_no_userrequest;
	private ImageView imageview6;
	private LinearLayout linear_Notificationicon;
	private TextView textview_notif;
	private ImageView imageview4;
	private LinearLayout linear_adminicon;
	private TextView textview_admin;
	private ImageView imageview8;
	private LinearLayout linear_bugicon;
	private TextView textview_bug;
	private TextView textview_no_bugs;
	private ImageView imageview_bugsicon;
	
	private FirebaseAuth Auth;
	private OnCompleteListener<AuthResult> _Auth_create_user_listener;
	private OnCompleteListener<AuthResult> _Auth_sign_in_listener;
	private OnCompleteListener<Void> _Auth_reset_password_listener;
	private OnCompleteListener<Void> Auth_updateEmailListener;
	private OnCompleteListener<Void> Auth_updatePasswordListener;
	private OnCompleteListener<Void> Auth_emailVerificationSentListener;
	private OnCompleteListener<Void> Auth_deleteUserListener;
	private OnCompleteListener<Void> Auth_updateProfileListener;
	private OnCompleteListener<AuthResult> Auth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Auth_googleSignInListener;
	private Intent intent = new Intent();
	private SharedPreferences Keys;
	private DatabaseReference Movies = _firebase.getReference("Movies");
	private ChildEventListener _Movies_child_listener;
	private DatabaseReference Users = _firebase.getReference("Users");
	private ChildEventListener _Users_child_listener;
	private DatabaseReference Requests = _firebase.getReference("Requests");
	private ChildEventListener _Requests_child_listener;
	private DatabaseReference Debug = _firebase.getReference("Debug");
	private ChildEventListener _Debug_child_listener;
	private DatabaseReference Series = _firebase.getReference("Series");
	private ChildEventListener _Series_child_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.main);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_background = findViewById(R.id.linear_background);
		linear_icon = findViewById(R.id.linear_icon);
		linear_spacer = findViewById(R.id.linear_spacer);
		vscroll_buttons = findViewById(R.id.vscroll_buttons);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		imageview9 = findViewById(R.id.imageview9);
		textview_m = findViewById(R.id.textview_m);
		textview_o = findViewById(R.id.textview_o);
		textview_v = findViewById(R.id.textview_v);
		textview_i = findViewById(R.id.textview_i);
		textview_e = findViewById(R.id.textview_e);
		textview_1 = findViewById(R.id.textview_1);
		linear_scroll = findViewById(R.id.linear_scroll);
		linear_series = findViewById(R.id.linear_series);
		linear_movies = findViewById(R.id.linear_movies);
		linear_vieworedit = findViewById(R.id.linear_vieworedit);
		linear_users = findViewById(R.id.linear_users);
		linear_update = findViewById(R.id.linear_update);
		linear_request = findViewById(R.id.linear_request);
		linear_Notification = findViewById(R.id.linear_Notification);
		linear_admin = findViewById(R.id.linear_admin);
		linear_bug = findViewById(R.id.linear_bug);
		linear_seriesicon = findViewById(R.id.linear_seriesicon);
		textview_series = findViewById(R.id.textview_series);
		textview_no_series = findViewById(R.id.textview_no_series);
		imageview1 = findViewById(R.id.imageview1);
		linear_moviesicon = findViewById(R.id.linear_moviesicon);
		textview_movies = findViewById(R.id.textview_movies);
		imageview2 = findViewById(R.id.imageview2);
		linear_vieworediticon = findViewById(R.id.linear_vieworediticon);
		textview_vieworedit = findViewById(R.id.textview_vieworedit);
		textview_no_movies = findViewById(R.id.textview_no_movies);
		imageview3 = findViewById(R.id.imageview3);
		linear_usersicon = findViewById(R.id.linear_usersicon);
		textview_users = findViewById(R.id.textview_users);
		textview_no_users = findViewById(R.id.textview_no_users);
		imageview7 = findViewById(R.id.imageview7);
		linear_updateicon = findViewById(R.id.linear_updateicon);
		textview_update = findViewById(R.id.textview_update);
		imageview5 = findViewById(R.id.imageview5);
		linear_requesticon = findViewById(R.id.linear_requesticon);
		textview_request = findViewById(R.id.textview_request);
		textview_no_userrequest = findViewById(R.id.textview_no_userrequest);
		imageview6 = findViewById(R.id.imageview6);
		linear_Notificationicon = findViewById(R.id.linear_Notificationicon);
		textview_notif = findViewById(R.id.textview_notif);
		imageview4 = findViewById(R.id.imageview4);
		linear_adminicon = findViewById(R.id.linear_adminicon);
		textview_admin = findViewById(R.id.textview_admin);
		imageview8 = findViewById(R.id.imageview8);
		linear_bugicon = findViewById(R.id.linear_bugicon);
		textview_bug = findViewById(R.id.textview_bug);
		textview_no_bugs = findViewById(R.id.textview_no_bugs);
		imageview_bugsicon = findViewById(R.id.imageview_bugsicon);
		Auth = FirebaseAuth.getInstance();
		Keys = getSharedPreferences("Keys", Activity.MODE_PRIVATE);
		
		linear_series.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_series.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), AddSeriesActivity.class);
			startActivity(intent);
		});
		
		linear_movies.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_movies.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), AddMoviesActivity.class);
			startActivity(intent);
		});
		
		linear_vieworedit.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_vieworedit.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), ViewEditMoviesActivity.class);
			startActivity(intent);
		});
		
		linear_users.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_users.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), UsersActivity.class);
			startActivity(intent);
		});
		
		linear_update.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_update.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), UpdateActivity.class);
			startActivity(intent);
		});
		
		linear_request.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_request.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), RequestActivity.class);
			startActivity(intent);
		});
		
		linear_Notification.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_Notification.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), UsersNotificationActivity.class);
			startActivity(intent);
		});
		
		linear_admin.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_admin.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), AdminActivity.class);
			startActivity(intent);
		});
		
		linear_bug.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			linear_bug.startAnimation(fade_in);
			intent.setClass(getApplicationContext(), BugActivity.class);
			startActivity(intent);
		});
		
		_Movies_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Movies.add(_childKey);
				textview_no_movies.setText("[ ".concat(String.valueOf((long)(no_Movies.size())).concat(" ]")));
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Movies.add(_childKey);
				textview_no_movies.setText("[ ".concat(String.valueOf((long)(no_Movies.size())).concat(" ]")));
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Movies.add(_childKey);
				textview_no_movies.setText("[ ".concat(String.valueOf((long)(no_Movies.size())).concat(" ]")));
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Movies.addChildEventListener(_Movies_child_listener);
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Users.add(_childKey);
				textview_no_users.setText("[ ".concat(String.valueOf((long)(no_Users.size())).concat(" ]")));
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Users.add(_childKey);
				textview_no_users.setText("[ ".concat(String.valueOf((long)(no_Users.size())).concat(" ]")));
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Users.add(_childKey);
				textview_no_users.setText("[ ".concat(String.valueOf((long)(no_Users.size())).concat(" ]")));
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Users.addChildEventListener(_Users_child_listener);
		
		_Requests_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Requests.add(_childKey);
				textview_no_userrequest.setText("[ ".concat(String.valueOf((long)(no_Requests.size())).concat(" ]")));
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Requests.add(_childKey);
				textview_no_userrequest.setText("[ ".concat(String.valueOf((long)(no_Requests.size())).concat(" ]")));
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Requests.add(_childKey);
				textview_no_userrequest.setText("[ ".concat(String.valueOf((long)(no_Requests.size())).concat(" ]")));
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Requests.addChildEventListener(_Requests_child_listener);
		
		_Debug_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Bugs.add(_childKey);
				textview_no_bugs.setText("[ ".concat(String.valueOf((long)(no_Bugs.size())).concat(" ]")));
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Bugs.add(_childKey);
				textview_no_bugs.setText("[ ".concat(String.valueOf((long)(no_Bugs.size())).concat(" ]")));
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Bugs.add(_childKey);
				textview_no_bugs.setText("[ ".concat(String.valueOf((long)(no_Bugs.size())).concat(" ]")));
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Debug.addChildEventListener(_Debug_child_listener);
		
		_Series_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Series.add(_childKey);
				textview_no_series.setText("[ ".concat(String.valueOf((long)(no_Series.size())).concat(" ]")));
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Series.add(_childKey);
				textview_no_series.setText("[ ".concat(String.valueOf((long)(no_Series.size())).concat(" ]")));
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				no_Series.add(_childKey);
				textview_no_series.setText("[ ".concat(String.valueOf((long)(no_Series.size())).concat(" ]")));
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Series.addChildEventListener(_Series_child_listener);
		
		Auth_updateEmailListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_updatePasswordListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_emailVerificationSentListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_deleteUserListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_phoneAuthListener = task -> {
			final boolean _success = task.isSuccessful();
			final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
			
		};
		
		Auth_updateProfileListener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		Auth_googleSignInListener = task -> {
			final boolean _success = task.isSuccessful();
			final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
			
		};
		
		_Auth_create_user_listener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			
		};
		
		_Auth_sign_in_listener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
			if (!(_success)) SketchwareUtil.showMessage(getApplicationContext(), _errorMessage);
		};
		
		_Auth_reset_password_listener = _param1 -> {
			final boolean _success = _param1.isSuccessful();
			
		};
	}
	
	private void initializeLogic() {
		_UI();
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
			if (checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_DENIED ||
			checkSelfPermission(Manifest.permission.READ_MEDIA_VIDEO) == PackageManager.PERMISSION_DENIED ||
			checkSelfPermission(Manifest.permission.READ_MEDIA_AUDIO) == PackageManager.PERMISSION_DENIED) {
				requestPermissions(new String[] {
					Manifest.permission.READ_MEDIA_IMAGES,
					Manifest.permission.READ_MEDIA_VIDEO,
					Manifest.permission.READ_MEDIA_AUDIO
				}, 13);
			} else {
				
			}
			
		} else {
			// For Android 10 to Android 12
			if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED ||
			checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
				requestPermissions(new String[] {
					Manifest.permission.READ_EXTERNAL_STORAGE,
					Manifest.permission.WRITE_EXTERNAL_STORAGE
				}, 12);
			} else {
				
			}
		}
		
		//Admin Side Replace service-account.json and TMDB ID
		//Api Keys
		Keys.edit().putString("TMDB", "0f753f44c20497f81f2652e3eaa291bb").commit();
		Auth.signInWithEmailAndPassword("admin@gmail.com", "58535853").addOnCompleteListener(MainActivity.this, _Auth_sign_in_listener);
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
		vscroll_buttons.setVerticalScrollBarEnabled(false);
		vscroll_buttons.setHorizontalScrollBarEnabled(false);
		linear_background.setBackgroundColor(0xFF111111);
		linear_series.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_seriesicon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		linear_movies.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_moviesicon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		linear_vieworedit.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_vieworediticon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		linear_Notification.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_Notificationicon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		linear_update.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_updateicon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		linear_request.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_requesticon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		linear_users.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_usersicon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		linear_admin.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_adminicon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		linear_bug.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_bugicon.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF888888));
		textview_series.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_no_series.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_movies.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_vieworedit.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_no_movies.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_users.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_no_users.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_update.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_request.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_no_userrequest.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_notif.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_admin.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_bug.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_no_bugs.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/font.ttf"), 1);
		textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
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