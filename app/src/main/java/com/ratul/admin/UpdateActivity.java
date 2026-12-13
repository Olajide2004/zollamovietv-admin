package com.ratul.admin;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.content.*;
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
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.widget.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.github.angads25.filepicker.*;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import java.io.*;
import java.io.File;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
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
//filepiker
import com.github.angads25.filepicker.view.FilePickerDialog;
import com.github.angads25.filepicker.model.DialogProperties;
import com.github.angads25.filepicker.model.DialogConfigs;
import com.github.angads25.filepicker.controller.DialogSelectionListener;

public class UpdateActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	private FirebaseStorage _firebase_storage = FirebaseStorage.getInstance();
	
	private String fontName = "";
	private String typeace = "";
	private String filePath = "";
	private String fileName = "";
	private HashMap<String, Object> map = new HashMap<>();
	private String Selected_Version = "";
	private String accessToken = "";
	private String accessTokenError = "";
	private String ProjectID = "";
	private String onSuccess = "";
	private String onError = "";
	private HashMap<String, Object> notification_Map = new HashMap<>();
	
	private ArrayList<String> versions_list = new ArrayList<>();
	
	private LinearLayout linear_background;
	private LinearLayout linear_logobar;
	private LinearLayout linear_new;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private ImageView imageview1;
	private TextView textview_m;
	private TextView textview_o;
	private TextView textview_v;
	private TextView textview_i;
	private TextView textview_e;
	private TextView textview_1;
	private TextView textview_current_version;
	private LinearLayout linear_pickapk;
	private TextView textview_path;
	private TextInputLayout textinputlayout_version;
	private EditText edittext_description;
	private LinearLayout linear_progress;
	private LinearLayout linear_updatebutton;
	private ImageView imageview_pick;
	private Spinner spinner_version;
	private ProgressBar progressbar_Upload;
	private TextView textview_progress;
	private ImageView imageview_update;
	
	private DatabaseReference Update = _firebase.getReference("Update");
	private ChildEventListener _Update_child_listener;
	private Calendar Cal = Calendar.getInstance();
	private StorageReference Updates = _firebase_storage.getReference("Updates");
	private OnCompleteListener<Uri> _Updates_upload_success_listener;
	private OnSuccessListener<FileDownloadTask.TaskSnapshot> _Updates_download_success_listener;
	private OnSuccessListener _Updates_delete_success_listener;
	private OnProgressListener _Updates_upload_progress_listener;
	private OnProgressListener _Updates_download_progress_listener;
	private OnFailureListener _Updates_failure_listener;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.update);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1000);} else {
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
		linear_new = findViewById(R.id.linear_new);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		imageview1 = findViewById(R.id.imageview1);
		textview_m = findViewById(R.id.textview_m);
		textview_o = findViewById(R.id.textview_o);
		textview_v = findViewById(R.id.textview_v);
		textview_i = findViewById(R.id.textview_i);
		textview_e = findViewById(R.id.textview_e);
		textview_1 = findViewById(R.id.textview_1);
		textview_current_version = findViewById(R.id.textview_current_version);
		linear_pickapk = findViewById(R.id.linear_pickapk);
		textview_path = findViewById(R.id.textview_path);
		textinputlayout_version = findViewById(R.id.textinputlayout_version);
		edittext_description = findViewById(R.id.edittext_description);
		linear_progress = findViewById(R.id.linear_progress);
		linear_updatebutton = findViewById(R.id.linear_updatebutton);
		imageview_pick = findViewById(R.id.imageview_pick);
		spinner_version = findViewById(R.id.spinner_version);
		progressbar_Upload = findViewById(R.id.progressbar_Upload);
		textview_progress = findViewById(R.id.textview_progress);
		imageview_update = findViewById(R.id.imageview_update);
		
		imageview_pick.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			imageview_pick.startAnimation(fade_in);
			int files_count = 0;
			
			DialogProperties filePickerProperties = new DialogProperties();
			filePickerProperties.selection_mode = DialogConfigs.SINGLE_MODE;
			filePickerProperties.selection_type = DialogConfigs.FILE_SELECT;
			filePickerProperties.root = new java.io.File(FileUtil.getExternalStorageDir());
			filePickerProperties.error_dir = new java.io.File(FileUtil.getExternalStorageDir());
			filePickerProperties.offset = new java.io.File(FileUtil.getExternalStorageDir());
			filePickerProperties.extensions = new String[] {"apk"};
			
			final FilePickerDialog filePickerDialog = new FilePickerDialog(UpdateActivity.this, filePickerProperties);
			filePickerDialog.setTitle("Select APK File");
			filePickerDialog.setPositiveBtnName("Select");
			filePickerDialog.setNegativeBtnName("Cancel");
			
			filePickerDialog.setDialogSelectionListener(new DialogSelectionListener() {
				@Override
				public void onSelectedFilePaths(String[] selectedFiles) {
					List<String> files = new ArrayList<>(Arrays.asList(selectedFiles));
					String firstFilePath = Arrays.asList(selectedFiles).get(0);
					filePath = firstFilePath;
					textview_path.setText(filePath);
				}
			});
			
			filePickerDialog.show();
		});
		
		spinner_version.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
			@Override
			public void onItemSelected(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				Selected_Version = versions_list.get((int)(_position));
			}
			
			@Override
			public void onNothingSelected(AdapterView<?> _param1) {
				
			}
		});
		
		imageview_update.setOnClickListener(_v -> {
			ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
			fade_in.setDuration(300);
			fade_in.setFillAfter(true);
			imageview_update.startAnimation(fade_in);
			if (filePath.equals("") || edittext_description.getText().toString().equals("")) {
				SketchwareUtil.showMessage(getApplicationContext(), "Please Pick Apk file or update the description!");
			} else {
				Updates.child(new SimpleDateFormat("ddyyhhmmss").format(Cal.getTime())).putFile(Uri.fromFile(new File(filePath))).addOnFailureListener(_Updates_failure_listener).addOnProgressListener(_Updates_upload_progress_listener).continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
					@Override
					public Task<Uri> then(Task<UploadTask.TaskSnapshot> task) throws Exception {
						return Updates.child(new SimpleDateFormat("ddyyhhmmss").format(Cal.getTime())).getDownloadUrl();
					}}).addOnCompleteListener(_Updates_upload_success_listener);
				linear_progress.setVisibility(View.VISIBLE);
				_TransitionManager(linear_new, 300);
			}
		});
		
		_Update_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Version")) textview_current_version.setText(_childValue.get("Version").toString()); else textview_current_version.setText("0.0");
				if (_childValue.containsKey("Description")) edittext_description.setText(_childValue.get("Description").toString()); else edittext_description.setText("");
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (_childValue.containsKey("Version")) textview_current_version.setText(_childValue.get("Version").toString()); else textview_current_version.setText("0.0");
				if (_childValue.containsKey("Description")) edittext_description.setText(_childValue.get("Description").toString()); else edittext_description.setText("");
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
		Update.addChildEventListener(_Update_child_listener);
		
		_Updates_upload_progress_listener = new OnProgressListener<UploadTask.TaskSnapshot>() {
			@Override
			public void onProgress(UploadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				textview_progress.setText(String.valueOf((long)(_progressValue)).concat("%"));
			}
		};
		
		_Updates_download_progress_listener = new OnProgressListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onProgress(FileDownloadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Updates_upload_success_listener = new OnCompleteListener<Uri>() {
			@Override
			public void onComplete(Task<Uri> _param1) {
				final String _downloadUrl = _param1.getResult().toString();
				try {
					Cal = Calendar.getInstance();
					map = new HashMap<>();
					map.put("Version", Selected_Version);
					map.put("Description", edittext_description.getText().toString());
					map.put("Date", new SimpleDateFormat("dd/MM/yyyy").format(Cal.getTime()));
					map.put("Url", _downloadUrl);
					Update.child("Update").updateChildren(map);
					textview_progress.setText("0%");
					linear_progress.setVisibility(View.GONE);
					_TransitionManager(linear_new, 300);
					notification_Map = new HashMap<>();
					notification_Map.put("title", "App Update");
					notification_Map.put("body", "🎉 Update Alert: New Version of Movies+ is Here!");
					FCMNotificationSender.sendNotification( notification_Map, "all", "", ProjectID, accessToken, new FCMNotificationSender.onResponse() {
						@Override
						public void onSuccess(String response) {
							// Handle success
							onSuccess = response;
							SketchwareUtil.showMessage(getApplicationContext(), "Update Sent");
						}
						
						@Override
						public void onError(String error) {
							// Handle error
							onError = error;
							SketchwareUtil.showMessage(getApplicationContext(), onError);
						}
					});
					
				} catch (Exception e) {
					linear_progress.setVisibility(View.GONE);
					_TransitionManager(linear_new, 300);
					SketchwareUtil.showMessage(getApplicationContext(), e.getMessage());
				}
			}
		};
		
		_Updates_download_success_listener = new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onSuccess(FileDownloadTask.TaskSnapshot _param1) {
				final long _totalByteCount = _param1.getTotalByteCount();
				
			}
		};
		
		_Updates_delete_success_listener = new OnSuccessListener() {
			@Override
			public void onSuccess(Object _param1) {
				
			}
		};
		
		_Updates_failure_listener = new OnFailureListener() {
			@Override
			public void onFailure(Exception _param1) {
				final String _message = _param1.getMessage();
				
			}
		};
	}
	
	private void initializeLogic() {
		_UI();
		versions_list.add("1.0");
		versions_list.add("1.1");
		versions_list.add("1.2");
		versions_list.add("1.3");
		versions_list.add("1.4");
		versions_list.add("1.5");
		versions_list.add("1.6");
		versions_list.add("1.7");
		versions_list.add("1.8");
		versions_list.add("1.9");
		versions_list.add("2.0");
		versions_list.add("2.1");
		versions_list.add("2.2");
		versions_list.add("2.3");
		versions_list.add("2.5");
		versions_list.add("2.6");
		versions_list.add("2.7");
		versions_list.add("2.8");
		versions_list.add("2.9");
		versions_list.add("3.0");
		spinner_version.setAdapter(new ArrayAdapter<String>(getBaseContext(), android.R.layout.simple_spinner_dropdown_item, versions_list));
		((ArrayAdapter)spinner_version.getAdapter()).notifyDataSetChanged();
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
		linear_new.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		edittext_description.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF111111));
		linear_progress.setVisibility(View.GONE);
		Selected_Version = "1.0";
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