package com.kakao.talk.commerce.ui.shopper;

import Bp.a;
import Dr.a;
import IZ.V;
import IZ.a2;
import L00.g1;
import L00.y0;
import L3.a;
import S2.F;
import S2.L0;
import S2.i0;
import Tp.a;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.JavascriptInterface;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.U;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.s;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.kakao.talk.activity.i;
import com.kakao.talk.activity.main.MainTabAppBarLayout;
import com.kakao.talk.activity.main.MainTabPagerAdapter;
import com.kakao.talk.activity.setting.SettingActivity;
import com.kakao.talk.application.App;
import com.kakao.talk.commerce.ui.shopper.CommerceShopperWebView;
import com.kakao.talk.commerce.ui.shopper.CommerceShopperWebViewActivity;
import com.kakao.talk.commerce.ui.shopper.a;
import com.kakao.talk.commerce.util.CommerceShopperTabBadgeHelper;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.dialog.a;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.module.webview.contract.WebViewModuleFacade;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeToolBar;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.widget.BadgeDrawable;
import com.kakao.talk.widget.CommonWebChromeClient;
import com.kakao.talk.widget.CommonWebViewClient;
import com.kakao.talk.widget.drawable.AlignedBitmapDrawable;
import com.kakao.talk.widget.webview.NestedScrollCustomWebView;
import com.kakao.tv.sis.KakaoTVSis;
import com.kakao.tv.sis.event.FloatingEvent;
import eA.C1932c;
import eA.I;
import eA.L;
import ek.d2;
import em.y;
import es.C2215j4;
import es.C2233k4;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.ThreadMode;
import ry0.A0;
import ry0.C0623f;
import ry0.C0628k;
import ry0.C0710j;
import ry0.C3293b;
import ry0.EnumC1925a;
import ry0.EnumC3292a;
import ry0.InterfaceC1926b;
import ry0.M;
import ry0.O;
import ry0.PipInfoData;
import ry0.X;
import ry0.u;
import sP.v;
import uy0.G;
import uy0.Q;

/* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ã\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002ä\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J#\u0010\u000e\u001a\u00020\u0007*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0006J\u0013\u0010\u0016\u001a\u00020\u0007*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u00072\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u0007H\u0002¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010\u0006J\u000f\u0010-\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010\u0006J\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u0010\u0006J\u000f\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010\u0006J\u000f\u00101\u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u0010\u0006J\u000f\u00102\u001a\u00020\u0007H\u0002¢\u0006\u0004\b2\u0010\u0006J\u0019\u00104\u001a\u00020\u00182\b\b\u0001\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u0010\u0006J\u000f\u00107\u001a\u00020\u0007H\u0002¢\u0006\u0004\b7\u0010\u0006J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0007H\u0002¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0006J\u000f\u0010=\u001a\u00020\u0007H\u0002¢\u0006\u0004\b=\u0010\u0006J)\u0010A\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020\u00182\u0006\u0010@\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010\u0006J\u0017\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\nH\u0002¢\u0006\u0004\bH\u0010EJ%\u0010K\u001a\u00020\u00072\u0014\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0018\u00010IH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00072\u0006\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bO\u0010PJ-\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010R\u001a\u00020Q2\b\u0010T\u001a\u0004\u0018\u00010S2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bX\u0010YJ!\u0010[\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020W2\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u0007H\u0016¢\u0006\u0004\b]\u0010\u0006J\u000f\u0010^\u001a\u00020\u0007H\u0016¢\u0006\u0004\b^\u0010\u0006J)\u0010c\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\n2\u0006\u0010`\u001a\u00020\n2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u000208H\u0016¢\u0006\u0004\be\u0010:J\u0017\u0010h\u001a\u00020\u00072\u0006\u0010g\u001a\u00020fH\u0007¢\u0006\u0004\bh\u0010iJ\u0017\u0010h\u001a\u00020\u00072\u0006\u0010g\u001a\u00020jH\u0007¢\u0006\u0004\bh\u0010kJ\u0017\u0010h\u001a\u00020\u00072\u0006\u0010g\u001a\u00020lH\u0007¢\u0006\u0004\bh\u0010mJ\u000f\u0010n\u001a\u00020\u0007H\u0016¢\u0006\u0004\bn\u0010\u0006J\u000f\u0010o\u001a\u00020\u0007H\u0016¢\u0006\u0004\bo\u0010\u0006J\u000f\u0010p\u001a\u00020\u0007H\u0016¢\u0006\u0004\bp\u0010\u0006J\u000f\u0010q\u001a\u00020\u0007H\u0016¢\u0006\u0004\bq\u0010\u0006J\u000f\u0010r\u001a\u00020\u0007H\u0016¢\u0006\u0004\br\u0010\u0006J\u0017\u0010u\u001a\u00020\u00072\u0006\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\u0007H\u0014¢\u0006\u0004\bw\u0010\u0006J\u000f\u0010x\u001a\u00020\u0007H\u0016¢\u0006\u0004\bx\u0010\u0006J\u000f\u0010y\u001a\u00020\u0007H\u0007¢\u0006\u0004\by\u0010\u0006J\u000f\u0010z\u001a\u00020\u0007H\u0007¢\u0006\u0004\bz\u0010\u0006J\u000f\u0010{\u001a\u00020\u0007H\u0007¢\u0006\u0004\b{\u0010\u0006J\u000f\u0010|\u001a\u00020\u0007H\u0007¢\u0006\u0004\b|\u0010\u0006J\u000f\u0010}\u001a\u00020\u0007H\u0007¢\u0006\u0004\b}\u0010\u0006J\u000f\u0010~\u001a\u00020\u0007H\u0007¢\u0006\u0004\b~\u0010\u0006R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\"\u0010!\u001a\u0004\u0018\u00010 8B@\u0002X\u0082\u000e¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0017\u0010\u0091\u0001\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0017\u0010\u0093\u0001\u001a\u00020\n8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0083\u0001R\u0017\u0010\u0095\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0088\u0001R\u0019\u0010\u0098\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0088\u0001R\u0019\u0010\u009c\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0097\u0001R\u0019\u0010\u009e\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0097\u0001R\u001c\u0010¢\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0019\u0010¤\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u0097\u0001R\u001a\u0010¨\u0001\u001a\u00030¥\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R!\u0010®\u0001\u001a\u00030©\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¶\u0001\u001a\u00030¯\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R!\u0010»\u0001\u001a\u00030·\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¸\u0001\u0010«\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R \u0010Ã\u0001\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÀ\u0001\u0010«\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R!\u0010Å\u0001\u001a\u00020\n8B@\u0002X\u0082\u000e¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0083\u0001\u001a\u0006\bÄ\u0001\u0010Â\u0001R\u001b\u0010È\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001a\u0010Ì\u0001\u001a\u0005\u0018\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R\u0019\u0010Î\u0001\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010\u0097\u0001R\u0018\u0010Ñ\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010Ð\u0001R\u0016\u0010Ó\u0001\u001a\u0002088BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÒ\u0001\u0010:R\u0018\u0010×\u0001\u001a\u00030Ô\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÕ\u0001\u0010Ö\u0001R6\u0010Þ\u0001\u001a!\u0012\u0016\u0012\u00140\u0018¢\u0006\u000f\bÙ\u0001\u0012\n\bÚ\u0001\u0012\u0005\b\b(Û\u0001\u0012\u0004\u0012\u00020\u00070Ø\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÜ\u0001\u0010Ý\u0001R\u0018\u0010â\u0001\u001a\u00030ß\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bà\u0001\u0010á\u0001¨\u0006å\u0001"}, d2 = {"Lcom/kakao/talk/commerce/ui/shopper/a;", "Lcom/kakao/talk/activity/main/c;", "", "LTp/a$b;", "Lcom/kakao/talk/core/ui/widget/dialog/a;", "<init>", "()V", "", "p5", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "", "initialStartOffset", "LG2/b;", "insets", "M4", "(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;ILG2/b;)V", "h5", "x5", "e5", "i5", "k5", "Lcom/google/android/material/appbar/AppBarLayout;", "V4", "(Lcom/google/android/material/appbar/AppBarLayout;)V", "", "url", "T4", "(Ljava/lang/String;)Ljava/lang/String;", "", "currentTime", "u5", "(Ljava/lang/String;J)V", "Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView;", "webView", "o5", "(Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView;)V", "", "LBp/a;", "optionsMenu", "D5", "(Ljava/util/List;)V", "U4", "O5", "B5", "F5", "z5", "A5", "O4", "P4", "N5", "M5", "resId", "Z4", "(I)Ljava/lang/String;", "s5", "C5", "", "t5", "()Z", "R4", "Q4", "S4", "Landroid/webkit/WebView;", "eventName", "jsonPayload", "W4", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "verticalOffset", "J5", "(I)V", "I5", "appBarHeight", "H5", "", "metaFromMainFragment", "W3", "(Ljava/util/Map;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onDestroy", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "b", "LeA/c;", "event", "onEvent", "(LeA/c;)V", "LeA/I;", "(LeA/I;)V", "LeA/L;", "(LeA/L;)V", "onResume", "onPause", "onStop", "T3", "U3", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "C3", "N3", "canGoBack", "initAppHeaderHeight", "initAppThemeColor", "touchStartRequest", "touchEndRequest", "scrollToTop", "Les/j4;", "H", "Les/j4;", "binding", "I", "Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView;", "d5", "()Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView;", "Lcom/kakao/talk/core/ui/widget/dialog/b;", "J", "Lcom/kakao/talk/core/ui/widget/dialog/b;", "getDialog", "()Lcom/kakao/talk/core/ui/widget/dialog/b;", "y1", "(Lcom/kakao/talk/core/ui/widget/dialog/b;)V", "dialog", "K", "Ljava/lang/String;", "shopperBaseUrl", "L", "REQUEST_ACCOUNT_SETTING", "M", "AUTO_REFRESH_INTERVAL", "N", "Z", "isManualRefresh", "O", "preLoadBaseUrlTime", "P", "isAlreadyTrackValidVisit", "Q", "forceClearHistoryWhenOnPageFinished", "Lry0/A0;", "R", "Lry0/A0;", "visitValidationJob", "S", "isHappenError", "Landroid/media/AudioManager;", "T", "Landroid/media/AudioManager;", "audioManager", "Lvp/b;", "U", "Lkotlin/Lazy;", "a5", "()Lvp/b;", "commerceLiveViewModel", "Landroidx/lifecycle/l0$c;", "V", "Landroidx/lifecycle/l0$c;", "getViewModelFactory", "()Landroidx/lifecycle/l0$c;", "setViewModelFactory", "(Landroidx/lifecycle/l0$c;)V", "viewModelFactory", "LAp/u;", "W", "c5", "()LAp/u;", "viewModel", "LXi/t;", "X", "LXi/t;", "tabLifecycle", "Y", "X4", "()I", "actionBarHeight", "Y4", "actionBarHeightAddedInset", "V0", "Ljava/lang/Integer;", "appbarVerticalOffset", "Landroid/media/AudioManager$OnModeChangedListener;", "i1", "Landroid/media/AudioManager$OnModeChangedListener;", "onModeChangedListener", "x1", "isOnModeChangedListenerRegistered", "Landroidx/appcompat/widget/Toolbar$h;", "Landroidx/appcompat/widget/Toolbar$h;", "menuItemClickListener", "r5", "isInvalidState", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper;", "b5", "()Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper;", "commerceShopperTabBadgeHelper", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "type", "H3", "()Lkotlin/jvm/functions/Function1;", "callbackOfActivationPageViewLog", "Lcom/kakao/talk/activity/main/MainTabPagerAdapter$TabInfo;", "J3", "()Lcom/kakao/talk/activity/main/MainTabPagerAdapter$TabInfo;", "tabInfo", "A1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a extends com.kakao.talk.activity.main.c<Object> implements a.b, com.kakao.talk.core.ui.widget.dialog.a {
    public static final int B1 = 8;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public C2215j4 binding;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public CommerceShopperWebView webView;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public com.kakao.talk.core.ui.widget.dialog.b dialog;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final String shopperBaseUrl = v.a.y(C0710j.b1, new Object[0]);

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final int REQUEST_ACCOUNT_SETTING = 100;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final long AUTO_REFRESH_INTERVAL = 300000;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public boolean isManualRefresh;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public long preLoadBaseUrlTime;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public boolean isAlreadyTrackValidVisit;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public boolean forceClearHistoryWhenOnPageFinished;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public A0 visitValidationJob;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public boolean isHappenError;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public AudioManager audioManager;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Lazy commerceLiveViewModel;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public l0.c viewModelFactory;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public Integer appbarVerticalOffset;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public Xi.t tabLifecycle;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final Lazy actionBarHeight;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public int actionBarHeightAddedInset;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final AudioManager.OnModeChangedListener onModeChangedListener;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public boolean isOnModeChangedListenerRegistered;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final Toolbar.h menuItemClickListener;

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$checkValidVisit$1", f = "CommerceShopperTabFragment.kt", l = {965}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    this.C = 1;
                    if (X.b(5000L, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                a.this.N5();
            } catch (CancellationException unused) {
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$collectCommerceLiveViewModelEvent$1", f = "CommerceShopperTabFragment.kt", l = {1155}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$collectCommerceLiveViewModelEvent$1$1", f = "CommerceShopperTabFragment.kt", l = {1157}, m = "invokeSuspend")
        public static final class C0252a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ a D;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0253a<T> implements uy0.h {
                public final /* synthetic */ a C;

                /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$c$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class C0254a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[EnumC3292a.values().length];
                        try {
                            iArr[EnumC3292a.EMIT_PIP_INFO.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        a = iArr;
                    }
                }

                public C0253a(a aVar) {
                    this.C = aVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Pair<? extends EnumC3292a, ? extends Object> pair, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    if (!this.C.O3()) {
                        return Unit.a;
                    }
                    if (this.C.r5()) {
                        return Unit.a;
                    }
                    if (C0254a.a[((EnumC3292a) pair.g()).ordinal()] != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Object objH = pair.h();
                    PipInfoData pipInfoData = objH instanceof PipInfoData ? (PipInfoData) objH : null;
                    if (pipInfoData == null) {
                        return Unit.a;
                    }
                    a aVar = this.C;
                    NestedScrollCustomWebView nestedScrollCustomWebViewD5 = aVar.d5();
                    String eventName = pipInfoData.getEventName();
                    String string = pipInfoData.getJsonPayload().toString();
                    Intrinsics.i(string, "toString(...)");
                    aVar.W4(nestedScrollCustomWebViewD5, eventName, string);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0252a(a aVar, Continuation<? super C0252a> continuation) {
                super(2, continuation);
                this.D = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0252a(this.D, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object objF = rx0.a.f();
                int i = this.C;
                try {
                    if (i == 0) {
                        ResultKt.b(obj);
                        G<Pair<EnumC3292a, Object>> gE2 = this.D.a5().e2();
                        C0253a c0253a = new C0253a(this.D);
                        this.C = 1;
                        if (gE2.collect(c0253a, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Exception unused) {
                    return Unit.a;
                }
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B viewLifecycleOwner = a.this.getViewLifecycleOwner();
                Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                s.b bVar = s.b.CREATED;
                C0252a c0252a = new C0252a(a.this, null);
                this.C = 1;
                if (U.b(viewLifecycleOwner, bVar, c0252a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$collectPipEventFlow$1", f = "CommerceShopperTabFragment.kt", l = {1142}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$collectPipEventFlow$1$1", f = "CommerceShopperTabFragment.kt", l = {1144}, m = "invokeSuspend")
        public static final class C0255a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ a D;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0256a<T> implements uy0.h {
                public final /* synthetic */ a C;

                public C0256a(a aVar) {
                    this.C = aVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(FloatingEvent floatingEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    this.C.a5().f2(floatingEvent);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0255a(a aVar, Continuation<? super C0255a> continuation) {
                super(2, continuation);
                this.D = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0255a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                try {
                    if (i == 0) {
                        ResultKt.b(obj);
                        uy0.g gVarE = KakaoTVSis.a.e();
                        C0256a c0256a = new C0256a(this.D);
                        this.C = 1;
                        if (gVarE.collect(c0256a, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj);
                    }
                } catch (Exception unused) {
                }
                return Unit.a;
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B viewLifecycleOwner = a.this.getViewLifecycleOwner();
                Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                s.b bVar = s.b.CREATED;
                C0255a c0255a = new C0255a(a.this, null);
                this.C = 1;
                if (U.b(viewLifecycleOwner, bVar, c0255a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$collectShopperConfig$1", f = "CommerceShopperTabFragment.kt", l = {1181}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$collectShopperConfig$1$1", f = "CommerceShopperTabFragment.kt", l = {1182}, m = "invokeSuspend")
        public static final class C0257a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ a D;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0258a<T> implements uy0.h {
                public final /* synthetic */ a C;

                public C0258a(a aVar) {
                    this.C = aVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(List<? extends Bp.a> list, Continuation<? super Unit> continuation) {
                    this.C.D5(list);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0257a(a aVar, Continuation<? super C0257a> continuation) {
                super(2, continuation);
                this.D = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0257a(this.D, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    Q<List<Bp.a>> qD2 = this.D.c5().d2();
                    C0258a c0258a = new C0258a(this.D);
                    this.C = 1;
                    if (qD2.collect(c0258a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                Xi.t tVar = a.this.tabLifecycle;
                if (tVar != null) {
                    s.b bVar = s.b.STARTED;
                    C0257a c0257a = new C0257a(a.this, null);
                    this.C = 1;
                    if (U.b(tVar, bVar, c0257a, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$collectShopperConfig$2", f = "CommerceShopperTabFragment.kt", l = {}, m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            MainTabAppBarLayout mainTabAppBarLayout;
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            C2215j4 c2215j4 = a.this.binding;
            if (c2215j4 != null && (mainTabAppBarLayout = c2215j4.b) != null) {
                mainTabAppBarLayout.x(true, false);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/commerce/ui/shopper/a$g", "Lcom/google/android/material/appbar/AppBarLayout$Behavior$a;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "", "canDrag", "(Lcom/google/android/material/appbar/AppBarLayout;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends AppBarLayout.Behavior.a {
        public boolean canDrag(AppBarLayout appBarLayout) {
            Intrinsics.j(appBarLayout, "appBarLayout");
            return false;
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/commerce/ui/shopper/a$h", "Lcom/kakao/talk/commerce/ui/shopper/CommerceShopperWebView$a;", "Landroid/webkit/WebView;", "webView", "", "a", "(Landroid/webkit/WebView;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h implements CommerceShopperWebView.a {
        public h() {
        }

        @Override // com.kakao.talk.commerce.ui.shopper.CommerceShopperWebView.a
        public void a(WebView webView) {
            Intrinsics.j(webView, "webView");
            a.this.N5();
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/kakao/talk/commerce/ui/shopper/a$i", "Lcom/kakao/talk/widget/CommonWebChromeClient;", "Landroid/webkit/WebView;", "view", "", "progress", "", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "", "skipWaitingDialog", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class i extends CommonWebChromeClient {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(FragmentActivity fragmentActivity) {
            super(fragmentActivity, (ProgressBar) null, 2, (DefaultConstructorMarker) null);
            Intrinsics.g(fragmentActivity);
        }

        public void onProgressChanged(WebView view, int progress) {
            ProgressBar progressBar;
            CommerceShopperRefreshLayout commerceShopperRefreshLayout;
            Intrinsics.j(view, "view");
            boolean z = progress >= 90;
            if (!a.this.isManualRefresh) {
                C2215j4 c2215j4 = a.this.binding;
                if (c2215j4 == null || (progressBar = c2215j4.c) == null) {
                    return;
                }
                progressBar.setVisibility(z ? 8 : 0);
                return;
            }
            if (z) {
                C2215j4 c2215j42 = a.this.binding;
                if (c2215j42 != null && (commerceShopperRefreshLayout = c2215j42.f) != null) {
                    commerceShopperRefreshLayout.setRefreshing(false);
                }
                a.this.isManualRefresh = false;
            }
        }

        public boolean skipWaitingDialog() {
            return true;
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001c\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"com/kakao/talk/commerce/ui/shopper/a$j", "Lcom/kakao/talk/widget/CommonWebViewClient;", "", "getBaseUrlHost", "()Ljava/lang/String;", "url", "", "shouldLoadNative", "(Ljava/lang/String;)Z", "Landroid/webkit/WebView;", "view", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "Landroid/graphics/Bitmap;", "favicon", "", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "webView", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Lcom/kakao/talk/widget/CommonWebViewClient$WebViewNetworkErrorHandler;", "getErrorHandler", "()Lcom/kakao/talk/widget/CommonWebViewClient$WebViewNetworkErrorHandler;", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "errorResponse", "onReceivedHttpError", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class j extends CommonWebViewClient {
        public final /* synthetic */ CommerceShopperWebView b;

        public j(CommerceShopperWebView commerceShopperWebView) {
            this.b = commerceShopperWebView;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final void b(CommerceShopperWebView commerceShopperWebView, j jVar, a aVar, WebView webView, int i, String str) {
            ConstraintLayout constraintLayout;
            ProgressBar progressBar;
            TdEmptyView tdEmptyView;
            if (commerceShopperWebView.canGoBack()) {
                commerceShopperWebView.goBack();
            } else {
                ((CommonWebViewClient) jVar).clearHistory = true;
                commerceShopperWebView.loadUrl("about:blank");
            }
            C2215j4 c2215j4 = aVar.binding;
            if (c2215j4 != null && (tdEmptyView = c2215j4.e) != null) {
                tdEmptyView.setDescriptionText(2132025446);
            }
            C2215j4 c2215j42 = aVar.binding;
            if (c2215j42 != null && (progressBar = c2215j42.c) != null) {
                progressBar.setVisibility(8);
            }
            commerceShopperWebView.setVisibility(8);
            C2215j4 c2215j43 = aVar.binding;
            if (c2215j43 == null || (constraintLayout = c2215j43.e) == null) {
                return;
            }
            constraintLayout.setVisibility(0);
        }

        public String getBaseUrlHost() {
            return C0710j.b1;
        }

        public CommonWebViewClient.WebViewNetworkErrorHandler getErrorHandler() {
            final CommerceShopperWebView commerceShopperWebView = this.b;
            final a aVar = a.this;
            return new CommonWebViewClient.WebViewNetworkErrorHandler() { // from class: Ap.s
                public final void handleReceivedError(WebView webView, int i, String str) {
                    a.j.b(commerceShopperWebView, this, aVar, webView, i, str);
                }
            };
        }

        public void onPageFinished(WebView webView, String url) {
            super.onPageFinished(webView, url);
            if (a.this.forceClearHistoryWhenOnPageFinished) {
                if (webView != null) {
                    webView.clearHistory();
                }
                a.this.forceClearHistoryWhenOnPageFinished = false;
            }
            a.this.a5().c2(url);
        }

        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            ConstraintLayout constraintLayout;
            super.onPageStarted(view, url, favicon);
            if (Intrinsics.e(url, "about:blank")) {
                return;
            }
            if (a.this.isHappenError) {
                a.this.isHappenError = false;
                return;
            }
            this.b.setVisibility(0);
            C2215j4 c2215j4 = a.this.binding;
            if (c2215j4 == null || (constraintLayout = c2215j4.e) == null) {
                return;
            }
            constraintLayout.setVisibility(8);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
            ConstraintLayout constraintLayout;
            TdEmptyView tdEmptyView;
            super/*android.webkit.WebViewClient*/.onReceivedHttpError(view, request, errorResponse);
            if (view != null) {
                a aVar = a.this;
                NestedScrollCustomWebView nestedScrollCustomWebView = this.b;
                if (errorResponse == null || errorResponse.getStatusCode() < 500 || request == null || !request.isForMainFrame()) {
                    return;
                }
                Uri url = request.getUrl();
                if (Intrinsics.e(url != null ? url.getHost() : null, getBaseUrlHost())) {
                    C2215j4 c2215j4 = aVar.binding;
                    if (c2215j4 != null && (tdEmptyView = c2215j4.e) != null) {
                        tdEmptyView.setDescriptionText(2132019404);
                    }
                    nestedScrollCustomWebView.setVisibility(8);
                    C2215j4 c2215j42 = aVar.binding;
                    if (c2215j42 != null && (constraintLayout = c2215j42.e) != null) {
                        constraintLayout.setVisibility(0);
                    }
                    aVar.isHappenError = true;
                }
            }
        }

        public boolean shouldLoadNative(String url) {
            return !com.kakao.talk.util.i.f0.matcher(url).matches();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public boolean shouldOverrideUrlLoading(WebView view, String url) throws NoWhenBranchMatchedException {
            Uri uri;
            String host;
            CommerceShopperRefreshLayout commerceShopperRefreshLayout;
            if (url != null && (uri = Uri.parse(url)) != null) {
                NestedScrollCustomWebView nestedScrollCustomWebView = this.b;
                a aVar = a.this;
                C0623f c0623f = C0623f.a;
                if (!c0623f.g(uri)) {
                    if (!Dr.c.c(uri)) {
                        if (Intrinsics.e(uri.getScheme(), "app") && (host = uri.getHost()) != null) {
                            switch (host.hashCode()) {
                                case -1177318867:
                                    if (host.equals("account")) {
                                        FragmentActivity activity = aVar.getActivity();
                                        if (activity != null) {
                                            Intent intentB = WebViewModuleFacade.b.b(yM.t.Q(), activity, (Uri) null, false, 6, (Object) null);
                                            intentB.putExtra("finish_on_login", true);
                                            aVar.startActivityForResult(intentB, aVar.REQUEST_ACCOUNT_SETTING);
                                        }
                                        return true;
                                    }
                                    break;
                                case -942509435:
                                    if (host.equals("kakaotv")) {
                                        String queryParameter = uri.getQueryParameter("status");
                                        if (queryParameter != null && iy0.s.J(queryParameter, "play", true)) {
                                            cM.o.S();
                                        }
                                        return true;
                                    }
                                    break;
                                case 542598550:
                                    if (host.equals("inapp_webview")) {
                                        String queryParameter2 = uri.getQueryParameter("url");
                                        if (queryParameter2 != null) {
                                            Context contextRequireContext = aVar.requireContext();
                                            Intrinsics.i(contextRequireContext, "requireContext(...)");
                                            aVar.startActivity(IntentUtils.G(contextRequireContext, queryParameter2, false, (String) null, 8, (Object) null));
                                        }
                                        return true;
                                    }
                                    break;
                                case 2067098215:
                                    if (host.equals("shopper")) {
                                        List<String> pathSegments = uri.getPathSegments();
                                        Intrinsics.i(pathSegments, "getPathSegments(...)");
                                        if (Intrinsics.e((String) CollectionsKt.getOrNull(pathSegments, 0), "swipe_to_refresh")) {
                                            boolean booleanQueryParameter = uri.getBooleanQueryParameter("enable", true);
                                            C2215j4 c2215j4 = aVar.binding;
                                            if (c2215j4 != null && (commerceShopperRefreshLayout = c2215j4.f) != null) {
                                                commerceShopperRefreshLayout.setEnabled(booleanQueryParameter);
                                            }
                                        }
                                        return true;
                                    }
                                    break;
                            }
                        }
                    } else {
                        if (Intrinsics.e(uri.getHost(), C0710j.T)) {
                            CommerceShopperWebViewActivity.Companion companion = CommerceShopperWebViewActivity.INSTANCE;
                            Context contextRequireContext2 = aVar.requireContext();
                            Intrinsics.i(contextRequireContext2, "requireContext(...)");
                            String string = uri.toString();
                            Intrinsics.i(string, "toString(...)");
                            aVar.startActivity(companion.a(contextRequireContext2, string));
                            return true;
                        }
                        if (Intrinsics.e(uri.getHost(), C0710j.b1)) {
                            String string2 = uri.toString();
                            Intrinsics.i(string2, "toString(...)");
                            if (!StringsKt__StringsKt.f0(string2, "/kctab/", false, 2, (Object) null)) {
                                return super.shouldOverrideUrlLoading(view, url);
                            }
                        }
                        FragmentActivity fragmentActivityRequireActivity = aVar.requireActivity();
                        Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
                        Intent intentK = Dr.c.k(uri, fragmentActivityRequireActivity, wm.a.a.c("talk_shopping_tab"));
                        if (intentK != null) {
                            aVar.startActivity(intentK);
                            return true;
                        }
                    }
                } else {
                    c0623f.i(nestedScrollCustomWebView, url);
                    return true;
                }
            }
            boolean zShouldOverrideUrlLoading = super.shouldOverrideUrlLoading(view, url);
            if (zShouldOverrideUrlLoading) {
                return zShouldOverrideUrlLoading;
            }
            a aVar2 = a.this;
            Context contextRequireContext3 = aVar2.requireContext();
            Intrinsics.i(contextRequireContext3, "requireContext(...)");
            Intrinsics.g(url);
            aVar2.startActivity(IntentUtils.G(contextRequireContext3, url, false, (String) null, 8, (Object) null));
            return true;
        }
    }

    /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$observeAppLifeCycleEvent$1", f = "CommerceShopperTabFragment.kt", l = {296}, m = "invokeSuspend")
    public static final class k extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$k$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.shopper.CommerceShopperTabFragment$observeAppLifeCycleEvent$1$1", f = "CommerceShopperTabFragment.kt", l = {297}, m = "invokeSuspend")
        public static final class C0259a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ a D;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0260a<T> implements uy0.h {
                public final /* synthetic */ a C;

                /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.shopper.a$k$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: CommerceShopperTabFragment.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class C0261a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[C0628k.b.values().length];
                        try {
                            iArr[C0628k.b.ON_START.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[C0628k.b.ON_STOP.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        a = iArr;
                    }
                }

                public C0260a(a aVar) {
                    this.C = aVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(C0628k.b bVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    if (bVar == null || !this.C.O3()) {
                        return Unit.a;
                    }
                    int i = C0261a.a[bVar.ordinal()];
                    if (i == 1) {
                        Boxing.a(this.C.t5());
                    } else if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0259a(a aVar, Continuation<? super C0259a> continuation) {
                super(2, continuation);
                this.D = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0259a(this.D, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    G<C0628k.b> gC = C0628k.C.c();
                    C0260a c0260a = new C0260a(this.D);
                    this.C = 1;
                    if (gC.collect(c0260a, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B viewLifecycleOwner = a.this.getViewLifecycleOwner();
                Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                s.b bVar = s.b.CREATED;
                C0259a c0259a = new C0259a(a.this, null);
                this.C = 1;
                if (U.b(viewLifecycleOwner, bVar, c0259a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class l extends Lambda implements Function0<Fragment> {
        public final /* synthetic */ Fragment C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Fragment fragment) {
            super(0);
            this.C = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m26invoke() {
            return this.C;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/n0;", "invoke", "()Landroidx/lifecycle/n0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class m extends Lambda implements Function0<n0> {
        public final /* synthetic */ Function0 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Function0 function0) {
            super(0);
            this.C = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final n0 m27invoke() {
            return (n0) this.C.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class n extends Lambda implements Function0<m0> {
        public final /* synthetic */ Lazy C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Lazy lazy) {
            super(0);
            this.C = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m28invoke() {
            return androidx.fragment.app.U.a(this.C).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class o extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Function0 function0, Lazy lazy) {
            super(0);
            this.C = function0;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m29invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            if (function0 != null && (aVar = (L3.a) function0.invoke()) != null) {
                return aVar;
            }
            androidx.lifecycle.p pVarA = androidx.fragment.app.U.a(this.D);
            androidx.lifecycle.p pVar = pVarA instanceof androidx.lifecycle.p ? pVarA : null;
            return pVar != null ? pVar.getDefaultViewModelCreationExtras() : a.a.b;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class p extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ Fragment C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Fragment fragment, Lazy lazy) {
            super(0);
            this.C = fragment;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m30invoke() {
            l0.c defaultViewModelProviderFactory;
            androidx.lifecycle.p pVarA = androidx.fragment.app.U.a(this.D);
            androidx.lifecycle.p pVar = pVarA instanceof androidx.lifecycle.p ? pVarA : null;
            return (pVar == null || (defaultViewModelProviderFactory = pVar.getDefaultViewModelProviderFactory()) == null) ? this.C.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class q extends Lambda implements Function0<Fragment> {
        public final /* synthetic */ Fragment C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Fragment fragment) {
            super(0);
            this.C = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m31invoke() {
            return this.C;
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/n0;", "invoke", "()Landroidx/lifecycle/n0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class r extends Lambda implements Function0<n0> {
        public final /* synthetic */ Function0 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(Function0 function0) {
            super(0);
            this.C = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final n0 m32invoke() {
            return (n0) this.C.invoke();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class s extends Lambda implements Function0<m0> {
        public final /* synthetic */ Lazy C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(Lazy lazy) {
            super(0);
            this.C = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m33invoke() {
            return androidx.fragment.app.U.a(this.C).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class t extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ Lazy D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(Function0 function0, Lazy lazy) {
            super(0);
            this.C = function0;
            this.D = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m34invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            if (function0 != null && (aVar = (L3.a) function0.invoke()) != null) {
                return aVar;
            }
            androidx.lifecycle.p pVarA = androidx.fragment.app.U.a(this.D);
            androidx.lifecycle.p pVar = pVarA instanceof androidx.lifecycle.p ? pVarA : null;
            return pVar != null ? pVar.getDefaultViewModelCreationExtras() : a.a.b;
        }
    }

    public a() {
        Object systemService = App.I.a().getSystemService("audio");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        l lVar = new l(this);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        Lazy lazyA = LazyKt__LazyJVMKt.a(lazyThreadSafetyMode, new m(lVar));
        this.commerceLiveViewModel = androidx.fragment.app.U.b(this, Reflection.c(C3293b.class), new n(lazyA), new o(null, lazyA), new p(this, lazyA));
        Function0 function0 = new Function0() { // from class: Ap.n
            public final Object invoke() {
                return com.kakao.talk.commerce.ui.shopper.a.P5(this.C);
            }
        };
        Lazy lazyA2 = LazyKt__LazyJVMKt.a(lazyThreadSafetyMode, new r(new q(this)));
        this.viewModel = androidx.fragment.app.U.b(this, Reflection.c(u.class), new s(lazyA2), new t(null, lazyA2), function0);
        this.actionBarHeight = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ap.o
            public final Object invoke() {
                return Integer.valueOf(com.kakao.talk.commerce.ui.shopper.a.L4(this.C));
            }
        });
        this.onModeChangedListener = i50.b.a.c() ? new AudioManager.OnModeChangedListener() { // from class: Ap.p
            @Override // android.media.AudioManager.OnModeChangedListener
            public final void onModeChanged(int i2) {
                com.kakao.talk.commerce.ui.shopper.a.y5(this.a, i2);
            }
        } : null;
        this.menuItemClickListener = new Toolbar.h() { // from class: Ap.q
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return com.kakao.talk.commerce.ui.shopper.a.w5(this.a, menuItem);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void E5(a aVar, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        aVar.D5(list);
    }

    public static final void G5(a aVar) {
        MainTabAppBarLayout mainTabAppBarLayout;
        C2215j4 c2215j4 = aVar.binding;
        if (c2215j4 == null || (mainTabAppBarLayout = c2215j4.b) == null) {
            return;
        }
        mainTabAppBarLayout.x(true, true);
    }

    public static final void K5(a aVar) {
        CommerceShopperWebView commerceShopperWebViewD5;
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = aVar.d5();
        if (nestedScrollCustomWebViewD5 == null || !nestedScrollCustomWebViewD5.isAttachedToWindow() || (commerceShopperWebViewD5 = aVar.d5()) == null) {
            return;
        }
        commerceShopperWebViewD5.setNestedScrollingEnabled(true);
    }

    public static final int L4(a aVar) {
        return aVar.getResources().getDimensionPixelSize(2131165270);
    }

    public static final void L5(a aVar) {
        CommerceShopperWebView commerceShopperWebViewD5;
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = aVar.d5();
        if (nestedScrollCustomWebViewD5 == null || !nestedScrollCustomWebViewD5.isAttachedToWindow() || (commerceShopperWebViewD5 = aVar.d5()) == null) {
            return;
        }
        commerceShopperWebViewD5.setNestedScrollingEnabled(false);
    }

    public static final void N4(a aVar) {
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = aVar.d5();
        if (nestedScrollCustomWebViewD5 == null || !nestedScrollCustomWebViewD5.isAttachedToWindow()) {
            return;
        }
        NestedScrollCustomWebView nestedScrollCustomWebViewD52 = aVar.d5();
        Boolean boolValueOf = nestedScrollCustomWebViewD52 != null ? Boolean.valueOf(nestedScrollCustomWebViewD52.canGoBack()) : null;
        CommerceShopperWebView commerceShopperWebViewD5 = aVar.d5();
        if (commerceShopperWebViewD5 != null) {
            commerceShopperWebViewD5.loadUrl("javascript:window.__canGoBackResult(" + boolValueOf + ")");
        }
    }

    public static final l0.c P5(a aVar) {
        return aVar.getViewModelFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3293b a5() {
        return (C3293b) this.commerceLiveViewModel.getValue();
    }

    private final CommerceShopperTabBadgeHelper b5() {
        return I3().I4();
    }

    private final void e5() {
        Toolbar toolbar;
        AppCompatActivity activity = getActivity();
        Intrinsics.h(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        u.a supportActionBar = activity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.v(false);
        }
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 != null && (toolbar = c2215j4.g) != null) {
            toolbar.setToolbarMainTab(true);
            toolbar.s();
            String string = getString(2132025367);
            Intrinsics.i(string, "getString(...)");
            toolbar.setToolbarMainTitle(string);
            a2.a aVar = a2.m;
            boolean zX = aVar.c().X();
            Context contextRequireContext = requireContext();
            Intrinsics.i(contextRequireContext, "requireContext(...)");
            toolbar.setOverflowIcon(L00.M.f(contextRequireContext, 2131231080, 2131102551, zX));
            Resources resources = toolbar.getResources();
            a2 a2VarC = aVar.c();
            Context contextRequireContext2 = requireContext();
            Intrinsics.i(contextRequireContext2, "requireContext(...)");
            toolbar.setBackground(new AlignedBitmapDrawable(resources, a2.J(a2VarC, contextRequireContext2, 2131236012, 2131102550, (i.a) null, false, 24, (Object) null)));
            toolbar.setNavigationIcon((Drawable) null);
        }
        E5(this, null, 1, null);
    }

    public static final void f5(a aVar) {
        CommerceShopperWebView commerceShopperWebViewD5;
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = aVar.d5();
        if (nestedScrollCustomWebViewD5 == null || !nestedScrollCustomWebViewD5.isAttachedToWindow() || (commerceShopperWebViewD5 = aVar.d5()) == null) {
            return;
        }
        commerceShopperWebViewD5.loadUrl("javascript:window.__appHeaderHeightResult(" + aVar.Y4() + ")");
    }

    public static final void g5(a aVar) {
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = aVar.d5();
        if (nestedScrollCustomWebViewD5 == null || !nestedScrollCustomWebViewD5.isAttachedToWindow()) {
            return;
        }
        String str = "{themeTitleColor: '" + aVar.Z4(2131102570) + "', themeBackgroundColor: '" + aVar.Z4(2131102518) + "'}";
        CommerceShopperWebView commerceShopperWebViewD5 = aVar.d5();
        if (commerceShopperWebViewD5 != null) {
            commerceShopperWebViewD5.loadUrl("javascript:window.__appThemeColorResult(" + str + ")");
        }
    }

    public static final Unit j5(a aVar, View view) {
        Intrinsics.j(view, "it");
        aVar.forceClearHistoryWhenOnPageFinished = true;
        aVar.C5();
        return Unit.a;
    }

    public static final boolean l5(a aVar, SwipeRefreshLayout swipeRefreshLayout, View view) {
        Intrinsics.j(swipeRefreshLayout, "parent");
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = aVar.d5();
        return nestedScrollCustomWebViewD5 != null && nestedScrollCustomWebViewD5.canScrollVertically(-1);
    }

    public static final void m5(a aVar) {
        aVar.forceClearHistoryWhenOnPageFinished = true;
        aVar.isManualRefresh = true;
        aVar.C5();
        EnumC1925a.D001.action(2).h();
    }

    public static final void n5(a aVar, AppBarLayout appBarLayout, int i2) {
        aVar.J5(i2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final L0 q5(C2215j4 c2215j4, a aVar, int i2, View view, L0 l0) {
        Intrinsics.j(view, "<unused var>");
        Intrinsics.j(l0, "insets");
        G2.b bVarA = S2.L0.a(l0);
        c2215j4.g.applyWindowInsets(bVarA);
        CommerceShopperRefreshLayout commerceShopperRefreshLayout = c2215j4.f;
        Intrinsics.i(commerceShopperRefreshLayout, "swipeRefreshLayout");
        aVar.M4(commerceShopperRefreshLayout, i2, bVarA);
        ConstraintLayout constraintLayout = c2215j4.e;
        Intrinsics.i(constraintLayout, "refreshView");
        constraintLayout.setPadding(bVarA.a, bVarA.b, bVarA.c, constraintLayout.getPaddingBottom());
        ProgressBar progressBar = c2215j4.c;
        Intrinsics.i(progressBar, "progressBar");
        progressBar.setPadding(progressBar.getPaddingLeft(), bVarA.b, progressBar.getPaddingRight(), progressBar.getPaddingBottom());
        aVar.actionBarHeightAddedInset = c2215j4.g.getMinimumHeight() + bVarA.b;
        aVar.H5(aVar.Y4());
        return l0;
    }

    public static final Unit t4(String str) {
        Intrinsics.j(str, "it");
        EnumC1925a.D001.action(201).e("t", str).h();
        return Unit.a;
    }

    public static /* synthetic */ void v5(a aVar, String str, long j2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j2 = SystemClock.elapsedRealtime();
        }
        aVar.u5(str, j2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean w5(a aVar, MenuItem menuItem) throws NoWhenBranchMatchedException {
        Bp.a aVarC2 = aVar.c5().c2(menuItem.getItemId());
        if (aVarC2 instanceof a.Search) {
            EnumC1925a.A044.action(22).h();
            Uri uri = Uri.parse(((a.Search) aVarC2).getLandingUrl());
            FragmentActivity fragmentActivityRequireActivity = aVar.requireActivity();
            Intrinsics.i(fragmentActivityRequireActivity, "requireActivity(...)");
            Dr.c.a(uri, fragmentActivityRequireActivity, wm.a.a.c("talk_shopping_tab"), true, a.b.a);
            return true;
        }
        if (aVarC2 instanceof a.My) {
            EnumC1925a.A044.action(21).h();
            Uri uri2 = Uri.parse(((a.My) aVarC2).getLandingUrl());
            FragmentActivity fragmentActivityRequireActivity2 = aVar.requireActivity();
            Intrinsics.i(fragmentActivityRequireActivity2, "requireActivity(...)");
            Dr.c.a(uri2, fragmentActivityRequireActivity2, wm.a.a.c("talk_shopping_tab"), true, a.b.a);
            return true;
        }
        if (aVarC2 instanceof a.Gift) {
            EnumC1925a.A044.action(24).h();
            Uri uri3 = Uri.parse(((a.Gift) aVarC2).getLandingUrl());
            FragmentActivity fragmentActivityRequireActivity3 = aVar.requireActivity();
            Intrinsics.i(fragmentActivityRequireActivity3, "requireActivity(...)");
            Dr.c.a(uri3, fragmentActivityRequireActivity3, wm.a.a.c("talk_shopping_tab"), true, a.b.a);
            return true;
        }
        if (!(aVarC2 instanceof a.Cart)) {
            if (!Intrinsics.e(aVarC2, a.e.e)) {
                return false;
            }
            EnumC1925a.A045.action(20).h();
            aVar.startActivity(new Intent((Context) aVar.getActivity(), (Class<?>) SettingActivity.class));
            return true;
        }
        EnumC1925a.A044.action(23).h();
        Uri uri4 = Uri.parse(((a.Cart) aVarC2).getLandingUrl());
        FragmentActivity fragmentActivityRequireActivity4 = aVar.requireActivity();
        Intrinsics.i(fragmentActivityRequireActivity4, "requireActivity(...)");
        Dr.c.a(uri4, fragmentActivityRequireActivity4, wm.a.a.c("talk_shopping_tab"), true, a.b.a);
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void y5(a aVar, int i2) {
        if (i2 == 0) {
            C0623f.a.b(aVar.d5(), HU.f.a.g3(), aVar.isResumed());
        } else if (i2 == 1 || i2 == 2) {
            C0623f.a.b(aVar.d5(), false, aVar.isResumed());
        }
    }

    public final void A5() {
        Xi.t tVar;
        if (r5() || (tVar = this.tabLifecycle) == null || !tVar.getLifecycle().d().isAtLeast(s.b.CREATED)) {
            return;
        }
        tVar.d();
    }

    public final void B5() {
        A3();
    }

    public void C3() {
        super/*Xd.n*/.C3();
        M5();
    }

    public final void C5() {
        String url;
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
        Uri uri = (nestedScrollCustomWebViewD5 == null || (url = nestedScrollCustomWebViewD5.getUrl()) == null) ? null : Uri.parse(url);
        if (uri != null && !uri.isHierarchical()) {
            NestedScrollCustomWebView nestedScrollCustomWebViewD52 = d5();
            v5(this, nestedScrollCustomWebViewD52 != null ? nestedScrollCustomWebViewD52.getUrl() : null, 0L, 2, null);
            return;
        }
        HashMap map = new HashMap();
        if (uri != null) {
            for (String str : uri.getQueryParameterNames()) {
                if (Intrinsics.e(str, "tab")) {
                    List<String> queryParameters = uri.getQueryParameters(str);
                    if (queryParameters.size() > 0) {
                        map.put(str, queryParameters.get(0));
                    }
                }
            }
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            for (Map.Entry entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            String string = builderBuildUpon.toString();
            Intrinsics.i(string, "toString(...)");
            v5(this, string, 0L, 2, null);
        }
    }

    @Override // com.kakao.talk.core.ui.widget.dialog.a
    public void D0(FragmentActivity fragmentActivity, Integer num, int i2, Function0<Unit> function0, Function0<Unit> function02) {
        a.C0287a.l(this, fragmentActivity, num, i2, function0, function02);
    }

    public final void D5(List<? extends Bp.a> optionsMenu) {
        TdAppBar tdAppBar;
        TdAppBar tdAppBar2;
        Menu menu;
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 != null && (tdAppBar2 = c2215j4.g) != null && (menu = tdAppBar2.getMenu()) != null) {
            menu.clear();
        }
        U4(optionsMenu);
        C2215j4 c2215j42 = this.binding;
        if (c2215j42 == null || (tdAppBar = c2215j42.g) == null) {
            return;
        }
        s50.e.e(tdAppBar, this.menuItemClickListener);
    }

    public final void F5() {
        CommerceShopperRefreshLayout commerceShopperRefreshLayout;
        CommerceShopperRefreshLayout commerceShopperRefreshLayout2;
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 != null && (commerceShopperRefreshLayout2 = c2215j4.f) != null) {
            commerceShopperRefreshLayout2.setEnabled(false);
        }
        C2215j4 c2215j42 = this.binding;
        if (c2215j42 == null || (commerceShopperRefreshLayout = c2215j42.f) == null) {
            return;
        }
        commerceShopperRefreshLayout.setEnabled(true);
    }

    @Override // com.kakao.talk.core.ui.widget.dialog.a
    public void H1(Context context, Integer num, String str, Function0<Unit> function0, int i2, Function0<Unit> function02, int i3) {
        a.C0287a.k(this, context, num, str, function0, i2, function02, i3);
    }

    public Function1<String, Unit> H3() {
        return new Function1() { // from class: Ap.f
            public final Object invoke(Object obj) {
                return com.kakao.talk.commerce.ui.shopper.a.t4((String) obj);
            }
        };
    }

    public final void H5(int appBarHeight) {
        String strM = iy0.l.m("\n                window.__appHeaderHeightResult(" + appBarHeight + ");\n                ");
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
        if (nestedScrollCustomWebViewD5 != null) {
            nestedScrollCustomWebViewD5.evaluateJavascript(strM, null);
        }
    }

    public final void I5() {
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
        if (nestedScrollCustomWebViewD5 != null) {
            nestedScrollCustomWebViewD5.evaluateJavascript("window.dispatchEvent(new CustomEvent('appTabButtonClicked'));", null);
        }
    }

    public MainTabPagerAdapter.TabInfo J3() {
        return MainTabPagerAdapter.TabInfo.SHOPPING_TAB;
    }

    public final void J5(int verticalOffset) {
        if (isResumed()) {
            Integer num = this.appbarVerticalOffset;
            if (num != null && num.intValue() == verticalOffset) {
                return;
            }
            String strM = iy0.l.m("\n                window.dispatchEvent(new CustomEvent('appHeaderScrollChange', { \n                detail: { y: " + verticalOffset + " } \n                }));\n                ");
            NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
            if (nestedScrollCustomWebViewD5 != null) {
                nestedScrollCustomWebViewD5.evaluateJavascript(strM, null);
            }
            this.appbarVerticalOffset = Integer.valueOf(verticalOffset);
        }
    }

    public final void M4(SwipeRefreshLayout swipeRefreshLayout, int i2, G2.b bVar) {
        int iX4 = X4() + bVar.b;
        int i3 = i2 + iX4;
        swipeRefreshLayout.setPadding(bVar.a, swipeRefreshLayout.getPaddingTop(), bVar.c, swipeRefreshLayout.getPaddingBottom());
        swipeRefreshLayout.setProgressViewOffset(false, i3, iX4 + i3);
    }

    public final void M5() {
        Kp.b bVar = Kp.b.a;
        Object objInvoke = Kp.r.e(Kp.o.INSTANCE, InterfaceC1926b.class).invoke();
        if (objInvoke == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.kakao.talk.core.tracker.Tracker");
        }
        ((InterfaceC1926b) objInvoke).i();
    }

    public void N3() {
        MainTabAppBarLayout mainTabAppBarLayout;
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 != null && (mainTabAppBarLayout = c2215j4.b) != null) {
            mainTabAppBarLayout.x(true, false);
        }
        if (t5()) {
            return;
        }
        I5();
    }

    public final void N5() {
        if (this.isAlreadyTrackValidVisit) {
            return;
        }
        this.isAlreadyTrackValidVisit = true;
        EnumC1925a.D001.action(1).h();
    }

    public final void O4() {
        A0 a0;
        A0 a02 = this.visitValidationJob;
        if (a02 != null && !a02.r() && (a0 = this.visitValidationJob) != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
        }
        this.visitValidationJob = null;
    }

    public final void O5() {
        TdAppBar tdAppBar;
        Menu menu;
        MenuItem menuItemFindItem;
        CharSequence title;
        ThemeToolBar themeToolBar;
        Context context;
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 == null || (tdAppBar = c2215j4.g) == null || (menu = tdAppBar.getMenu()) == null || (menuItemFindItem = menu.findItem(5)) == null) {
            return;
        }
        HU.f fVar = HU.f.a;
        boolean z = d2.Companion.a() || fVar.o2() || fVar.p2();
        if (z) {
            CharSequence title2 = menuItemFindItem.getTitle();
            C2215j4 c2215j42 = this.binding;
            title = ((Object) title2) + " " + ((c2215j42 == null || (themeToolBar = c2215j42.g) == null || (context = themeToolBar.getContext()) == null) ? null : context.getString(2132025710));
        } else {
            title = menuItemFindItem.getTitle();
        }
        F.c(menuItemFindItem, title);
        Drawable icon = menuItemFindItem.getIcon();
        BadgeDrawable badgeDrawable = icon instanceof BadgeDrawable ? (BadgeDrawable) icon : null;
        if (badgeDrawable != null) {
            badgeDrawable.setBadge(z);
        }
    }

    public final void P4() {
        this.visitValidationJob = ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new b(null), 3, (Object) null);
    }

    public final void Q4() {
        B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new c(null), 3, (Object) null);
    }

    public final void R4() {
        B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new d(null), 3, (Object) null);
    }

    public final void S4() {
        androidx.lifecycle.v vVarA;
        Xi.t tVar = this.tabLifecycle;
        if (tVar != null && (vVarA = C.a(tVar)) != null) {
            ry0.i.d(vVarA, (CoroutineContext) null, (O) null, new e(null), 3, (Object) null);
        }
        g1.c(this, new f(null));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void T3() {
        boolean z;
        MainTabAppBarLayout mainTabAppBarLayout;
        super.T3();
        z5();
        M5();
        O5();
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 != null && (mainTabAppBarLayout = c2215j4.b) != null) {
            mainTabAppBarLayout.x(true, false);
        }
        if (O3()) {
            if (r5()) {
                z = false;
            } else {
                F5();
                if (b5().getIsBadgeClicked()) {
                    s5();
                    z = true;
                } else {
                    t5();
                    z = false;
                }
                C0623f.a.b(d5(), HU.f.a.g3(), true);
                C3293b c3293bA5 = a5();
                NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
                c3293bA5.c2(nestedScrollCustomWebViewD5 != null ? nestedScrollCustomWebViewD5.getUrl() : null);
            }
            this.isAlreadyTrackValidVisit = false;
            P4();
        } else {
            z = false;
        }
        HashMap map = new HashMap();
        map.put("m", z ? "new" : "not");
        EnumC1925a.D001.action(0).f(map).h();
        W3(map);
    }

    public final String T4(String url) {
        Uri uri;
        return !Intrinsics.e((url == null || (uri = Uri.parse(url)) == null) ? null : uri.getHost(), C0710j.b1) ? this.shopperBaseUrl : url;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void U3() {
        super.U3();
        A5();
        O4();
        if (r5()) {
            return;
        }
        C0623f.a.b(d5(), false, false);
    }

    public final void U4(List<? extends Bp.a> optionsMenu) {
        TdAppBar tdAppBar;
        Menu menu;
        Context context;
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 == null || (tdAppBar = c2215j4.g) == null || (menu = tdAppBar.getMenu()) == null || (context = getContext()) == null) {
            return;
        }
        int i2 = 0;
        for (Object obj : optionsMenu) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Bp.a aVar = (Bp.a) obj;
            menu.add(0, aVar.getOptionsMenuId(), i3, aVar.getTitleResId()).setShowAsActionFlags(2).setIcon(L00.M.g(context, aVar.getIconResId(), true));
            i2 = i3;
        }
        O5();
    }

    public final void V4(AppBarLayout appBarLayout) {
        CoordinatorLayout.f layoutParams = appBarLayout.getLayoutParams();
        CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? layoutParams : null;
        if (fVar != null) {
            AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
            behavior.setDragCallback(new g());
            fVar.o(behavior);
        }
    }

    public void W3(Map<String, String> metaFromMainFragment) {
        EnumC1925a.D001.action(200).f(metaFromMainFragment).h();
    }

    public final void W4(WebView webView, String eventName, String jsonPayload) {
        y0.a.c(eventName);
        String strM = iy0.l.m("\n                webview.commerce.emitEvent(\"" + eventName + "\", " + jsonPayload + ")\n        ");
        if (webView != null) {
            webView.evaluateJavascript(strM, null);
        }
    }

    public final int X4() {
        return ((Number) this.actionBarHeight.getValue()).intValue();
    }

    public final int Y4() {
        return ((int) (this.actionBarHeightAddedInset / Resources.getSystem().getDisplayMetrics().density)) + 1;
    }

    public final String Z4(int resId) {
        a2 a2VarC = a2.m.c();
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        int iB = a2.B(a2VarC, contextRequireContext, resId, 0, (i.a) null, 12, (Object) null);
        return Color.red(iB) + "," + Color.green(iB) + "," + Color.blue(iB);
    }

    public boolean b() {
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
        if (nestedScrollCustomWebViewD5 == null || !nestedScrollCustomWebViewD5.canGoBack()) {
            return false;
        }
        CommerceShopperWebView commerceShopperWebViewD5 = d5();
        if (commerceShopperWebViewD5 != null) {
            commerceShopperWebViewD5.goBack();
        }
        return true;
    }

    public final u c5() {
        return (u) this.viewModel.getValue();
    }

    @JavascriptInterface
    public final void canGoBack() {
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
        if (nestedScrollCustomWebViewD5 == null || nestedScrollCustomWebViewD5.isAttachedToWindow()) {
            requireActivity().runOnUiThread(new Runnable() { // from class: Ap.m
                @Override // java.lang.Runnable
                public final void run() {
                    com.kakao.talk.commerce.ui.shopper.a.N4(this.C);
                }
            });
        }
    }

    public final CommerceShopperWebView d5() {
        ViewStub viewStub;
        if (this.webView == null) {
            C2215j4 c2215j4 = this.binding;
            CommerceShopperWebView commerceShopperWebView = null;
            Object objInflate = (c2215j4 == null || (viewStub = c2215j4.h) == null) ? null : viewStub.inflate();
            CommerceShopperWebView commerceShopperWebView2 = objInflate instanceof CommerceShopperWebView ? (CommerceShopperWebView) objInflate : null;
            if (commerceShopperWebView2 != null) {
                o5(commerceShopperWebView2);
                commerceShopperWebView = commerceShopperWebView2;
            }
            this.webView = commerceShopperWebView;
        }
        return this.webView;
    }

    @Override // com.kakao.talk.core.ui.widget.dialog.a
    public com.kakao.talk.core.ui.widget.dialog.b getDialog() {
        return this.dialog;
    }

    public final l0.c getViewModelFactory() {
        l0.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.B("viewModelFactory");
        return null;
    }

    public final void h5() {
        ProtectionLayout protectionLayout;
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 == null || (protectionLayout = c2215j4.d) == null) {
            return;
        }
        a2 a2VarC = a2.m.c();
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        S2.h.c(protectionLayout, a2.B(a2VarC, contextRequireContext, 2131102518, 0, (i.a) null, 12, (Object) null), 0);
    }

    public final void i5() {
        TdEmptyView tdEmptyView;
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 == null || (tdEmptyView = c2215j4.e) == null) {
            return;
        }
        TdEmptyView.L(tdEmptyView, false, new Function1() { // from class: Ap.h
            public final Object invoke(Object obj) {
                return com.kakao.talk.commerce.ui.shopper.a.j5(this.C, (View) obj);
            }
        }, 1, null);
    }

    @JavascriptInterface
    public final void initAppHeaderHeight() {
        requireActivity().runOnUiThread(new Runnable() { // from class: Ap.k
            @Override // java.lang.Runnable
            public final void run() {
                com.kakao.talk.commerce.ui.shopper.a.f5(this.C);
            }
        });
    }

    @JavascriptInterface
    public final void initAppThemeColor() {
        requireActivity().runOnUiThread(new Runnable() { // from class: Ap.g
            @Override // java.lang.Runnable
            public final void run() {
                com.kakao.talk.commerce.ui.shopper.a.g5(this.C);
            }
        });
    }

    public final void k5() {
        MainTabAppBarLayout mainTabAppBarLayout;
        CommerceShopperRefreshLayout commerceShopperRefreshLayout;
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 != null && (commerceShopperRefreshLayout = c2215j4.f) != null) {
            commerceShopperRefreshLayout.setOnChildScrollUpCallback(new SwipeRefreshLayout.i() { // from class: Ap.c
                public final boolean a(SwipeRefreshLayout swipeRefreshLayout, View view) {
                    return com.kakao.talk.commerce.ui.shopper.a.l5(this.a, swipeRefreshLayout, view);
                }
            });
            commerceShopperRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: Ap.d
                public final void onRefresh() {
                    com.kakao.talk.commerce.ui.shopper.a.m5(this.C);
                }
            });
        }
        C2215j4 c2215j42 = this.binding;
        if (c2215j42 == null || (mainTabAppBarLayout = c2215j42.b) == null) {
            return;
        }
        mainTabAppBarLayout.d(new AppBarLayout.g() { // from class: Ap.e
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i2) {
                com.kakao.talk.commerce.ui.shopper.a.n5(this.C, appBarLayout, i2);
            }
        });
        V4(mainTabAppBarLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o5(CommerceShopperWebView webView) {
        webView.setDrawingCacheEnabled(false);
        webView.setPersistentDrawingCache(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webView.setScrollBarStyle(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setTextZoom(100);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setOverScrollMode(2);
        webView.getSettings().setMixedContentMode(0);
        C0623f.a.a(webView, new String[0]);
        webView.addJavascriptInterface(this, "webview");
        webView.setWebViewScrollChangeListener(new h());
        webView.setWebChromeClient(new i(requireActivity()));
        webView.setWebViewClient(new j(webView));
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        NestedScrollCustomWebView nestedScrollCustomWebViewD5;
        super/*Xd.n*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.REQUEST_ACCOUNT_SETTING && resultCode == -1) {
            boolean booleanExtra = false;
            if (data != null && data.hasExtra("isItemStoreSucceedSnapShot")) {
                booleanExtra = data.getBooleanExtra("isItemStoreSucceedSnapShot", false);
            }
            if (!booleanExtra || (nestedScrollCustomWebViewD5 = d5()) == null) {
                return;
            }
            nestedScrollCustomWebViewD5.reload();
        }
    }

    public void onAttach(Context context) {
        Intrinsics.j(context, "context");
        super/*Xd.n*/.onAttach(context);
        y.a.a().r().create().h(this);
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        B5();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ProtectionLayout root;
        Intrinsics.j(inflater, "inflater");
        super/*Xd.n*/.onCreateView(inflater, container, savedInstanceState);
        PackageInfo packageInfoE = V.a.E();
        this.binding = packageInfoE != null ? C2215j4.c(getLayoutInflater()) : null;
        this.actionBarHeightAddedInset = X4();
        if (packageInfoE != null) {
            R4();
            Q4();
        }
        C2215j4 c2215j4 = this.binding;
        if (c2215j4 != null && (root = c2215j4.getRoot()) != null) {
            return root;
        }
        ThemeRelativeLayout root2 = C2233k4.c(getLayoutInflater()).getRoot();
        Intrinsics.i(root2, "getRoot(...)");
        return root2;
    }

    public void onDestroy() {
        super/*Xd.n*/.onDestroy();
    }

    public void onDestroyView() {
        this.binding = null;
        this.webView = null;
        super/*Xd.n*/.onDestroyView();
    }

    @tA0.l(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1932c event) {
        Intrinsics.j(event, "event");
        if (event.getType() == 5) {
            B5();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onPause() {
        super/*Xd.n*/.onPause();
        if (this.isOnModeChangedListenerRegistered && i50.b.a.c()) {
            AudioManager.OnModeChangedListener onModeChangedListener = this.onModeChangedListener;
            if (onModeChangedListener != null) {
                this.audioManager.removeOnModeChangedListener(onModeChangedListener);
            }
            this.isOnModeChangedListenerRegistered = false;
        }
        C0623f.a.b(d5(), false, false);
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
        if (nestedScrollCustomWebViewD5 != null) {
            nestedScrollCustomWebViewD5.onPause();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onResume() {
        AudioManager.OnModeChangedListener onModeChangedListener;
        super.onResume();
        if (O3()) {
            Xi.t tVar = this.tabLifecycle;
            if (tVar != null) {
                tVar.c();
            }
        } else {
            Xi.t tVar2 = this.tabLifecycle;
            if (tVar2 != null) {
                tVar2.d();
            }
        }
        Tp.a.a.b(new C1932c(1));
        if (i50.b.a.c() && D2.b.checkSelfPermission(requireContext(), "android.permission.READ_PHONE_STATE") == -1 && (onModeChangedListener = this.onModeChangedListener) != null) {
            this.audioManager.addOnModeChangedListener(D2.b.getMainExecutor(requireContext()), onModeChangedListener);
            this.isOnModeChangedListenerRegistered = true;
        }
        if (O3()) {
            O5();
            F5();
            C0623f.a.b(d5(), HU.f.a.g3(), true);
            C3293b c3293bA5 = a5();
            NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
            c3293bA5.c2(nestedScrollCustomWebViewD5 != null ? nestedScrollCustomWebViewD5.getUrl() : null);
        }
        NestedScrollCustomWebView nestedScrollCustomWebViewD52 = d5();
        if (nestedScrollCustomWebViewD52 != null) {
            nestedScrollCustomWebViewD52.onResume();
        }
    }

    public void onStop() {
        super/*Xd.n*/.onStop();
        O4();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.j(view, "view");
        super/*Xd.n*/.onViewCreated(view, savedInstanceState);
        this.tabLifecycle = new Xi.t(getViewLifecycleOwner().getLifecycle());
        e5();
        k5();
        i5();
        h5();
        p5();
        x5();
        S4();
        if (O3()) {
            Intent intent = requireActivity().getIntent();
            v5(this, intent != null ? intent.getStringExtra("EXTRA_SHOPPING_TAB_URL") : null, 0L, 2, null);
        }
    }

    public final void p5() {
        final C2215j4 c2215j4 = this.binding;
        if (c2215j4 == null) {
            return;
        }
        final int progressViewStartOffset = c2215j4.f.getProgressViewStartOffset();
        i0.H0(c2215j4.getRoot(), new S2.O() { // from class: Ap.j
            public final L0 a(View view, L0 l0) {
                return com.kakao.talk.commerce.ui.shopper.a.q5(c2215j4, this, progressViewStartOffset, view, l0);
            }
        });
    }

    public final boolean r5() {
        if (this.binding != null) {
            FragmentActivity activity = getActivity();
            if (!(activity != null ? activity.isFinishing() : true)) {
                return false;
            }
        }
        return true;
    }

    public final void s5() {
        v5(this, b5().getIsBadgeClicked() ? b5().q() : this.shopperBaseUrl, 0L, 2, null);
    }

    @JavascriptInterface
    public final void scrollToTop() {
        requireActivity().runOnUiThread(new Runnable() { // from class: Ap.r
            @Override // java.lang.Runnable
            public final void run() {
                com.kakao.talk.commerce.ui.shopper.a.G5(this.C);
            }
        });
    }

    @Override // com.kakao.talk.core.ui.widget.dialog.a
    public void t2(FragmentActivity fragmentActivity, Integer num, String str, Function0<Unit> function0, int i2, Function0<Unit> function02, int i3) {
        a.C0287a.m(this, fragmentActivity, num, str, function0, i2, function02, i3);
    }

    public final boolean t5() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.preLoadBaseUrlTime;
        if (j2 != 0 && jElapsedRealtime - j2 < this.AUTO_REFRESH_INTERVAL) {
            return false;
        }
        u5(this.shopperBaseUrl, jElapsedRealtime);
        return true;
    }

    @JavascriptInterface
    public final void touchEndRequest() {
        requireActivity().runOnUiThread(new Runnable() { // from class: Ap.i
            @Override // java.lang.Runnable
            public final void run() {
                com.kakao.talk.commerce.ui.shopper.a.K5(this.C);
            }
        });
    }

    @JavascriptInterface
    public final void touchStartRequest() {
        requireActivity().runOnUiThread(new Runnable() { // from class: Ap.l
            @Override // java.lang.Runnable
            public final void run() {
                com.kakao.talk.commerce.ui.shopper.a.L5(this.C);
            }
        });
    }

    @Override // com.kakao.talk.core.ui.widget.dialog.a
    public void u1(FragmentActivity fragmentActivity, String str, boolean z, Function0<Unit> function0) {
        a.C0287a.g(this, fragmentActivity, str, z, function0);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void u5(String url, long currentTime) {
        this.preLoadBaseUrlTime = currentTime;
        C0623f c0623f = C0623f.a;
        c0623f.j(d5(), T4(url), c0623f.f());
        NestedScrollCustomWebView nestedScrollCustomWebViewD5 = d5();
        if (nestedScrollCustomWebViewD5 != null) {
            nestedScrollCustomWebViewD5.setScrollY(0);
        }
    }

    public final void x5() {
        B viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ry0.i.d(C.a(viewLifecycleOwner), (CoroutineContext) null, (O) null, new k(null), 3, (Object) null);
    }

    @Override // com.kakao.talk.core.ui.widget.dialog.a
    public void y1(com.kakao.talk.core.ui.widget.dialog.b bVar) {
        this.dialog = bVar;
    }

    public final void z5() {
        Xi.t tVar;
        if (r5() || (tVar = this.tabLifecycle) == null || !tVar.getLifecycle().d().isAtLeast(s.b.CREATED)) {
            return;
        }
        tVar.c();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @tA0.l(threadMode = ThreadMode.MAIN)
    public final void onEvent(I event) {
        Intrinsics.j(event, "event");
        if (event.getType() == 2 && O3()) {
            C0623f.a.b(d5(), HU.f.a.g3(), isResumed());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @tA0.l(threadMode = ThreadMode.MAIN)
    public final void onEvent(L event) {
        Intrinsics.j(event, "event");
        if (O3() && isResumed()) {
            int type = event.getType();
            if (type != 4) {
                switch (type) {
                    case 21:
                    case 22:
                        C0623f.a.b(d5(), false, isResumed());
                        break;
                }
                return;
            }
            C0623f.a.b(d5(), HU.f.a.g3(), isResumed());
        }
    }
}
