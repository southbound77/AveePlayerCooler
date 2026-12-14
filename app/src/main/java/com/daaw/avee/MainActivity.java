package com.daaw.avee;

import android.animation.ValueAnimator;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.preference.PreferenceManager;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.ui.platform.ComposeView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import com.daaw.AbstractC0405Bb1;
import com.daaw.AbstractC0441Bk1;
import com.daaw.StatusBarUtils;
import com.daaw.AbstractC1815Oo;
import com.daaw.AbstractC2884Yp0;
import com.daaw.AbstractC2911Yw;
import com.daaw.LazyKt;
import com.daaw.RDrawable;
import com.daaw.FragmentPagerAdapter;
import com.daaw.Lambda;
import com.daaw.AbstractC4507fI;
import com.daaw.DonationDialogKt;
import com.daaw.RId2;
import com.daaw.AbstractC5075hI;
import com.daaw.AbstractC5339iE0;
import com.daaw.AbstractC5624jG0;
import com.daaw.AbstractC6348lp;
import com.daaw.MoreTemplatesDialogKt;
import com.daaw.ActionBarCompat;
import com.daaw.AbstractC7329pL;
import com.daaw.AbstractC9046vU0;
import com.daaw.ActivityCompat;
import com.daaw.ContextCompat;
import com.daaw.RInteger;
import com.daaw.RLayout;
import com.daaw.ObjectPair;
import com.daaw.EventAction2;
import com.daaw.EventAction4;
import com.daaw.EventFunc0;
import com.daaw.EventFunc1;
import com.daaw.EventAction1;
import com.daaw.EventFunc3;
import com.daaw.TrackCollection;
import com.daaw.C2359To;
import com.daaw.C3083aA0;
import com.daaw.LaunchIntentHandler;
import com.daaw.Boast;
import com.daaw.FirebaseApp;
import com.daaw.AppThemeManager;
import com.daaw.BitmapRef;
import com.daaw.C9453wv0;
import com.daaw.EventAction0;
import com.daaw.RMenu;
import com.daaw.LazyThreadSafetyMode;
import com.daaw.LibraryFragment;
import com.daaw.KotlinIntrinsics;
import com.daaw.G3;
import com.daaw.Unit;
import com.daaw.PlaylistFragment;
import com.daaw.PlayerFragment;
import com.daaw.RAttr2;
import com.daaw.IL;
import com.daaw.IT0;
import com.daaw.KFunction2;
import com.daaw.InterfaceC4484fC0;
import com.daaw.Action1;
import com.daaw.InterfaceC5781jp;
import com.daaw.InterfaceC6408m2;
import com.daaw.InterfaceC7381pY;
import com.daaw.InterfaceC8007rm0;
import com.daaw.InterfaceC9894yX;
import com.daaw.RString2;
import com.daaw.L01;
import com.daaw.KFunction0;
import com.daaw.M01;
import com.daaw.AppPreferences;
import com.daaw.KLazy;
import com.daaw.SubDialogsKt;
import com.daaw.AppCompatActivity;
import com.daaw.RColor;
import com.daaw.Q01;
import com.daaw.TlsSocketFactory;
import com.daaw.AppSettings;
import com.daaw.T5;
import com.daaw.PremiumManager;
import com.daaw.NavigationDrawerController;
import com.daaw.avee.Common.ListPreferenceLanguage;
import com.daaw.avee.CustomViewPager;
import com.daaw.avee.MainActivity;
import com.daaw.avee.composables.ComposableActivity;
import com.google.android.material.navigation.NavigationView;
import com.revenuecat.purchases.common.Constants;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import java.lang.ref.WeakReference;
import java.security.Security;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 Þ\u00012\u00020\u00012\u00020\u0002:\u0003ß\u0001HB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0014¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0014¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0014¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0014¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u001f\u0010.\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u001f\u00101\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b1\u0010/J\u0017\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0005¢\u0006\u0004\b6\u0010\u0004J\u0017\u00109\u001a\u00020\u000b2\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0005¢\u0006\u0004\b;\u0010\u0004J\r\u0010<\u001a\u00020\u0005¢\u0006\u0004\b<\u0010\u0004J\u0017\u0010=\u001a\u00020\u000b2\u0006\u00108\u001a\u000207H\u0017¢\u0006\u0004\b=\u0010:J\u000f\u0010>\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u0010\u0004J\r\u0010?\u001a\u00020\u0005¢\u0006\u0004\b?\u0010\u0004J\u0017\u0010B\u001a\u00020\u00052\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0005¢\u0006\u0004\bF\u0010\u0004J\r\u0010G\u001a\u00020\u0005¢\u0006\u0004\bG\u0010\u0004J\u001d\u0010J\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u000b¢\u0006\u0004\bJ\u0010KJ\u0015\u0010L\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\bL\u0010EJ\u001d\u0010M\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\bM\u0010NJ\u0015\u0010Q\u001a\u00020\u00052\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ\u001d\u0010U\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000b¢\u0006\u0004\bU\u0010KJ\u001d\u0010V\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000b¢\u0006\u0004\bV\u0010KJ\u001d\u0010W\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u000b¢\u0006\u0004\bW\u0010KJ\u0015\u0010Y\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u000b¢\u0006\u0004\bY\u0010\u0015J-\u0010`\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u000e2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[2\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b`\u0010aJ)\u0010d\u001a\u00020\u00052\u0006\u0010Z\u001a\u00020\u000e2\u0006\u0010b\u001a\u00020\u000e2\b\u0010c\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bd\u0010eR\u001b\u0010k\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001b\u0010p\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010h\u001a\u0004\bn\u0010oR$\u0010x\u001a\u0004\u0018\u00010q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR+\u0010~\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010\r\"\u0004\b}\u0010\u0015R.\u0010\u0082\u0001\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0014\n\u0004\b\u007f\u0010{\u001a\u0005\b\u0080\u0001\u0010\r\"\u0005\b\u0081\u0001\u0010\u0015R/\u0010\u0086\u0001\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010{\u001a\u0005\b\u0084\u0001\u0010\r\"\u0005\b\u0085\u0001\u0010\u0015R/\u0010\u008a\u0001\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010{\u001a\u0005\b\u0088\u0001\u0010\r\"\u0005\b\u0089\u0001\u0010\u0015R\u0019\u0010\u008d\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001e\u0010\u0091\u0001\u001a\u00070\u008e\u0001R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R2\u0010\u009d\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001070\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0019\u0010 \u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010¤\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u001c\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R+\u0010¶\u0001\u001a\u00030±\u00012\u0007\u0010y\u001a\u00030±\u00018\u0006@BX\u0086.¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R\u001c\u0010º\u0001\u001a\u0005\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u001c\u0010¼\u0001\u001a\u0005\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¹\u0001R\u0019\u0010¾\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010\u009f\u0001R\u0019\u0010À\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010\u009f\u0001R\u001b\u0010Ã\u0001\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001b\u0010Å\u0001\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Â\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Â\u0001R\u001b\u0010É\u0001\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010Â\u0001R\u001a\u0010Í\u0001\u001a\u00030Ê\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001f\u0010Ò\u0001\u001a\n\u0012\u0005\u0012\u00030Ï\u00010Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001b\u0010Õ\u0001\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R,\u0010Ý\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b×\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001¨\u0006à\u0001"}, d2 = {"Lcom/daaw/avee/MainActivity;", "Lcom/daaw/P8;", "Lcom/daaw/w2$c;", "<init>", "()V", "Lcom/daaw/G91;", "E1", "Landroid/widget/SearchView;", "searchView", "x1", "(Landroid/widget/SearchView;)V", "", "X0", "()Z", "", "position", "Landroid/app/Fragment;", "a1", "(I)Landroid/app/Fragment;", "show", "P1", "(Z)V", "pagePosition", "eventFromSystemUiHider", "D1", "(ZIZ)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onPause", "onResume", "onDestroy", "keyCode", "Landroid/view/KeyEvent;", "event", "onKeyLongPress", "(ILandroid/view/KeyEvent;)Z", "onKeyUp", "onKeyDown", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "J1", "Landroid/view/MenuItem;", "item", "s1", "(Landroid/view/MenuItem;)Z", "u1", "F1", "onOptionsItemSelected", "onUserInteraction", "K1", "Lcom/daaw/yX;", "currentSearchEntry", "L1", "(Lcom/daaw/yX;)V", "t1", "(I)V", "Y0", "Z0", "b", "dim", "w1", "(ZZ)V", "G1", "C1", "(ZI)V", "Lcom/daaw/Qw0$b;", "songData", "H1", "(Lcom/daaw/Qw0$b;)V", "state", "evenFromOnCreateOptionsMenu", "N1", "M1", "I1", "resetTimer", "v1", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/daaw/MR0;", "e0", "Lcom/daaw/O90;", "g1", "()Lcom/daaw/MR0;", "sharedPrefs", "Lcom/daaw/WB0;", "f0", "f1", "()Lcom/daaw/WB0;", "purchaseService", "Lcom/daaw/avee/a;", "g0", "Lcom/daaw/avee/a;", "getPlayerCore", "()Lcom/daaw/avee/a;", "setPlayerCore", "(Lcom/daaw/avee/a;)V", "playerCore", "<set-?>", "h0", "Lcom/daaw/rm0;", "h1", "y1", "show30DiscountDialog", "i0", "i1", "z1", "show70DiscountDialog", "j0", "j1", "A1", "showDonationDialog", "k0", "k1", "B1", "showMoreTemplatesDialog", "l0", "I", "currentFragmentPage", "Lcom/daaw/avee/MainActivity$b;", "m0", "Lcom/daaw/avee/MainActivity$b;", "sectionsPagerAdapter", "Lcom/daaw/avee/CustomViewPager;", "n0", "Lcom/daaw/avee/CustomViewPager;", "viewPager", "Ljava/lang/ref/WeakReference;", "o0", "Ljava/lang/ref/WeakReference;", "getPremiumMenuWeak", "()Ljava/lang/ref/WeakReference;", "setPremiumMenuWeak", "(Ljava/lang/ref/WeakReference;)V", "premiumMenuWeak", "p0", "Z", "slowClosingInProgress", "Landroid/widget/Toast;", "q0", "Landroid/widget/Toast;", "slowClosingToast", "Ljava/util/Timer;", "r0", "Ljava/util/Timer;", "slowClosingTimer", "Lcom/daaw/L01;", "s0", "Lcom/daaw/L01;", "systemUiHider", "Landroidx/drawerlayout/widget/DrawerLayout;", "t0", "Landroidx/drawerlayout/widget/DrawerLayout;", "drawerLayout", "Landroidx/appcompat/widget/Toolbar;", "u0", "Landroidx/appcompat/widget/Toolbar;", "l1", "()Landroidx/appcompat/widget/Toolbar;", "toolBar", "Landroidx/appcompat/widget/SwitchCompat;", "v0", "Landroidx/appcompat/widget/SwitchCompat;", "switchSleepTimer", "w0", "switchLockOrient", "x0", "updatingSleepTimerSwitch", "y0", "updatingLockOrientSwitch", "z0", "Landroid/view/MenuItem;", "searchMenuItem", "A0", "vizBtn0MenuItem", "B0", "vizBtn1MenuItem", "C0", "vizBtn2MenuItem", "Landroid/os/Handler;", "D0", "Landroid/os/Handler;", "handler", "", "", "E0", "Ljava/util/List;", "listenerReferenceHolder", "F0", "Lcom/daaw/Qw0$b;", "assignedSongData", "Landroid/animation/ValueAnimator;", "G0", "Landroid/animation/ValueAnimator;", "getVizMenuButtonAnimator", "()Landroid/animation/ValueAnimator;", "setVizMenuButtonAnimator", "(Landroid/animation/ValueAnimator;)V", "vizMenuButtonAnimator", "H0", "a", "app_standardRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MainActivity extends AppCompatActivity implements ActivityCompat.c {

    /* JADX INFO: renamed from: H0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int I0 = 8;
    public static EventAction1 J0 = new EventAction1();
    public static EventAction1 K0 = new EventAction1();
    public static EventAction1 L0 = new EventAction1();
    public static EventAction1 M0 = new EventAction1();
    public static EventAction1 N0 = new EventAction1();
    public static EventAction1 O0 = new EventAction1();
    public static EventAction0 P0 = new EventAction0();
    public static EventAction0 Q0 = new EventAction0();
    public static EventAction2 R0 = new EventAction2();
    public static EventAction1 S0 = new EventAction1();
    public static EventAction1 T0 = new EventAction1();
    public static EventAction4 U0 = new EventAction4();
    public static EventFunc0 V0 = new EventFunc0();
    public static EventFunc0 W0 = new EventFunc0();
    public static EventAction2 X0 = new EventAction2();
    public static EventAction1 Y0 = new EventAction1();
    public static EventAction1 Z0 = new EventAction1();
    public static EventFunc0 a1 = new EventFunc0();
    public static EventAction2 b1 = new EventAction2();
    public static EventAction1 c1 = new EventAction1();
    public static EventAction1 d1 = new EventAction1();
    public static EventAction2 e1 = new EventAction2();
    public static EventAction2 f1 = new EventAction2();
    public static EventFunc3 g1 = new EventFunc3();
    public static EventAction2 h1 = new EventAction2();
    public static EventFunc0 i1 = new EventFunc0();
    public static EventFunc0 j1 = new EventFunc0();
    public static EventFunc0 k1 = new EventFunc0();
    public static EventFunc1 l1 = new EventFunc1();
    public static EventFunc1 m1 = new EventFunc1();
    public static EventFunc1 n1 = new EventFunc1();
    public static MainActivity o1;

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    public MenuItem vizBtn0MenuItem;

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
    public MenuItem vizBtn1MenuItem;

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    public MenuItem vizBtn2MenuItem;

    /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
    public Handler handler;

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    public final List listenerReferenceHolder;

    /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
    public TrackCollection.TrackInfo assignedSongData;

    /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
    public ValueAnimator vizMenuButtonAnimator;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public final KLazy sharedPrefs;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public final KLazy purchaseService;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public a playerCore;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    public final InterfaceC8007rm0 show30DiscountDialog;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public final InterfaceC8007rm0 show70DiscountDialog;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public final InterfaceC8007rm0 showDonationDialog;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public final InterfaceC8007rm0 showMoreTemplatesDialog;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public int currentFragmentPage;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    public b sectionsPagerAdapter;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    public CustomViewPager viewPager;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    public WeakReference premiumMenuWeak;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    public boolean slowClosingInProgress;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    public Toast slowClosingToast;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    public Timer slowClosingTimer;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    public L01 systemUiHider;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    public DrawerLayout drawerLayout;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    public Toolbar toolBar;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    public SwitchCompat switchSleepTimer;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    public SwitchCompat switchLockOrient;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    public boolean updatingSleepTimerSwitch;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    public boolean updatingLockOrientSwitch;

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    public MenuItem searchMenuItem;

    /* JADX INFO: renamed from: com.daaw.avee.MainActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2911Yw abstractC2911Yw) {
            this();
        }

        public final LibraryFragment b() {
            MainActivity mainActivityE = e();
            if (mainActivityE == null) {
                return null;
            }
            return (LibraryFragment) mainActivityE.a1(0);
        }

        public final PlaylistFragment c() {
            MainActivity mainActivityE = e();
            if (mainActivityE == null) {
                return null;
            }
            return (PlaylistFragment) mainActivityE.a1(1);
        }

        public final PlayerFragment d() {
            MainActivity mainActivityE = e();
            if (mainActivityE == null) {
                return null;
            }
            return (PlayerFragment) mainActivityE.a1(2);
        }

        public final MainActivity e() {
            return MainActivity.o1;
        }

        public final EventFunc1 f() {
            return MainActivity.l1;
        }

        public final void g(MenuItem menuItem, Integer num) {
            Drawable icon;
            if (num == null || menuItem == null || (icon = menuItem.getIcon()) == null) {
                return;
            }
            icon.setAlpha(num.intValue());
        }

        public Companion() {
        }
    }

    public final class b extends FragmentPagerAdapter {
        public b(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // com.daaw.AbstractC7480ps0
        public int c() {
            return 3;
        }

        @Override // com.daaw.AbstractC7480ps0
        public CharSequence e(int i) {
            Drawable drawableE;
            SpannableStringBuilder spannableStringBuilder;
            if (i == 0) {
                drawableE = ContextCompat.e(MainActivity.this, RDrawable.ic_library_2_s);
                spannableStringBuilder = new SpannableStringBuilder("   ");
            } else if (i == 1) {
                drawableE = ContextCompat.e(MainActivity.this, RDrawable.ic_playlist4);
                spannableStringBuilder = new SpannableStringBuilder("   ");
            } else {
                if (i != 2) {
                    return " ";
                }
                drawableE = ContextCompat.e(MainActivity.this, RDrawable.ic_visual2);
                spannableStringBuilder = new SpannableStringBuilder("   ");
            }
            if (drawableE == null) {
                return "";
            }
            drawableE.setBounds(0, 0, drawableE.getIntrinsicWidth(), drawableE.getIntrinsicHeight());
            spannableStringBuilder.setSpan(new ImageSpan(drawableE, 1), 1, 2, 33);
            return spannableStringBuilder;
        }

        @Override // com.daaw.FragmentPagerAdapter
        public Fragment p(int i) {
            if (i == 0) {
                return LibraryFragment.x();
            }
            if (i == 1) {
                return PlaylistFragment.o();
            }
            if (i != 2) {
                return null;
            }
            return PlayerFragment.i();
        }
    }

    public static final class c implements CustomViewPager.a {
        public c() {
        }

        @Override // com.daaw.avee.CustomViewPager.a
        public void a(float f) {
            MainActivity.e1.invoke(Float.valueOf(f), MainActivity.this.getApplicationContext());
        }

        @Override // com.daaw.avee.CustomViewPager.a
        public void b() {
            MainActivity.d1.invoke(MainActivity.this.getApplicationContext());
        }

        @Override // com.daaw.avee.CustomViewPager.a
        public void c() {
        }
    }

    public static final class d implements ViewPager.i {
        public d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void b(int i) {
            if (i == 1) {
                NavigationDrawerController.h.u(true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void c(int i) {
            MainActivity.this.t1(i);
        }
    }

    public static final class e extends Lambda implements KFunction2 {

        public static final class a extends Lambda implements KFunction0 {
            public final /* synthetic */ MainActivity B;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity) {
                super(0);
                this.B = mainActivity;
            }

            @Override // com.daaw.KFunction0
            public /* bridge */ /* synthetic */ Object invoke() {
                m43invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m43invoke() {
                this.B.y1(false);
            }
        }

        public static final class b extends Lambda implements KFunction0 {
            public final /* synthetic */ MainActivity B;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(MainActivity mainActivity) {
                super(0);
                this.B = mainActivity;
            }

            @Override // com.daaw.KFunction0
            public /* bridge */ /* synthetic */ Object invoke() {
                m44invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m44invoke() {
                this.B.z1(false);
            }
        }

        public static final class c extends Lambda implements KFunction0 {
            public final /* synthetic */ MainActivity B;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(MainActivity mainActivity) {
                super(0);
                this.B = mainActivity;
            }

            @Override // com.daaw.KFunction0
            public /* bridge */ /* synthetic */ Object invoke() {
                m45invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m45invoke() {
                this.B.A1(false);
            }
        }

        public static final class d extends Lambda implements KFunction0 {
            public final /* synthetic */ MainActivity B;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(MainActivity mainActivity) {
                super(0);
                this.B = mainActivity;
            }

            @Override // com.daaw.KFunction0
            public /* bridge */ /* synthetic */ Object invoke() {
                m46invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m46invoke() {
                this.B.B1(false);
            }
        }

        public e() {
            super(2);
        }

        public final void a(InterfaceC5781jp interfaceC5781jp, int i) {
            if ((i & 11) == 2 && interfaceC5781jp.t()) {
                interfaceC5781jp.B();
                return;
            }
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Z(535897238, i, -1, "com.daaw.avee.MainActivity.onCreate.<anonymous> (MainActivity.kt:355)");
            }
            interfaceC5781jp.e(1619959800);
            if (MainActivity.this.h1()) {
                SubDialogsKt.a(new a(MainActivity.this), interfaceC5781jp, 0);
            }
            interfaceC5781jp.L();
            interfaceC5781jp.e(1619959926);
            if (MainActivity.this.i1()) {
                SubDialogsKt.d(new b(MainActivity.this), interfaceC5781jp, 0);
            }
            interfaceC5781jp.L();
            interfaceC5781jp.e(1619960056);
            if (MainActivity.this.j1()) {
                DonationDialogKt.a(new c(MainActivity.this), interfaceC5781jp, 0);
            }
            interfaceC5781jp.L();
            if (MainActivity.this.k1()) {
                MoreTemplatesDialogKt.a(new d(MainActivity.this), interfaceC5781jp, 0);
            }
            if (AbstractC6348lp.O()) {
                AbstractC6348lp.Y();
            }
        }

        @Override // com.daaw.KFunction2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((InterfaceC5781jp) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final class f extends AbstractC2884Yp0 {
        public f() {
            super(true);
        }

        @Override // com.daaw.AbstractC2884Yp0
        public void d() {
            Companion companion = MainActivity.INSTANCE;
            EventFunc1 eventFunc1F = companion.f();
            MainActivity mainActivity = MainActivity.this;
            Boolean bool = Boolean.FALSE;
            Object objA = eventFunc1F.invoke(mainActivity, bool);
            KotlinIntrinsics.f(objA, "invoke(...)");
            if (((Boolean) objA).booleanValue()) {
                return;
            }
            Object objA2 = NavigationDrawerController.h.e().invoke(bool);
            KotlinIntrinsics.f(objA2, "invoke(...)");
            if (((Boolean) objA2).booleanValue()) {
                return;
            }
            if (MainActivity.this.drawerLayout != null) {
                DrawerLayout drawerLayout = MainActivity.this.drawerLayout;
                KotlinIntrinsics.d(drawerLayout);
                if (drawerLayout.A(8388611)) {
                    DrawerLayout drawerLayout2 = MainActivity.this.drawerLayout;
                    KotlinIntrinsics.d(drawerLayout2);
                    drawerLayout2.f();
                    return;
                }
            }
            if (MainActivity.this.viewPager != null) {
                CustomViewPager customViewPager = MainActivity.this.viewPager;
                KotlinIntrinsics.d(customViewPager);
                if (customViewPager.getCurrentItem() != 0) {
                    CustomViewPager customViewPager2 = MainActivity.this.viewPager;
                    KotlinIntrinsics.d(customViewPager2);
                    customViewPager2.setCurrentItem(0);
                    return;
                }
            }
            LibraryFragment fpB = companion.b();
            if (fpB == null || !fpB.l()) {
                MainActivity.this.finish();
            } else {
                fpB.r();
            }
        }
    }

    public static final class g implements SearchView.OnQueryTextListener {
        public final /* synthetic */ SearchView a;

        public g(SearchView searchView) {
            this.a = searchView;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            KotlinIntrinsics.g(str, "newText");
            if (this.a.getTag() == null) {
                return true;
            }
            Object tag = this.a.getTag();
            KotlinIntrinsics.e(tag, "null cannot be cast to non-null type kotlin.Int");
            Integer num = (Integer) tag;
            num.intValue();
            MainActivity.X0.invoke(num, str);
            return true;
        }

        @Override // android.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            KotlinIntrinsics.g(str, "query");
            this.a.clearFocus();
            if (this.a.getTag() == null) {
                return true;
            }
            Object tag = this.a.getTag();
            KotlinIntrinsics.e(tag, "null cannot be cast to non-null type kotlin.Int");
            Integer num = (Integer) tag;
            num.intValue();
            MainActivity.X0.invoke(num, str);
            return true;
        }
    }

    public static final class h extends TimerTask {
        public h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MainActivity.this.slowClosingInProgress = false;
            Toast toast = MainActivity.this.slowClosingToast;
            if (toast != null) {
                toast.cancel();
            }
            if (MainActivity.this.slowClosingTimer != null) {
                Timer timer = MainActivity.this.slowClosingTimer;
                KotlinIntrinsics.d(timer);
                timer.cancel();
            }
            MainActivity.this.Y0();
        }
    }

    public static final class i implements KFunction0 {
        public final /* synthetic */ ComponentCallbacks B;
        public final /* synthetic */ InterfaceC4484fC0 C;
        public final /* synthetic */ KFunction0 D;

        public i(ComponentCallbacks componentCallbacks, InterfaceC4484fC0 interfaceC4484fC0, KFunction0 lq) {
            this.B = componentCallbacks;
            this.C = interfaceC4484fC0;
            this.D = lq;
        }

        @Override // com.daaw.KFunction0
        public final Object invoke() {
            ComponentCallbacks componentCallbacks = this.B;
            return T5.a(componentCallbacks).c(AbstractC5624jG0.b(AppPreferences.class), this.C, this.D);
        }
    }

    public static final class j implements KFunction0 {
        public final /* synthetic */ ComponentCallbacks B;
        public final /* synthetic */ InterfaceC4484fC0 C;
        public final /* synthetic */ KFunction0 D;

        public j(ComponentCallbacks componentCallbacks, InterfaceC4484fC0 interfaceC4484fC0, KFunction0 lq) {
            this.B = componentCallbacks;
            this.C = interfaceC4484fC0;
            this.D = lq;
        }

        @Override // com.daaw.KFunction0
        public final Object invoke() {
            ComponentCallbacks componentCallbacks = this.B;
            return T5.a(componentCallbacks).c(AbstractC5624jG0.b(PremiumManager.class), this.C, this.D);
        }
    }

    public static final class k implements InterfaceC7381pY {
        public Object a;

        @Override // com.daaw.InterfaceC7381pY
        public void a(Object obj) {
            this.a = obj;
        }

        @Override // com.daaw.InterfaceC7381pY
        public void b(BitmapRef bitmapRef, String str, String str2) {
            StatusBarUtils.h(BitmapRef.g(bitmapRef));
            BitmapRef.c(bitmapRef);
        }
    }

    public MainActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.B;
        this.sharedPrefs = LazyKt.b(lazyThreadSafetyMode, new i(this, null, null));
        this.purchaseService = LazyKt.b(lazyThreadSafetyMode, new j(this, null, null));
        Boolean bool = Boolean.FALSE;
        this.show30DiscountDialog = AbstractC9046vU0.d(bool, null, 2, null);
        this.show70DiscountDialog = AbstractC9046vU0.d(bool, null, 2, null);
        this.showDonationDialog = AbstractC9046vU0.d(bool, null, 2, null);
        this.showMoreTemplatesDialog = AbstractC9046vU0.d(bool, null, 2, null);
        this.currentFragmentPage = -1;
        this.premiumMenuWeak = new WeakReference(null);
        LinkedList linkedList = new LinkedList();
        this.listenerReferenceHolder = linkedList;
        this.assignedSongData = TrackCollection.h;
        AbstractC5075hI.a.subscribe(new EventAction1.Listener() { // from class: com.daaw.Sf0
            @Override // com.daaw.C10217zg1.a
            public final void invoke(Object obj) {
                MainActivity.N0(this.a, (String) obj);
            }
        }, linkedList);
        this.handler = new Handler(new Handler.Callback() { // from class: com.daaw.Tf0
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return MainActivity.O0(this.B, message);
            }
        });
    }

    public static void H0(MainActivity mainActivity, String str) {
        KotlinIntrinsics.g(mainActivity, "this$0");
        if (mainActivity.isFinishing()) {
            return;
        }
        Boast.d(mainActivity, str, 1).e();
    }

    public static final void N0(final MainActivity mainActivity, final String str) {
        KotlinIntrinsics.g(mainActivity, "this$0");
        if (!StatusBarUtils.d()) {
            mainActivity.runOnUiThread(new Runnable() { // from class: com.daaw.Of0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.H0(this.B, str);
                }
            });
        } else {
            if (mainActivity.isFinishing()) {
                return;
            }
            Boast.d(mainActivity, str, 1).e();
        }
    }

    public static final boolean O0(MainActivity mainActivity, Message message) {
        KotlinIntrinsics.g(mainActivity, "this$0");
        KotlinIntrinsics.g(message, "msg");
        int i2 = message.what;
        if (i2 != 2) {
            Handler handler = null;
            if (i2 == 3) {
                AbstractC4507fI.b.invoke();
                Handler handler2 = mainActivity.handler;
                if (handler2 == null) {
                    KotlinIntrinsics.u("handler");
                    handler2 = null;
                }
                handler2.removeMessages(3);
                Handler handler3 = mainActivity.handler;
                if (handler3 == null) {
                    KotlinIntrinsics.u("handler");
                    handler3 = null;
                }
                Message messageObtainMessage = handler3.obtainMessage(3);
                KotlinIntrinsics.f(messageObtainMessage, "obtainMessage(...)");
                Handler handler4 = mainActivity.handler;
                if (handler4 == null) {
                    KotlinIntrinsics.u("handler");
                } else {
                    handler = handler4;
                }
                handler.sendMessageDelayed(messageObtainMessage, 10000L);
            } else if (i2 == 4) {
                AbstractC4507fI.a.invoke();
                Handler handler5 = mainActivity.handler;
                if (handler5 == null) {
                    KotlinIntrinsics.u("handler");
                    handler5 = null;
                }
                handler5.removeMessages(4);
                Handler handler6 = mainActivity.handler;
                if (handler6 == null) {
                    KotlinIntrinsics.u("handler");
                    handler6 = null;
                }
                Message messageObtainMessage2 = handler6.obtainMessage(4);
                KotlinIntrinsics.f(messageObtainMessage2, "obtainMessage(...)");
                Handler handler7 = mainActivity.handler;
                if (handler7 == null) {
                    KotlinIntrinsics.u("handler");
                } else {
                    handler = handler7;
                }
                handler.sendMessageDelayed(messageObtainMessage2, 1000L);
            }
        } else if (mainActivity.currentFragmentPage == 2 && AppSettings.e().h(AppSettings.n)) {
            mainActivity.C1(false, mainActivity.currentFragmentPage);
        }
        return false;
    }

    public static final void O1(MainActivity mainActivity, boolean z, boolean z2) {
        KotlinIntrinsics.g(mainActivity, "this$0");
        mainActivity.M1(z, z2);
    }

    public static final void Q1(MainActivity mainActivity, Integer num) {
        KotlinIntrinsics.g(mainActivity, "this$0");
        Companion companion = INSTANCE;
        companion.g(mainActivity.vizBtn0MenuItem, num);
        companion.g(mainActivity.vizBtn1MenuItem, num);
        companion.g(mainActivity.vizBtn2MenuItem, num);
    }

    public static final void R1(MainActivity mainActivity, Integer num) {
        KotlinIntrinsics.g(mainActivity, "this$0");
        Companion companion = INSTANCE;
        companion.g(mainActivity.vizBtn0MenuItem, num);
        companion.g(mainActivity.vizBtn1MenuItem, num);
        companion.g(mainActivity.vizBtn2MenuItem, num);
    }

    public static final void S1(MainActivity mainActivity) {
        KotlinIntrinsics.g(mainActivity, "this$0");
        MenuItem menuItem = mainActivity.vizBtn0MenuItem;
        if (menuItem != null) {
            KotlinIntrinsics.d(menuItem);
            menuItem.setVisible(false);
        }
        MenuItem menuItem2 = mainActivity.vizBtn1MenuItem;
        if (menuItem2 != null) {
            KotlinIntrinsics.d(menuItem2);
            menuItem2.setVisible(false);
        }
        MenuItem menuItem3 = mainActivity.vizBtn2MenuItem;
        if (menuItem3 != null) {
            KotlinIntrinsics.d(menuItem3);
            menuItem3.setVisible(false);
        }
    }

    public static final LibraryFragment b1() {
        return INSTANCE.b();
    }

    public static final PlaylistFragment c1() {
        return INSTANCE.c();
    }

    public static final PlayerFragment d1() {
        return INSTANCE.d();
    }

    public static final MainActivity e1() {
        return INSTANCE.e();
    }

    public static final boolean m1(MainActivity mainActivity, MenuItem menuItem) {
        KotlinIntrinsics.g(mainActivity, "$this_run");
        KotlinIntrinsics.g(menuItem, "menuItem");
        if (!mainActivity.s1(menuItem)) {
            return false;
        }
        DrawerLayout drawerLayout = mainActivity.drawerLayout;
        if (drawerLayout == null) {
            return true;
        }
        drawerLayout.f();
        return true;
    }

    public static final void n1(MainActivity mainActivity, CompoundButton compoundButton, boolean z) {
        KotlinIntrinsics.g(mainActivity, "$this_run");
        if (mainActivity.updatingSleepTimerSwitch) {
            return;
        }
        if (z) {
            T0.invoke(1);
        } else {
            T0.invoke(10);
        }
    }

    public static final void o1(MainActivity mainActivity, CompoundButton compoundButton, boolean z) {
        KotlinIntrinsics.g(mainActivity, "$this_run");
        if (mainActivity.updatingLockOrientSwitch) {
            return;
        }
        T0.invoke(2);
    }

    public static final void p1(MainActivity mainActivity, boolean z) {
        KotlinIntrinsics.g(mainActivity, "this$0");
        if (z) {
            Object objA = k1.invoke(Boolean.TRUE);
            KotlinIntrinsics.f(objA, "invoke(...)");
            mainActivity.D1(((Boolean) objA).booleanValue(), mainActivity.currentFragmentPage, true);
        }
    }

    public static final boolean q1() {
        Y0.invoke(Boolean.FALSE);
        return false;
    }

    public static final void r1(View view, boolean z) {
    }

    public final void A1(boolean z) {
        this.showDonationDialog.setValue(Boolean.valueOf(z));
    }

    public final void B1(boolean z) {
        this.showMoreTemplatesDialog.setValue(Boolean.valueOf(z));
    }

    public final void C1(boolean show, int pagePosition) {
        D1(show, pagePosition, false);
    }

    public final void D1(boolean show, int pagePosition, boolean eventFromSystemUiHider) {
        L01 l01;
        L01 l012;
        v1(show);
        ActionBarCompat actionBarCompatM0 = m0();
        P1(pagePosition == 2);
        if (show) {
            if (actionBarCompatM0 != null) {
                if (pagePosition == 2) {
                    actionBarCompatM0.u(false);
                    actionBarCompatM0.t(false);
                } else {
                    actionBarCompatM0.u(true);
                    actionBarCompatM0.t(true);
                }
                StatusBarUtils.v(l1());
            }
            Object objA = i1.invoke(TrackCollection.h);
            KotlinIntrinsics.f(objA, "invoke(...)");
            H1((TrackCollection.TrackInfo) objA);
            if (!eventFromSystemUiHider && (l012 = this.systemUiHider) != null) {
                KotlinIntrinsics.d(l012);
                l012.d();
            }
        } else {
            if (actionBarCompatM0 != null) {
                StatusBarUtils.r(l1());
            }
            if (!eventFromSystemUiHider && (l01 = this.systemUiHider) != null) {
                KotlinIntrinsics.d(l01);
                l01.a();
            }
        }
        c1.invoke(Boolean.valueOf(!show));
    }

    public final void E1() {
        try {
            androidx.fragment.app.FragmentManager fragmentManagerF0 = f0();
            KotlinIntrinsics.f(fragmentManagerF0, "getSupportFragmentManager(...)");
            fragmentManagerF0.f0();
            if (fragmentManagerF0.j0("promo") != null) {
                return;
            }
            new C3083aA0().X1(fragmentManagerF0, "promo");
            LaunchIntentHandler.a aVar = LaunchIntentHandler.i;
            aVar.c(aVar.b() + 1);
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
    }

    public final void F1() {
        Intent intent = new Intent(this, (Class<?>) ComposableActivity.class);
        intent.putExtra("screen_name", "sub_dialog");
        startActivity(intent);
    }

    public final void G1(int pagePosition) {
        ActionBarCompat actionBarCompatM0 = m0();
        C1((actionBarCompatM0 == null || actionBarCompatM0.l()) ? false : true, pagePosition);
    }

    public final void H1(TrackCollection.TrackInfo songData) {
        KotlinIntrinsics.g(songData, "songData");
        if (KotlinIntrinsics.c(songData, this.assignedSongData)) {
            return;
        }
        this.assignedSongData = songData;
        ActionBarCompat actionBarCompatM0 = m0();
        if (actionBarCompatM0 != null) {
            actionBarCompatM0.x(songData.e);
            if (songData.i()) {
                actionBarCompatM0.w(songData.h);
            } else {
                actionBarCompatM0.w("");
            }
        }
        U0.invoke(new G3(songData.a, songData.d(), songData.b()), new k(), Integer.valueOf(RCHTTPStatusCodes.SUCCESS), Integer.valueOf(RCHTTPStatusCodes.SUCCESS));
    }

    public final void I1(boolean state, boolean evenFromOnCreateOptionsMenu) {
        SwitchCompat switchCompat = this.switchLockOrient;
        if (switchCompat != null) {
            this.updatingLockOrientSwitch = true;
            try {
                KotlinIntrinsics.d(switchCompat);
                switchCompat.setChecked(state);
            } finally {
                this.updatingLockOrientSwitch = false;
            }
        }
    }

    public final void J1() {
        MenuItem menuItem = (MenuItem) this.premiumMenuWeak.get();
        if (menuItem == null) {
            return;
        }
        KotlinIntrinsics.d(menuItem);
        EventFunc0 eventFunc0 = j1;
        Boolean bool = Boolean.FALSE;
        ObjectPair objectPair = (ObjectPair) eventFunc0.invoke(new ObjectPair(bool, bool));
        Object obj = objectPair.second;
        KotlinIntrinsics.f(obj, "obj2");
        if (!((Boolean) obj).booleanValue()) {
            menuItem.setVisible(false);
            return;
        }
        Object obj2 = objectPair.first;
        KotlinIntrinsics.f(obj2, "obj1");
        if (((Boolean) obj2).booleanValue()) {
            menuItem.setIcon(RDrawable.ic_info2);
        } else {
            menuItem.setIcon(RDrawable.ic_coin);
        }
        menuItem.setVisible(true);
    }

    public final void K1() {
        L1((InterfaceC9894yX) a1.invoke(null));
    }

    public final void L1(InterfaceC9894yX currentSearchEntry) {
        MenuItem menuItem = this.searchMenuItem;
        if (menuItem == null) {
            return;
        }
        KotlinIntrinsics.d(menuItem);
        SearchView searchView = (SearchView) menuItem.getActionView();
        if (searchView == null) {
            return;
        }
        if (currentSearchEntry == null || !currentSearchEntry.isEnabled()) {
            MenuItem menuItem2 = this.searchMenuItem;
            KotlinIntrinsics.d(menuItem2);
            menuItem2.setVisible(false);
            searchView.setQueryHint("");
            return;
        }
        String strB = currentSearchEntry.b();
        MenuItem menuItem3 = this.searchMenuItem;
        KotlinIntrinsics.d(menuItem3);
        menuItem3.setVisible(true);
        if (strB == null || strB.length() == 0) {
            searchView.setTag(Integer.valueOf(currentSearchEntry.getIndex()));
            searchView.setQuery("", false);
        } else {
            searchView.setTag(Integer.valueOf(currentSearchEntry.getIndex()));
            searchView.setQuery(strB, false);
            if (searchView.isIconified()) {
                searchView.setIconified(false);
            }
        }
        searchView.setQueryHint(currentSearchEntry.a());
    }

    public final void M1(boolean state, boolean evenFromOnCreateOptionsMenu) {
        SwitchCompat switchCompat = this.switchSleepTimer;
        if (switchCompat != null) {
            this.updatingSleepTimerSwitch = true;
            try {
                KotlinIntrinsics.d(switchCompat);
                switchCompat.setChecked(state);
            } finally {
                this.updatingSleepTimerSwitch = false;
            }
        }
    }

    public final void N1(final boolean state, final boolean evenFromOnCreateOptionsMenu) {
        Handler handler = this.handler;
        if (handler == null) {
            KotlinIntrinsics.u("handler");
            handler = null;
        }
        handler.post(new Runnable() { // from class: com.daaw.Pf0
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.O1(this.B, state, evenFromOnCreateOptionsMenu);
            }
        });
    }

    public final void P1(boolean show) {
        if (!show) {
            MenuItem menuItem = this.vizBtn0MenuItem;
            if (menuItem != null) {
                KotlinIntrinsics.d(menuItem);
                if (menuItem.isVisible()) {
                    int integer = getResources().getInteger(android.R.integer.config_shortAnimTime);
                    ValueAnimator valueAnimator = this.vizMenuButtonAnimator;
                    Action1 action1 = new Action1() { // from class: com.daaw.Qf0
                        @Override // com.daaw.Action1
                        public final void invoke(Object obj) {
                            MainActivity.R1(this.a, (Integer) obj);
                        }
                    };
                    MenuItem menuItem2 = this.vizBtn0MenuItem;
                    KotlinIntrinsics.d(menuItem2);
                    Drawable icon = menuItem2.getIcon();
                    KotlinIntrinsics.d(icon);
                    this.vizMenuButtonAnimator = StatusBarUtils.e(valueAnimator, action1, icon.getAlpha(), integer, new InterfaceC6408m2() { // from class: com.daaw.Rf0
                        @Override // com.daaw.InterfaceC6408m2
                        public final void a() {
                            MainActivity.S1(this.a);
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        MenuItem menuItem3 = this.vizBtn0MenuItem;
        if (menuItem3 != null) {
            KotlinIntrinsics.d(menuItem3);
            if (menuItem3.isVisible()) {
                return;
            }
            int integer2 = getResources().getInteger(android.R.integer.config_shortAnimTime);
            MenuItem menuItem4 = this.vizBtn0MenuItem;
            KotlinIntrinsics.d(menuItem4);
            menuItem4.setVisible(true);
            MenuItem menuItem5 = this.vizBtn1MenuItem;
            KotlinIntrinsics.d(menuItem5);
            menuItem5.setVisible(true);
            MenuItem menuItem6 = this.vizBtn2MenuItem;
            KotlinIntrinsics.d(menuItem6);
            menuItem6.setVisible(true);
            ValueAnimator valueAnimator2 = this.vizMenuButtonAnimator;
            Action1 action12 = new Action1() { // from class: com.daaw.Mf0
                @Override // com.daaw.Action1
                public final void invoke(Object obj) {
                    MainActivity.Q1(this.a, (Integer) obj);
                }
            };
            MenuItem menuItem7 = this.vizBtn0MenuItem;
            KotlinIntrinsics.d(menuItem7);
            Drawable icon2 = menuItem7.getIcon();
            KotlinIntrinsics.d(icon2);
            this.vizMenuButtonAnimator = StatusBarUtils.f(valueAnimator2, action12, icon2.getAlpha(), integer2);
        }
    }

    public final boolean X0() {
        MenuItem menuItem = this.searchMenuItem;
        if (menuItem == null) {
            return false;
        }
        KotlinIntrinsics.d(menuItem);
        SearchView searchView = (SearchView) menuItem.getActionView();
        if (searchView == null || searchView.isIconified()) {
            return false;
        }
        searchView.setTag(Integer.valueOf(this.currentFragmentPage));
        searchView.setQuery("", false);
        searchView.setIconified(true);
        return true;
    }

    public final void Y0() {
        Q0.invoke();
        finish();
    }

    public final void Z0() {
        finish();
    }

    public final Fragment a1(int position) {
        b bVar = null;
        if (this.viewPager == null) {
            return null;
        }
        if (this.sectionsPagerAdapter == null) {
            KotlinIntrinsics.u("sectionsPagerAdapter");
        }
        b bVar2 = this.sectionsPagerAdapter;
        if (bVar2 == null) {
            KotlinIntrinsics.u("sectionsPagerAdapter");
        } else {
            bVar = bVar2;
        }
        CustomViewPager customViewPager = this.viewPager;
        FragmentManager fragmentManager = getFragmentManager();
        KotlinIntrinsics.d(customViewPager);
        return fragmentManager.findFragmentByTag("android:switcher:" + customViewPager.getId() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + bVar.q(position));
    }

    public final PremiumManager f1() {
        return (PremiumManager) this.purchaseService.getValue();
    }

    public final AppPreferences g1() {
        return (AppPreferences) this.sharedPrefs.getValue();
    }

    public final boolean h1() {
        return ((Boolean) this.show30DiscountDialog.getValue()).booleanValue();
    }

    public final boolean i1() {
        return ((Boolean) this.show70DiscountDialog.getValue()).booleanValue();
    }

    public final boolean j1() {
        return ((Boolean) this.showDonationDialog.getValue()).booleanValue();
    }

    public final boolean k1() {
        return ((Boolean) this.showMoreTemplatesDialog.getValue()).booleanValue();
    }

    public final Toolbar l1() {
        Toolbar toolbar = this.toolBar;
        if (toolbar != null) {
            return toolbar;
        }
        KotlinIntrinsics.u("toolBar");
        return null;
    }

    @Override // com.daaw.FragmentActivity, com.daaw.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (((Boolean) g1.invoke(Integer.valueOf(requestCode), Integer.valueOf(resultCode), data, Boolean.FALSE)).booleanValue() || resultCode != -1) {
            return;
        }
        h1.invoke(Integer.valueOf(resultCode), data);
    }

    @Override // com.daaw.AppCompatActivity, com.daaw.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        KotlinIntrinsics.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        O0.invoke(newConfig);
    }

    @Override // com.daaw.FragmentActivity, com.daaw.ComponentActivity, com.daaw.CoreComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        IL.a().c("MainActivity onCreate");
        o1 = this;
        if (AbstractC0405Bb1.a) {
            try {
                Security.insertProviderAt(Conscrypt.newProvider(), 1);
                HttpsURLConnection.setDefaultSSLSocketFactory(new TlsSocketFactory());
            } catch (Exception e2) {
                AbstractC0441Bk1.b(e2, "Failed adding TLSv1.3 - IceCast probably broken");
            }
        }
        this.playerCore = a.d.e();
        try {
            PreferenceManager.setDefaultValues(getApplicationContext(), AbstractC5339iE0.a, false);
            ListPreferenceLanguage.a(AppSettings.P(PreferenceManager.getDefaultSharedPreferences(getApplicationContext()), "pref_appLang", "en"));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        S0.invoke(getApplicationContext());
        setTheme(AppThemeManager.a(this));
        setContentView(RLayout.main_activity);
        J0.invoke(this);
        View viewFindViewById = findViewById(RId2.toolbar);
        KotlinIntrinsics.e(viewFindViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        this.toolBar = (Toolbar) viewFindViewById;
        w0(l1());
        StatusBarUtils.t(findViewById(RId2.viewStatusBarBg));
        DrawerLayout drawerLayout = (DrawerLayout) findViewById(RId2.drawer_layout);
        this.drawerLayout = drawerLayout;
        Handler handler = null;
        if (drawerLayout != null) {
            drawerLayout.a((DrawerLayout.e) NavigationDrawerController.h.f().invoke(null));
        }
        NavigationView navigationView = (NavigationView) findViewById(RId2.nav_view);
        navigationView.setBackgroundColor(StatusBarUtils.o(getTheme(), this, RAttr2.containerBackground, RColor.white_alpha_1));
        ((TextView) navigationView.g(0).findViewById(RId2.nav_version_name)).setText(AbstractC0405Bb1.m());
        navigationView.setNavigationItemSelectedListener(new NavigationView.c() { // from class: com.daaw.Uf0
            @Override // com.google.android.material.navigation.NavigationView.c
            public final boolean a(MenuItem menuItem) {
                return MainActivity.m1(this.a, menuItem);
            }
        });
        MenuItem menuItemFindItem = navigationView.getMenu().findItem(RId2.menu_premium);
        menuItemFindItem.setTitle(Html.fromHtml("<b>" + ((Object) menuItemFindItem.getTitle()) + "</b>"));
        this.premiumMenuWeak = new WeakReference(menuItemFindItem);
        View actionView = navigationView.getMenu().findItem(RId2.menu_sleep_timer).getActionView();
        KotlinIntrinsics.d(actionView);
        this.switchSleepTimer = (SwitchCompat) actionView.findViewById(RId2.drawer_switch);
        View actionView2 = navigationView.getMenu().findItem(RId2.menu_lock_orient).getActionView();
        KotlinIntrinsics.d(actionView2);
        this.switchLockOrient = (SwitchCompat) actionView2.findViewById(RId2.drawer_switch);
        SwitchCompat switchCompat = this.switchSleepTimer;
        if (switchCompat != null) {
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.daaw.Vf0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    MainActivity.n1(this.a, compoundButton, z);
                }
            });
        }
        SwitchCompat switchCompat2 = this.switchLockOrient;
        if (switchCompat2 != null) {
            switchCompat2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.daaw.Wf0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    MainActivity.o1(this.a, compoundButton, z);
                }
            });
        }
        AppSettings appSettingsE = AppSettings.e();
        appSettingsE.d0(AppSettings.J, appSettingsE.k(AppSettings.J), true);
        this.sectionsPagerAdapter = new b(getFragmentManager());
        View viewFindViewById2 = findViewById(RId2.viewPager);
        KotlinIntrinsics.e(viewFindViewById2, "null cannot be cast to non-null type com.daaw.avee.CustomViewPager");
        CustomViewPager customViewPager = (CustomViewPager) viewFindViewById2;
        this.viewPager = customViewPager;
        KotlinIntrinsics.d(customViewPager);
        b bVar = this.sectionsPagerAdapter;
        if (bVar == null) {
            KotlinIntrinsics.u("sectionsPagerAdapter");
            bVar = null;
        }
        customViewPager.setAdapter(bVar);
        CustomViewPager customViewPager2 = this.viewPager;
        KotlinIntrinsics.d(customViewPager2);
        customViewPager2.setOnSwipeOutListener(new c());
        L01 q01 = Build.VERSION.SDK_INT > 30 ? new Q01(this.viewPager, 2, getWindow()) : new M01(this.viewPager, 2);
        this.systemUiHider = q01;
        KotlinIntrinsics.d(q01);
        q01.c();
        L01 l01 = this.systemUiHider;
        KotlinIntrinsics.d(l01);
        l01.d();
        L01 l012 = this.systemUiHider;
        KotlinIntrinsics.d(l012);
        l012.b(new L01.b() { // from class: com.daaw.Xf0
            @Override // com.daaw.L01.b
            public final void a(boolean z) {
                MainActivity.p1(this.a, z);
            }
        });
        Object objA = m1.invoke(getIntent(), Boolean.FALSE);
        KotlinIntrinsics.f(objA, "invoke(...)");
        if (((Boolean) objA).booleanValue()) {
            CustomViewPager customViewPager3 = this.viewPager;
            KotlinIntrinsics.d(customViewPager3);
            customViewPager3.setCurrentItem(2);
            t1(2);
        } else {
            int iK = AppSettings.e().k(AppSettings.G);
            CustomViewPager customViewPager4 = this.viewPager;
            KotlinIntrinsics.d(customViewPager4);
            customViewPager4.setCurrentItem(iK);
            t1(iK);
        }
        CustomViewPager customViewPager5 = this.viewPager;
        KotlinIntrinsics.d(customViewPager5);
        customViewPager5.b(new d());
        Handler handler2 = this.handler;
        if (handler2 == null) {
            KotlinIntrinsics.u("handler");
            handler2 = null;
        }
        Message messageObtainMessage = handler2.obtainMessage(3);
        KotlinIntrinsics.f(messageObtainMessage, "obtainMessage(...)");
        Handler handler3 = this.handler;
        if (handler3 == null) {
            KotlinIntrinsics.u("handler");
            handler3 = null;
        }
        handler3.removeMessages(3);
        Handler handler4 = this.handler;
        if (handler4 == null) {
            KotlinIntrinsics.u("handler");
            handler4 = null;
        }
        handler4.sendMessageDelayed(messageObtainMessage, 10000L);
        Handler handler5 = this.handler;
        if (handler5 == null) {
            KotlinIntrinsics.u("handler");
            handler5 = null;
        }
        Message messageObtainMessage2 = handler5.obtainMessage(4);
        KotlinIntrinsics.f(messageObtainMessage2, "obtainMessage(...)");
        Handler handler6 = this.handler;
        if (handler6 == null) {
            KotlinIntrinsics.u("handler");
            handler6 = null;
        }
        handler6.removeMessages(4);
        Handler handler7 = this.handler;
        if (handler7 == null) {
            KotlinIntrinsics.u("handler");
        } else {
            handler = handler7;
        }
        handler.sendMessageDelayed(messageObtainMessage2, 1000L);
        FirebaseApp.q(this);
        AbstractC7329pL abstractC7329pLC = AbstractC7329pL.c();
        KotlinIntrinsics.f(abstractC7329pLC, "getInstance(...)");
        abstractC7329pLC.e(C9453wv0.b());
        ((ComposeView) findViewById(RId2.compose_view)).setContent(AbstractC1815Oo.c(535897238, true, new e()));
        ((ComposeView) findViewById(RId2.drawer_compose_view)).setContent(C2359To.a.a());
        c().h(this, new f());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        KotlinIntrinsics.g(menu, "menu");
        getMenuInflater().inflate(RMenu.main_menu, menu);
        IT0 it0 = (IT0) V0.invoke(null);
        if (it0 == null) {
            it0 = new IT0();
        }
        M1(it0.a, true);
        Boolean bool = (Boolean) W0.invoke(Boolean.FALSE);
        KotlinIntrinsics.d(bool);
        I1(bool.booleanValue(), true);
        MenuItem menuItemFindItem = menu.findItem(RId2.action_bar_search);
        this.searchMenuItem = menuItemFindItem;
        SearchView searchView = (SearchView) (menuItemFindItem != null ? menuItemFindItem.getActionView() : null);
        if (searchView != null) {
            searchView.setIconifiedByDefault(true);
            searchView.setSubmitButtonEnabled(false);
            searchView.setOnQueryTextListener(new g(searchView));
            searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.daaw.Yf0
                @Override // android.widget.SearchView.OnCloseListener
                public final boolean onClose() {
                    return MainActivity.q1();
                }
            });
            searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.daaw.Nf0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    MainActivity.r1(view, z);
                }
            });
            x1(searchView);
            K1();
        }
        J1();
        this.vizBtn0MenuItem = menu.findItem(RId2.action_bar_viz_btn0);
        this.vizBtn1MenuItem = menu.findItem(RId2.action_bar_viz_btn1);
        this.vizBtn2MenuItem = menu.findItem(RId2.action_bar_viz_btn5);
        P1(this.currentFragmentPage == 2);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.daaw.AppCompatActivity, com.daaw.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AbstractC0441Bk1.a("######### onDestroy");
        this.playerCore = null;
        this.viewPager = null;
        this.slowClosingToast = null;
        this.slowClosingTimer = null;
        this.systemUiHider = null;
        this.drawerLayout = null;
        this.switchSleepTimer = null;
        this.switchLockOrient = null;
        this.searchMenuItem = null;
        this.vizBtn0MenuItem = null;
        this.vizBtn1MenuItem = null;
        this.vizBtn2MenuItem = null;
        this.assignedSongData = null;
        P0.invoke();
        w1(false, false);
        super.onDestroy();
    }

    @Override // com.daaw.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        KotlinIntrinsics.g(event, "event");
        if (keyCode == 4 && X0()) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int keyCode, KeyEvent event) {
        KotlinIntrinsics.g(event, "event");
        int integer = AppSettings.e().K(getApplicationContext(), "pref_hold_exit", true) ? getResources().getInteger(RInteger.hold_exit_ms) : 0;
        if (keyCode != 4 || integer <= 0) {
            return super.onKeyLongPress(keyCode, event);
        }
        this.slowClosingInProgress = true;
        Context applicationContext = getApplicationContext();
        String string = getString(RString2.hold_exit);
        KotlinIntrinsics.f(string, "getString(...)");
        Toast toastMakeText = Toast.makeText(applicationContext, string, 0);
        this.slowClosingToast = toastMakeText;
        if (toastMakeText != null) {
            toastMakeText.show();
        }
        Timer timer = new Timer();
        this.slowClosingTimer = timer;
        KotlinIntrinsics.d(timer);
        timer.schedule(new h(), integer);
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        KotlinIntrinsics.g(event, "event");
        if (keyCode != 4 || !this.slowClosingInProgress) {
            return super.onKeyUp(keyCode, event);
        }
        this.slowClosingInProgress = false;
        Timer timer = this.slowClosingTimer;
        if (timer != null) {
            KotlinIntrinsics.d(timer);
            timer.cancel();
        }
        this.slowClosingTimer = null;
        Toast toast = this.slowClosingToast;
        KotlinIntrinsics.d(toast);
        toast.setText(getString(RString2.hold_exit_canceled));
        Toast toast2 = this.slowClosingToast;
        KotlinIntrinsics.d(toast2);
        toast2.setDuration(0);
        Toast toast3 = this.slowClosingToast;
        KotlinIntrinsics.d(toast3);
        toast3.show();
        return true;
    }

    @Override // com.daaw.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        KotlinIntrinsics.g(intent, "intent");
        Object objA = m1.invoke(intent, Boolean.FALSE);
        KotlinIntrinsics.f(objA, "invoke(...)");
        if (((Boolean) objA).booleanValue()) {
            CustomViewPager customViewPager = this.viewPager;
            KotlinIntrinsics.d(customViewPager);
            customViewPager.setCurrentItem(2);
            t1(2);
        }
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        KotlinIntrinsics.g(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            u1();
            return true;
        }
        if (itemId == RId2.action_bar_viz_btn0) {
            EventFunc1 eventFunc1 = n1;
            Boolean bool = Boolean.FALSE;
            Object objA = eventFunc1.invoke(1, bool);
            KotlinIntrinsics.f(objA, "invoke(...)");
            if (((Boolean) objA).booleanValue()) {
                return true;
            }
            Object objA2 = n1.invoke(2, bool);
            KotlinIntrinsics.f(objA2, "invoke(...)");
            if (((Boolean) objA2).booleanValue()) {
                return true;
            }
            Object objA3 = n1.invoke(3, bool);
            KotlinIntrinsics.f(objA3, "invoke(...)");
            if (((Boolean) objA3).booleanValue() || s1(item)) {
                return true;
            }
        } else if (itemId == RId2.action_bar_viz_btn1) {
            EventFunc1 eventFunc12 = n1;
            Boolean bool2 = Boolean.FALSE;
            Object objA4 = eventFunc12.invoke(2, bool2);
            KotlinIntrinsics.f(objA4, "invoke(...)");
            if (((Boolean) objA4).booleanValue()) {
                return true;
            }
            Object objA5 = n1.invoke(3, bool2);
            KotlinIntrinsics.f(objA5, "invoke(...)");
            if (((Boolean) objA5).booleanValue() || s1(item)) {
                return true;
            }
        } else if (itemId == RId2.action_bar_viz_btn5) {
            Object objA6 = n1.invoke(3, Boolean.FALSE);
            KotlinIntrinsics.f(objA6, "invoke(...)");
            if (((Boolean) objA6).booleanValue() || s1(item)) {
                return true;
            }
        } else if (s1(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.daaw.FragmentActivity, android.app.Activity
    public void onPause() {
        AbstractC0441Bk1.a("######### onPause");
        M0.invoke(this);
        super.onPause();
    }

    @Override // com.daaw.FragmentActivity, com.daaw.ComponentActivity, android.app.Activity, com.daaw.AbstractC9204w2.c
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        KotlinIntrinsics.g(permissions, "permissions");
        KotlinIntrinsics.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        g1().d().set(Boolean.TRUE);
        f1.invoke(this, Integer.valueOf(requestCode));
    }

    @Override // com.daaw.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        L0.invoke(this);
        if (((Boolean) g1().d().get()).booleanValue()) {
            f1().P();
        }
    }

    @Override // com.daaw.AppCompatActivity, com.daaw.FragmentActivity, android.app.Activity
    public void onStart() {
        K0.invoke(this);
        super.onStart();
        Handler handler = this.handler;
        Handler handler2 = null;
        if (handler == null) {
            KotlinIntrinsics.u("handler");
            handler = null;
        }
        Message messageObtainMessage = handler.obtainMessage(3);
        KotlinIntrinsics.f(messageObtainMessage, "obtainMessage(...)");
        Handler handler3 = this.handler;
        if (handler3 == null) {
            KotlinIntrinsics.u("handler");
            handler3 = null;
        }
        handler3.removeMessages(3);
        Handler handler4 = this.handler;
        if (handler4 == null) {
            KotlinIntrinsics.u("handler");
        } else {
            handler2 = handler4;
        }
        handler2.sendMessageDelayed(messageObtainMessage, 10000L);
        if (((Boolean) g1().d().get()).booleanValue()) {
            f1().P();
        }
    }

    @Override // com.daaw.AppCompatActivity, com.daaw.FragmentActivity, android.app.Activity
    public void onStop() {
        AbstractC0441Bk1.a("######### onStop");
        super.onStop();
        N0.invoke(this);
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        v1(true);
        super.onUserInteraction();
    }

    public final boolean s1(MenuItem item) {
        KotlinIntrinsics.g(item, "item");
        int itemId = item.getItemId();
        if (itemId == RId2.menu_settings) {
            startActivity(new Intent(this, (Class<?>) SettingsActivity.class));
            return true;
        }
        if (itemId == RId2.menu_subscribe) {
            E1();
            return true;
        }
        if (itemId == RId2.menu_sleep_timer) {
            SwitchCompat switchCompat = this.switchSleepTimer;
            KotlinIntrinsics.d(switchCompat);
            switchCompat.toggle();
            return false;
        }
        if (itemId == RId2.menu_equalizer) {
            T0.invoke(3);
            return true;
        }
        if (itemId == RId2.menu_lock_orient) {
            SwitchCompat switchCompat2 = this.switchLockOrient;
            KotlinIntrinsics.d(switchCompat2);
            switchCompat2.toggle();
            return false;
        }
        if (itemId == RId2.menu_lib) {
            CustomViewPager customViewPager = this.viewPager;
            KotlinIntrinsics.d(customViewPager);
            customViewPager.setCurrentItem(0);
            return true;
        }
        if (itemId == RId2.menu_queue) {
            CustomViewPager customViewPager2 = this.viewPager;
            KotlinIntrinsics.d(customViewPager2);
            customViewPager2.setCurrentItem(1);
            return true;
        }
        if (itemId == RId2.menu_visual) {
            CustomViewPager customViewPager3 = this.viewPager;
            KotlinIntrinsics.d(customViewPager3);
            customViewPager3.setCurrentItem(2);
            return true;
        }
        if (itemId == RId2.menu_web) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.aveeplayer.com/")));
            return true;
        }
        if (itemId == RId2.menu_contact) {
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", "Avee Player <support@aveeplayer.com>", null));
            intent.putExtra("android.intent.extra.SUBJECT", "Contact from application");
            intent.putExtra("android.intent.extra.TEXT", "");
            startActivity(Intent.createChooser(intent, "Choose an Email client:"));
            return true;
        }
        if (itemId == RId2.menu_buy_coffee) {
            A1(true);
            return true;
        }
        if (itemId != RId2.menu_premium) {
            return false;
        }
        T0.invoke(4);
        return true;
    }

    public final void t1(int position) {
        this.currentFragmentPage = position;
        Object objA = k1.invoke(Boolean.TRUE);
        KotlinIntrinsics.f(objA, "invoke(...)");
        C1(((Boolean) objA).booleanValue(), this.currentFragmentPage);
        R0.invoke(Integer.valueOf(this.currentFragmentPage), this);
        Z0.invoke(Integer.valueOf(this.currentFragmentPage));
    }

    public final void u1() {
        DrawerLayout drawerLayout = this.drawerLayout;
        if (drawerLayout == null) {
            return;
        }
        KotlinIntrinsics.d(drawerLayout);
        drawerLayout.H(8388611);
    }

    public final void v1(boolean resetTimer) {
        if (AppSettings.e().h(AppSettings.n)) {
            Handler handler = this.handler;
            Handler handler2 = null;
            if (handler == null) {
                KotlinIntrinsics.u("handler");
                handler = null;
            }
            handler.removeMessages(2);
            if (resetTimer) {
                int integer = getResources().getInteger(RInteger.video_maximize_timeout);
                Handler handler3 = this.handler;
                if (handler3 == null) {
                    KotlinIntrinsics.u("handler");
                    handler3 = null;
                }
                Message messageObtainMessage = handler3.obtainMessage(2);
                KotlinIntrinsics.f(messageObtainMessage, "obtainMessage(...)");
                Handler handler4 = this.handler;
                if (handler4 == null) {
                    KotlinIntrinsics.u("handler");
                } else {
                    handler2 = handler4;
                }
                handler2.sendMessageDelayed(messageObtainMessage, integer);
            }
        }
    }

    public final void w1(boolean b2, boolean dim) {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = dim ? 1.0f : 0.0f;
        window.setAttributes(attributes);
        if (b2) {
            window.addFlags(128);
        } else {
            window.clearFlags(128);
        }
    }

    public final void x1(SearchView searchView) {
        StatusBarUtils.u(searchView, ContextCompat.c(this, RColor.white_alpha_1), ContextCompat.c(this, RColor.text_color_m2));
    }

    public final void y1(boolean z) {
        this.show30DiscountDialog.setValue(Boolean.valueOf(z));
    }

    public final void z1(boolean z) {
        this.show70DiscountDialog.setValue(Boolean.valueOf(z));
    }
}
