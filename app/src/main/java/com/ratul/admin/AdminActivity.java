package com.ratul.admin;

import android.animation.*;
import android.app.*;
import android.content.*;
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
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.github.angads25.filepicker.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import java.io.*;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import android.content.pm.PackageManager;
import android.Manifest;

public class AdminActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private String accessToken = "";
	private String accessTokenError = "";
	private String ProjectID = "";
	private HashMap<String, Object> notification_Map = new HashMap<>();
	private String onSuccess = "";
	private String onError = "";
	private String fontName = "";
	private String typeace = "";
	
	private LinearLayout linear_background;
	private LinearLayout linear_logobar;
	private LinearLayout linear_base;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private ImageView imageview1;
	private TextView textview_m;
	private TextView textview_o;
	private TextView textview_v;
	private TextView textview_i;
	private TextView textview_e;
	private TextView textview_1;
	private LinearLayout linear_maintenance;
	private TextView textview_maintenance;
	private LinearLayout linear_maintenance_switch;
	private TextView textview_maintanaceOff;
	private Switch switch_maintenance;
	private TextView textview_maintanaceOn;
	
	private DatabaseReference Admin = _firebase.getReference("Admin");
	private ChildEventListener _Admin_child_listener;
	private Calendar cal = Calendar.getInstance();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.admin);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_background = findViewById(R.id.linear_background);
		linear_logobar = findViewById(R.id.linear_logobar);
		linear_base = findViewById(R.id.linear_base);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		imageview1 = findViewById(R.id.imageview1);
		textview_m = findViewById(R.id.textview_m);
		textview_o = findViewById(R.id.textview_o);
		textview_v = findViewById(R.id.textview_v);
		textview_i = findViewById(R.id.textview_i);
		textview_e = findViewById(R.id.textview_e);
		textview_1 = findViewById(R.id.textview_1);
		linear_maintenance = findViewById(R.id.linear_maintenance);
		textview_maintenance = findViewById(R.id.textview_maintenance);
		linear_maintenance_switch = findViewById(R.id.linear_maintenance_switch);
		textview_maintanaceOff = findViewById(R.id.textview_maintanaceOff);
		switch_maintenance = findViewById(R.id.switch_maintenance);
		textview_maintanaceOn = findViewById(R.id.textview_maintanaceOn);
		
		switch_maintenance.setOnCheckedChangeListener((_buttonView, _isChecked) -> {
			if (_isChecked) {
				cal = Calendar.getInstance();
				map = new HashMap<>();
				map.put("Maintenance", "True");
				map.put("Title", "Movies+ Is Under Maintenance");
				map.put("Description", "Dear users, our app is currently undergoing scheduled maintenance to enhance your experience. We apologize for any inconvenience and appreciate your patience. Please check back soon as we work to get everything back up and running smoothly.");
				map.put("Time", new SimpleDateFormat("dd-MM-yyyy").format(cal.getTime()).concat(" ".concat(new SimpleDateFormat("HH:mm:ss").format(cal.getTime()))));
				Admin.child("Maintenance").updateChildren(map);
				notification_Map = new HashMap<>();
				notification_Map.put("title", "Maintenance ⚠️");
				notification_Map.put("body", "Dear users, our app is currently undergoing scheduled maintenance to enhance your experience. We apologize for any inconvenience and appreciate your patience. Please check back soon as we work to get everything back up and running smoothly.");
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
				
			} else {
				cal = Calendar.getInstance();
				map = new HashMap<>();
				map.put("Maintenance", "False");
				map.put("Title", "Movies+ Is Under Maintenance");
				map.put("Description", "Good news! The scheduled maintenance has been successfully completed. Thank you for your patience. You can now enjoy our services with improved performance and new features.");
				map.put("Time", new SimpleDateFormat("dd-MM-yyyy").format(cal.getTime()).concat(" ".concat(new SimpleDateFormat("HH:mm:ss").format(cal.getTime()))));
				Admin.child("Maintenance").updateChildren(map);
				notification_Map = new HashMap<>();
				notification_Map.put("title", "Maintenance ✅️");
				notification_Map.put("body", "Good news! The scheduled maintenance has been successfully completed. Thank you for your patience. You can now enjoy our services with improved performance and new features.");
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
				
			}
		});
		
		_Admin_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Maintenance")) {
					if (_childValue.get("Maintenance").toString().equals("True")) switch_maintenance.setChecked(true); else switch_maintenance.setChecked(false);
				} else {
					switch_maintenance.setChecked(false);
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Maintenance")) {
					if (_childValue.get("Maintenance").toString().equals("True")) switch_maintenance.setChecked(true); else switch_maintenance.setChecked(false);
				} else {
					switch_maintenance.setChecked(false);
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Maintenance")) {
					if (_childValue.get("Maintenance").toString().equals("True")) switch_maintenance.setChecked(true); else switch_maintenance.setChecked(false);
				} else {
					switch_maintenance.setChecked(false);
				}
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Admin.addChildEventListener(_Admin_child_listener);
	}
	
	private void initializeLogic() {
		_UI();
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
		linear_background.setBackgroundColor(0xFF111111);
		linear_logobar.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_base.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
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
	
	
	public void _TransitionManager(final View _view, final double _duration) {
		LinearLayout viewgroup =(LinearLayout) _view;
		
		android.transition.AutoTransition autoTransition = new android.transition.AutoTransition(); autoTransition.setDuration((long)_duration); android.transition.TransitionManager.beginDelayedTransition(viewgroup, autoTransition);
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