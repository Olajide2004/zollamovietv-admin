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
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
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
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.regex.*;
import org.json.*;

public class BugActivity extends AppCompatActivity {
	
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	
	private String fontName = "";
	private String typeace = "";
	
	private ArrayList<HashMap<String, Object>> debug_Listmap = new ArrayList<>();
	
	private LinearLayout linear_background;
	private LinearLayout linear_logobar;
	private ListView listview_debug;
	private LinearLayout linear2;
	private LinearLayout linear3;
	private ImageView imageview1;
	private TextView textview_m;
	private TextView textview_o;
	private TextView textview_v;
	private TextView textview_i;
	private TextView textview_e;
	private TextView textview_1;
	
	private DatabaseReference Debug = _firebase.getReference("Debug");
	private ChildEventListener _Debug_child_listener;
	private Calendar cal = Calendar.getInstance();
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.bug);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		initializeLogic();
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear_background = findViewById(R.id.linear_background);
		linear_logobar = findViewById(R.id.linear_logobar);
		listview_debug = findViewById(R.id.listview_debug);
		linear2 = findViewById(R.id.linear2);
		linear3 = findViewById(R.id.linear3);
		imageview1 = findViewById(R.id.imageview1);
		textview_m = findViewById(R.id.textview_m);
		textview_o = findViewById(R.id.textview_o);
		textview_v = findViewById(R.id.textview_v);
		textview_i = findViewById(R.id.textview_i);
		textview_e = findViewById(R.id.textview_e);
		textview_1 = findViewById(R.id.textview_1);
		
		_Debug_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				Debug.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						debug_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								debug_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						listview_debug.setAdapter(new Listview_debugAdapter(debug_Listmap));
						((BaseAdapter)listview_debug.getAdapter()).notifyDataSetChanged();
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
				Debug.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						debug_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								debug_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						listview_debug.setAdapter(new Listview_debugAdapter(debug_Listmap));
						((BaseAdapter)listview_debug.getAdapter()).notifyDataSetChanged();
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
				Debug.addListenerForSingleValueEvent(new ValueEventListener() {
					@Override
					public void onDataChange(DataSnapshot _dataSnapshot) {
						debug_Listmap = new ArrayList<>();
						try {
							GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
							for (DataSnapshot _data : _dataSnapshot.getChildren()) {
								HashMap<String, Object> _map = _data.getValue(_ind);
								debug_Listmap.add(_map);
							}
						} catch (Exception _e) {
							_e.printStackTrace();
						}
						listview_debug.setAdapter(new Listview_debugAdapter(debug_Listmap));
						((BaseAdapter)listview_debug.getAdapter()).notifyDataSetChanged();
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
		Debug.addChildEventListener(_Debug_child_listener);
	}
	
	private void initializeLogic() {
		_UI();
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
		listview_debug.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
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
	
	public class Listview_debugAdapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview_debugAdapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.bugs, null);
			}
			
			final LinearLayout LinearLayout_base = _view.findViewById(R.id.LinearLayout_base);
			final LinearLayout LinearLayout_user_time = _view.findViewById(R.id.LinearLayout_user_time);
			final LinearLayout linear_Buttons = _view.findViewById(R.id.linear_Buttons);
			final LinearLayout LinearLayout_bug = _view.findViewById(R.id.LinearLayout_bug);
			final TextView TextView_username = _view.findViewById(R.id.TextView_username);
			final TextView TextView_time = _view.findViewById(R.id.TextView_time);
			final ImageView imageview_Delete = _view.findViewById(R.id.imageview_Delete);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final ImageView imageview_Showmore = _view.findViewById(R.id.imageview_Showmore);
			final TextView TextView_bug = _view.findViewById(R.id.TextView_bug);
			
			LinearLayout_bug.setVisibility(View.GONE);
			LinearLayout_base.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF111111));
			LinearLayout_user_time.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
			LinearLayout_bug.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)10, 0xFF292929));
			if (_data.get((int)_position).containsKey("Username")) {
				if (_data.get((int) _position).get("Username").toString().equals("")) TextView_username.setText("n/a"); else TextView_username.setText(_data.get((int) _position).get("Username").toString());
			} else {
				TextView_username.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("Date")) {
				if (_data.get((int) _position).get("Date").toString().equals("")) {
					TextView_time.setText("n/a");
				} else {
					cal.setTimeInMillis((long)(Double.parseDouble(_data.get((int) _position).get("Date").toString())));
					TextView_time.setText(new SimpleDateFormat("dd-MM-yyyy HH:mm").format(cal.getTime()));
				}
			} else {
				TextView_time.setText("n/a");
			}
			if (_data.get((int)_position).containsKey("Bug")) {
				if (_data.get((int) _position).get("Bug").toString().equals("")) TextView_bug.setText("n/a"); else TextView_bug.setText(_data.get((int) _position).get("Bug").toString());
			} else {
				TextView_bug.setText("n/a");
			}
			imageview_Showmore.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					imageview_Showmore.startAnimation(fade_in);
					if (LinearLayout_bug.getVisibility() == View.VISIBLE) {
						LinearLayout_bug.setVisibility(View.GONE);
						imageview_Showmore.setImageResource(R.drawable.ic_expand_more_white);
						_TransitionManager(LinearLayout_base, 300);
					} else {
						LinearLayout_bug.setVisibility(View.VISIBLE);
						imageview_Showmore.setImageResource(R.drawable.ic_expand_less_white);
						_TransitionManager(LinearLayout_base, 300);
					}
				}
			});
			imageview_Delete.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View _view) {
					ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
					fade_in.setDuration(300);
					fade_in.setFillAfter(true);
					imageview_Delete.startAnimation(fade_in);
					Debug.child(_data.get((int) _position).get("Pushkey").toString()).removeValue();
				}
			});
			
			return _view;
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