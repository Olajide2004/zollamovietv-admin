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
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.github.angads25.filepicker.*;
import com.google.android.material.button.*;
import com.google.android.material.textfield.*;
import com.google.firebase.FirebaseApp;
import java.io.*;
import java.text.*;
import java.util.*;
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

public class UsersNotificationActivity extends AppCompatActivity {
	
	private String fontName = "";
	private String typeace = "";
	private String accessToken = "";
	private String accessTokenError = "";
	private String ProjectID = "";
	private boolean validationTitle = false;
	private boolean validationMessage = false;
	private HashMap<String, Object> notification_Map = new HashMap<>();
	private String onSuccess = "";
	private String onError = "";
	
	private LinearLayout linear_background;
	private LinearLayout linear_logobar;
	private LinearLayout linear_accesstoken;
	private LinearLayout linear_notification;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private ImageView imageview1;
	private TextView textview_m;
	private TextView textview_o;
	private TextView textview_v;
	private TextView textview_i;
	private TextView textview_e;
	private TextView textview_1;
	private ProgressBar progressbar_accesstoken;
	private TextView textview_accesstoken;
	private TextView textview_info1;
	private TextInputLayout textinputlayout_title;
	private TextInputLayout textinputlayout_message;
	private TextInputLayout textinputlayout_image;
	private LinearLayout linear_reponse;
	private LinearLayout linear_buttons;
	private EditText edittext_title;
	private EditText edittext_message;
	private EditText edittext_image;
	private ProgressBar progressbar_notification;
	private TextView textview_response;
	private MaterialButton materialbutton_sendtousers;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.users_notification);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_background = findViewById(R.id.linear_background);
		linear_logobar = findViewById(R.id.linear_logobar);
		linear_accesstoken = findViewById(R.id.linear_accesstoken);
		linear_notification = findViewById(R.id.linear_notification);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		imageview1 = findViewById(R.id.imageview1);
		textview_m = findViewById(R.id.textview_m);
		textview_o = findViewById(R.id.textview_o);
		textview_v = findViewById(R.id.textview_v);
		textview_i = findViewById(R.id.textview_i);
		textview_e = findViewById(R.id.textview_e);
		textview_1 = findViewById(R.id.textview_1);
		progressbar_accesstoken = findViewById(R.id.progressbar_accesstoken);
		textview_accesstoken = findViewById(R.id.textview_accesstoken);
		textview_info1 = findViewById(R.id.textview_info1);
		textinputlayout_title = findViewById(R.id.textinputlayout_title);
		textinputlayout_message = findViewById(R.id.textinputlayout_message);
		textinputlayout_image = findViewById(R.id.textinputlayout_image);
		linear_reponse = findViewById(R.id.linear_reponse);
		linear_buttons = findViewById(R.id.linear_buttons);
		edittext_title = findViewById(R.id.edittext_title);
		edittext_message = findViewById(R.id.edittext_message);
		edittext_image = findViewById(R.id.edittext_image);
		progressbar_notification = findViewById(R.id.progressbar_notification);
		textview_response = findViewById(R.id.textview_response);
		materialbutton_sendtousers = findViewById(R.id.materialbutton_sendtousers);
		
		materialbutton_sendtousers.setOnClickListener(_v -> {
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
			if (edittext_message.getText().toString().equals("")) {
				textinputlayout_message.setErrorEnabled(true);
				textinputlayout_message.setError("Message is required!");
				validationMessage = false;
				_TransitionManager(linear_background, 300);
			}
			else {
				textinputlayout_message.setErrorEnabled(false);
				validationMessage = true;
				_TransitionManager(linear_background, 300);
			}
			if (validationTitle && validationMessage) {
				progressbar_notification.setVisibility(View.VISIBLE);
				_TransitionManager(linear_background, 300);
				notification_Map = new HashMap<>();
				notification_Map.put("title", edittext_title.getText().toString());
				notification_Map.put("body", edittext_message.getText().toString());
				notification_Map.put("image", edittext_image.getText().toString());
				FCMNotificationSender.sendNotification( notification_Map, "all", "", ProjectID, accessToken, new FCMNotificationSender.onResponse() {
					@Override
					public void onSuccess(String response) {
						// Handle success
						onSuccess = response;
						textview_response.setText(onSuccess);
						progressbar_notification.setVisibility(View.GONE);
						_TransitionManager(linear_background, 300);
					}
					
					@Override
					public void onError(String error) {
						// Handle error
						onError = error;
						textview_response.setText(onError);
						progressbar_notification.setVisibility(View.GONE);
						_TransitionManager(linear_background, 300);
					}
				});
				
			}
		});
	}
	
	private void initializeLogic() {
		_UI();
		progressbar_notification.setVisibility(View.GONE);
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
							textview_accesstoken.setText("AccessToken Received");
							materialbutton_sendtousers.setEnabled(true);
							materialbutton_sendtousers.setBackgroundColor(0xFF111111);
							progressbar_accesstoken.setVisibility(View.GONE);
							_TransitionManager(linear_background, 300);
						}
						
						@Override
						public void onError(String error) {
							accessTokenError = error;
							textview_accesstoken.setText("Failed To Get AccessToken");
							progressbar_accesstoken.setVisibility(View.GONE);
							_TransitionManager(linear_background, 300);
						}
					});
				}
			} catch (Exception e) {
				accessTokenError = "Error: " + e.getMessage();
			}
		} catch (Exception e) {
			textview_accesstoken.setText(e.getMessage());
			progressbar_accesstoken.setVisibility(View.GONE);
			_TransitionManager(linear_background, 300);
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
		linear_notification.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		linear_accesstoken.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		materialbutton_sendtousers.setBackgroundColor(0xFFE57373);
		textview_response.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 0);
		textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		_setProgressBarColor(progressbar_accesstoken, "#FFF71B24");
		_setProgressBarColor(progressbar_notification, "#FFF71B24");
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
	
	
	public void _setProgressBarColor(final ProgressBar _progressbar, final String _color) {
		if (android.os.Build.VERSION.SDK_INT >= 21) {
			_progressbar.getIndeterminateDrawable().setColorFilter(Color.parseColor(_color), PorterDuff.Mode.SRC_IN);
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