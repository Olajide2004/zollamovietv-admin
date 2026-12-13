package com.ratul.admin;

import android.animation.*;
import android.app.*;
import android.content.*;
import android.content.DialogInterface;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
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
import java.util.*;
import java.util.ArrayList;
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

public class UsersActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String fontName = "";
	private String typeace = "";
	private double total_length = 0;
	private double length_1minus = 0;
	private HashMap<String, Object> map = new HashMap<>();
	private String dialog_Status = "";
	private String accessToken = "";
	private String accessTokenError = "";
	private String ProjectID = "";
	private HashMap<String, Object> notification_Map = new HashMap<>();
	private String onSuccess = "";
	private String onError = "";
	
	private ArrayList<HashMap<String, Object>> users_Listmap = new ArrayList<>();
	
	private LinearLayout linear_background;
	private LinearLayout linear_logobar;
	private ProgressBar progressbar_loading;
	private RecyclerView recyclerview_users;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private ImageView imageview1;
	private TextView textview_m;
	private TextView textview_o;
	private TextView textview_v;
	private TextView textview_i;
	private TextView textview_e;
	private TextView textview_1;
	
	private DatabaseReference Users = _firebase.getReference("Users");
	private ChildEventListener _Users_child_listener;
	private AlertDialog.Builder dialog;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.users);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_background = findViewById(R.id.linear_background);
		linear_logobar = findViewById(R.id.linear_logobar);
		progressbar_loading = findViewById(R.id.progressbar_loading);
		recyclerview_users = findViewById(R.id.recyclerview_users);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		imageview1 = findViewById(R.id.imageview1);
		textview_m = findViewById(R.id.textview_m);
		textview_o = findViewById(R.id.textview_o);
		textview_v = findViewById(R.id.textview_v);
		textview_i = findViewById(R.id.textview_i);
		textview_e = findViewById(R.id.textview_e);
		textview_1 = findViewById(R.id.textview_1);
		dialog = new AlertDialog.Builder(this);
		
		_Users_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				Users.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						users_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								users_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						recyclerview_users.setAdapter(new Recyclerview_usersAdapter(users_Listmap));
						progressbar_loading.setVisibility(View.GONE);
						_TransitionManager(linear_background, 300);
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
				Users.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						users_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								users_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						recyclerview_users.setAdapter(new Recyclerview_usersAdapter(users_Listmap));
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
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Users.addChildEventListener(_Users_child_listener);
	}
	
	private void initializeLogic() {
		_UI();
		recyclerview_users.setLayoutManager(new LinearLayoutManager(this));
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
		linear_background.setBackgroundColor(0xFF111111);
		linear_logobar.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
		textview_m.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_o.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_v.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_i.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_e.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
		textview_1.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/good_font.ttf"), 1);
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
	
	public class Recyclerview_usersAdapter extends RecyclerView.Adapter<Recyclerview_usersAdapter.ViewHolder> {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Recyclerview_usersAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
			LayoutInflater _inflater = getLayoutInflater();
			View _v = _inflater.inflate(R.layout.users_cus, null);
			RecyclerView.LayoutParams _lp = new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			_v.setLayoutParams(_lp);
			return new ViewHolder(_v);
		}
		
		@Override
		public void onBindViewHolder(ViewHolder _holder, final int _position) {
			View _view = _holder.itemView;
			
			final LinearLayout linear_base = _view.findViewById(R.id.linear_base);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final LinearLayout linear_texts = _view.findViewById(R.id.linear_texts);
			final ImageView imageview_logo = _view.findViewById(R.id.imageview_logo);
			final LinearLayout linear_profileimage = _view.findViewById(R.id.linear_profileimage);
			final de.hdodenhof.circleimageview.CircleImageView circleimageview_profile = _view.findViewById(R.id.circleimageview_profile);
			final LinearLayout linear_top = _view.findViewById(R.id.linear_top);
			final LinearLayout linear_text = _view.findViewById(R.id.linear_text);
			final TextView textview_username = _view.findViewById(R.id.textview_username);
			final LinearLayout linear_spacer = _view.findViewById(R.id.linear_spacer);
			final TextView textview_status = _view.findViewById(R.id.textview_status);
			final TextView textview_mail = _view.findViewById(R.id.textview_mail);
			final TextView textview_token = _view.findViewById(R.id.textview_token);
			final TextView textview_uid = _view.findViewById(R.id.textview_uid);
			
			linear_base.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)15, 0xFF292929));
			linear_texts.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)15, 0xFF888888));
			textview_username.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview_mail.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 1);
			textview_token.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 0);
			textview_uid.setTypeface(Typeface.createFromAsset(getAssets(),"fonts/appfont.ttf"), 0);
			if (_data.get((int)_position).containsKey("Username")) textview_username.setText(_data.get((int) _position).get("Username").toString()); else textview_username.setText("n/a");
			if (_data.get((int)_position).containsKey("Email")) textview_mail.setText(_data.get((int) _position).get("Email").toString()); else textview_mail.setText("n/a");
			if (_data.get((int)_position).containsKey("Token")) textview_token.setText("Token : ".concat(_data.get((int) _position).get("Token").toString())); else textview_token.setText("n/a");
			if (_data.get((int)_position).containsKey("UID")) textview_uid.setText("UID : ".concat(_data.get((int) _position).get("UID").toString())); else textview_uid.setText("n/a");
			if (_data.get((int)_position).containsKey("Status")) {
				if (_data.get((int) _position).get("Status").toString().equals("Active")) textview_status.setText("🟢"); else textview_status.setText("🔴");
			} else {
				textview_status.setText("🔴");
			}
			if (_data.get((int)_position).containsKey("Profile")) {
				if (_data.get((int) _position).get("Profile").toString().equals("Profile_1")) {
					circleimageview_profile.setImageResource(R.drawable.sample_user);
				} else {
					if (_data.get((int)_position).containsKey("Profile")) {
						if (_data.get((int) _position).get("Profile").toString().equals("Profile_2")) {
							circleimageview_profile.setImageResource(R.drawable.profile_1_);
						} else {
							if (_data.get((int)_position).containsKey("Profile")) {
								if (_data.get((int) _position).get("Profile").toString().equals("Profile_3")) {
									circleimageview_profile.setImageResource(R.drawable.profile_2_);
								} else {
									if (_data.get((int)_position).containsKey("Profile")) {
										if (_data.get((int) _position).get("Profile").toString().equals("Profile_4")) {
											circleimageview_profile.setImageResource(R.drawable.profile_3_);
										} else {
											if (_data.get((int)_position).containsKey("Profile")) {
												if (_data.get((int) _position).get("Profile").toString().equals("Profile_5")) {
													circleimageview_profile.setImageResource(R.drawable.profile_4_);
												} else {
													if (_data.get((int)_position).containsKey("Profile")) {
														if (_data.get((int) _position).get("Profile").toString().equals("Profile_6")) {
															circleimageview_profile.setImageResource(R.drawable.profile_5_);
														} else {
															if (_data.get((int)_position).containsKey("Profile")) {
																if (_data.get((int) _position).get("Profile").toString().equals("Profile_7")) {
																	circleimageview_profile.setImageResource(R.drawable.profile_6_);
																} else {
																	if (_data.get((int)_position).containsKey("Profile")) {
																		if (_data.get((int) _position).get("Profile").toString().equals("Profile_8")) {
																			circleimageview_profile.setImageResource(R.drawable.profile_7_);
																		} else {
																			if (_data.get((int)_position).containsKey("Profile")) {
																				if (_data.get((int)_position).containsKey("Profile")) _ImageView_Loading(circleimageview_profile, 15, 80, _data.get((int) _position).get("Profile").toString());
																			} else {
																				circleimageview_profile.setImageResource(R.drawable.logo);
																			}
																		}
																	} else {
																		circleimageview_profile.setImageResource(R.drawable.logo);
																	}
																}
															} else {
																circleimageview_profile.setImageResource(R.drawable.logo);
															}
														}
													} else {
														circleimageview_profile.setImageResource(R.drawable.logo);
													}
												}
											} else {
												circleimageview_profile.setImageResource(R.drawable.logo);
											}
										}
									} else {
										circleimageview_profile.setImageResource(R.drawable.logo);
									}
								}
							} else {
								circleimageview_profile.setImageResource(R.drawable.logo);
							}
						}
					} else {
						circleimageview_profile.setImageResource(R.drawable.logo);
					}
				}
			} else {
				circleimageview_profile.setImageResource(R.drawable.logo);
			}
			linear_base.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					linear_base.startAnimation(fade_in);
					PopupMenu popup = new PopupMenu(UsersActivity.this, linear_base);
					Menu menu = popup.getMenu();
					if (_data.get((int) _position).get("Status").toString().equals("Active")) menu.add("Ban User?").setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER); else menu.add("Unban User?").setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);
					popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
						public boolean onMenuItemClick(MenuItem item) {
							switch (item.getTitle().toString()) {
								case "Ban User?":
								map = new HashMap<>();
								map.put("Status", "InActive");
								Users.child(_data.get((int) _position).get("UID").toString()).updateChildren(map);
								notification_Map = new HashMap<>();
								notification_Map.put("title", "Account Approval Pending");
								notification_Map.put("body", "Your MoviesPlus account has not been approved yet. Please contact support for further assistance");
								FCMNotificationSender.sendNotification( notification_Map, "", _data.get((int) _position).get("Token").toString(), ProjectID, accessToken, new FCMNotificationSender.onResponse() {
									@Override
									public void onSuccess(String response) {
										// Handle success
										onSuccess = response;
										SketchwareUtil.showMessage(getApplicationContext(), "User Banned!");
									}
									
									@Override
									public void onError(String error) {
										// Handle error
										onError = error;
										SketchwareUtil.showMessage(getApplicationContext(), onError);
									}
								});
								
								return true;		
								case "Unban User?":
								map = new HashMap<>();
								map.put("Status", "Active");
								Users.child(_data.get((int) _position).get("UID").toString()).updateChildren(map);
								notification_Map = new HashMap<>();
								notification_Map.put("title", "Account Approval Pending");
								notification_Map.put("body", "Your MoviesPlus account has not been approved yet. Please contact support for further assistance");
								FCMNotificationSender.sendNotification( notification_Map, "", _data.get((int) _position).get("Token").toString(), ProjectID, accessToken, new FCMNotificationSender.onResponse() {
									@Override
									public void onSuccess(String response) {
										// Handle success
										onSuccess = response;
										SketchwareUtil.showMessage(getApplicationContext(), "User UnBanned!");
									}
									
									@Override
									public void onError(String error) {
										// Handle error
										onError = error;
										SketchwareUtil.showMessage(getApplicationContext(), onError);
									}
								});
								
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