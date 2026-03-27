package com.kakao.talk.commerce.ui.store;

import Dr.a;
import IZ.a0;
import L00.y0;
import S2.L0;
import Tp.a;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.Html;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.core.view.insets.ProtectionLayout;
import androidx.lifecycle.C;
import androidx.lifecycle.U;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s;
import cT.E;
import com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.widget.CommonWebChromeClient;
import com.kakao.talk.widget.CommonWebViewClient;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.talk.widget.webview.WebViewHelper;
import com.kakao.tv.sis.KakaoTVSis;
import com.kakao.tv.sis.event.FloatingEvent;
import com.kakao.tv.sis.utils.OverlayPermissionChecker;
import eA.L;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import n.H;
import n.r;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0622e;
import ry0.C0633o;
import ry0.C0710j;
import ry0.C3040c;
import ry0.C3293b;
import ry0.EnumC3292a;
import ry0.InterfaceC3038a;
import ry0.M;
import ry0.O;
import ry0.PipInfoData;
import sP.v;
import uy0.G;

/* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u0000 Ò\u00012\u00020\u00012\u00020\u0002:\u0004Ó\u0001Ô\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b&\u0010\u0004J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b'\u0010\u0011J\u0019\u0010(\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b(\u0010\u001dJ\u0019\u0010)\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b)\u0010\u001dJ\u0019\u0010*\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b*\u0010\u001dJ\u0019\u0010+\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b+\u0010\u001dJ\u0019\u0010,\u001a\u00020\u001b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b,\u0010\u001dJ\u0019\u0010-\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b-\u0010\u0011J\u000f\u0010.\u001a\u00020\u0005H\u0002¢\u0006\u0004\b.\u0010\u0004J!\u00101\u001a\u0004\u0018\u00010\u000e2\u0006\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000eH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0002¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u001eH\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u001bH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000eH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0005H\u0002¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\u0005H\u0002¢\u0006\u0004\b;\u0010\u0004J'\u0010>\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u000eH\u0002¢\u0006\u0004\b>\u0010?J'\u0010A\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u000eH\u0002¢\u0006\u0004\bA\u0010?J\u000f\u0010B\u001a\u00020\u000eH\u0002¢\u0006\u0004\bB\u00109J\u000f\u0010C\u001a\u00020\u000eH\u0002¢\u0006\u0004\bC\u00109J\u000f\u0010D\u001a\u00020\u0005H\u0002¢\u0006\u0004\bD\u0010\u0004J\u0019\u0010G\u001a\u00020\u00052\b\u0010F\u001a\u0004\u0018\u00010EH\u0014¢\u0006\u0004\bG\u0010HJ\u001f\u0010M\u001a\u00020K2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020KH\u0014¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0005H\u0014¢\u0006\u0004\bO\u0010\u0004J\u000f\u0010P\u001a\u00020\u0005H\u0014¢\u0006\u0004\bP\u0010\u0004J\u0017\u0010Q\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\bQ\u0010\rJ\u000f\u0010R\u001a\u00020\u0005H\u0014¢\u0006\u0004\bR\u0010\u0004J\u000f\u0010S\u001a\u00020\u0005H\u0014¢\u0006\u0004\bS\u0010\u0004J\u000f\u0010T\u001a\u00020\u0005H\u0016¢\u0006\u0004\bT\u0010\u0004J\u000f\u0010U\u001a\u00020\u0005H\u0016¢\u0006\u0004\bU\u0010\u0004J\u000f\u0010V\u001a\u00020\u0005H\u0014¢\u0006\u0004\bV\u0010\u0004J\u000f\u0010W\u001a\u00020\u0005H\u0017¢\u0006\u0004\bW\u0010\u0004J)\u0010\\\u001a\u00020\u00052\u0006\u0010Y\u001a\u00020X2\u0006\u0010Z\u001a\u00020X2\b\u0010[\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\u00052\u0006\u0010_\u001a\u00020^H\u0007¢\u0006\u0004\b`\u0010aR\u0014\u0010d\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001b\u0010l\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010f\u001a\u0004\bk\u0010hR\u001b\u0010o\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010f\u001a\u0004\bn\u0010hR\u001b\u0010r\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010f\u001a\u0004\bq\u0010hR\u001b\u0010u\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010f\u001a\u0004\bt\u0010hR\u001b\u0010x\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010f\u001a\u0004\bw\u0010hR\u001b\u0010{\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010f\u001a\u0004\bz\u0010hR\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010f\u001a\u0004\b~\u0010\u007fR\u001e\u0010\u0083\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010f\u001a\u0005\b\u0082\u0001\u0010\u007fR \u0010\u0088\u0001\u001a\u00030\u0084\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010f\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R \u0010\u008d\u0001\u001a\u00030\u0089\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008a\u0001\u0010f\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R \u0010\u0092\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008f\u0001\u0010f\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0097\u0001\u001a\u00030\u0093\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0001\u0010f\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0099\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010cR\u0018\u0010\u009b\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010}R\u001a\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010cR\u0018\u0010\u009f\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010}R\u0018\u0010¡\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010}R\u0018\u0010£\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¢\u0001\u0010}R\u0018\u0010¥\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¤\u0001\u0010}R\u0018\u0010§\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¦\u0001\u0010}R\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001b\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010¯\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b®\u0001\u0010cR\u0018\u0010±\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b°\u0001\u0010}R\u001e\u0010µ\u0001\u001a\t\u0012\u0004\u0012\u00020\u001e0²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001a\u0010¹\u0001\u001a\u00030¶\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R \u0010¾\u0001\u001a\u00030º\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b»\u0001\u0010f\u001a\u0006\b¼\u0001\u0010½\u0001R \u0010Ã\u0001\u001a\u00030¿\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÀ\u0001\u0010f\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Ç\u0001\u001a\u00030Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R9\u0010Ì\u0001\u001a$\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0È\u0001j\u0011\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e`É\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001R\u0016\u0010Î\u0001\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0001\u00107R\u0017\u0010Ñ\u0001\u001a\u00020X8TX\u0094\u0004¢\u0006\b\u001a\u0006\bÏ\u0001\u0010Ð\u0001¨\u0006Õ\u0001"}, d2 = {"Lcom/kakao/talk/commerce/ui/store/CommerceTalkStoreActivity;", "Lcom/kakao/talk/activity/g;", "LTp/a$b;", "<init>", "()V", "", "j7", "D7", "d7", "e7", "Landroid/content/Intent;", "intent", "A7", "(Landroid/content/Intent;)V", "", "url", "B7", "(Ljava/lang/String;)V", "c7", "x6", "i7", "J7", "p7", "Landroid/webkit/WebViewClient;", "G6", "()Landroid/webkit/WebViewClient;", "K7", "", "t7", "(Ljava/lang/String;)Z", "Landroid/webkit/WebView;", "webView", "s7", "(Landroid/webkit/WebView;)V", "Lcom/kakao/talk/widget/CommonWebChromeClient;", "F6", "()Lcom/kakao/talk/widget/CommonWebChromeClient;", "g7", "A6", "I7", "x7", "w7", "u7", "v7", "C7", "f7", "w6", "siteName", "CookieName", "O6", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "E6", "D6", "()Landroid/webkit/WebView;", "h7", "()Z", "X6", "()Ljava/lang/String;", "C6", "B6", "eventName", "jsonPayload", "I6", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "schemeId", "H6", "z7", "y7", "F7", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "contentView", "LS2/L0;", "insets", "C4", "(Landroid/view/View;LS2/L0;)LS2/L0;", "onRestart", "Q4", "onNewIntent", "onStart", "onStop", "onResume", "onPause", "onDestroy", "onBackPressed", "", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "LeA/L;", "event", "onEvent", "(LeA/L;)V", "R", "Ljava/lang/String;", "cookieSiteName", "S", "Lkotlin/Lazy;", "V6", "()Landroid/view/View;", "vgNaviLayout", "T", "Y6", "webViewNaviBackButton", "U", "Z6", "webViewNaviCloseButton", "V", "W6", "vgOverlapNaviLayout", "W", "a7", "webViewOverlapNaviBackButton", "X", "b7", "webViewOverlapNaviCloseButton", "Y", "U6", "vgErrorLayout", "Landroid/widget/Button;", "Z", "L6", "()Landroid/widget/Button;", "btnErrorBack", "V0", "M6", "btnErrorRefresh", "Landroid/widget/ImageView;", "i1", "T6", "()Landroid/widget/ImageView;", "storeLogoView", "Landroid/widget/FrameLayout;", "x1", "P6", "()Landroid/widget/FrameLayout;", "fullScreenView", "Landroid/view/ViewGroup;", "y1", "R6", "()Landroid/view/ViewGroup;", "parentView", "Landroidx/core/view/insets/ProtectionLayout;", "A1", "S6", "()Landroidx/core/view/insets/ProtectionLayout;", "protectionLayout", "B1", "billingReferrer", "C1", "isAppNavigationSchemeCalled", "Q1", "backmessage", "V1", "isProgressBar", "X1", "isNotStartedPage", "i2", "isShoppingHeaderFlag", "x2", "isCheckedShoppingHeaderFlag", "y2", "isVideoFullscreen", "A2", "Landroid/view/View;", "customView", "B2", "Lcom/kakao/talk/widget/CommonWebChromeClient;", "webChromeClient", "C2", "shoppingRef", "P2", "isFirstOnStart", "", "Q2", "Ljava/util/List;", "popupWebViews", "LEp/e;", "V2", "LEp/e;", "chromeFileChooser", "Lpp/c;", "X2", "K6", "()Lpp/c;", "baseCommerceViewModel", "Lvp/b;", "P3", "N6", "()Lvp/b;", "commerceLiveViewModel", "Landroid/os/Handler;", "Q3", "Landroid/os/Handler;", "navigationHandler", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Q6", "()Ljava/util/HashMap;", "headerInfo", "d5", "isUseBaseLayout", "a5", "()I", "layoutRes", "V3", "StoreScriptInterface", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class CommerceTalkStoreActivity extends com.kakao.talk.activity.g implements a.b {
    public static final int X4 = 8;

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public View customView;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public CommonWebChromeClient webChromeClient;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public boolean isAppNavigationSchemeCalled;

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public String shoppingRef;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public String backmessage;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public boolean isNotStartedPage;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean isShoppingHeaderFlag;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public boolean isCheckedShoppingHeaderFlag;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public boolean isVideoFullscreen;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final String cookieSiteName = "https://.kakao.com";

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Lazy vgNaviLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.b
        public final Object invoke() {
            return CommerceTalkStoreActivity.N7(this.C);
        }
    });

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Lazy webViewNaviBackButton = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.f
        public final Object invoke() {
            return CommerceTalkStoreActivity.P7(this.C);
        }
    });

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Lazy webViewNaviCloseButton = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.g
        public final Object invoke() {
            return CommerceTalkStoreActivity.Q7(this.C);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final Lazy vgOverlapNaviLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.h
        public final Object invoke() {
            return CommerceTalkStoreActivity.O7(this.C);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Lazy webViewOverlapNaviBackButton = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.i
        public final Object invoke() {
            return CommerceTalkStoreActivity.R7(this.C);
        }
    });

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final Lazy webViewOverlapNaviCloseButton = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.j
        public final Object invoke() {
            return CommerceTalkStoreActivity.S7(this.C);
        }
    });

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final Lazy vgErrorLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.k
        public final Object invoke() {
            return CommerceTalkStoreActivity.M7(this.C);
        }
    });

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final Lazy btnErrorBack = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.m
        public final Object invoke() {
            return CommerceTalkStoreActivity.u6(this.C);
        }
    });

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final Lazy btnErrorRefresh = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.n
        public final Object invoke() {
            return CommerceTalkStoreActivity.v6(this.C);
        }
    });

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public final Lazy storeLogoView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.o
        public final Object invoke() {
            return CommerceTalkStoreActivity.L7(this.C);
        }
    });

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public final Lazy fullScreenView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.c
        public final Object invoke() {
            return CommerceTalkStoreActivity.J6(this.C);
        }
    });

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public final Lazy parentView = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.d
        public final Object invoke() {
            return CommerceTalkStoreActivity.E7(this.C);
        }
    });

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public final Lazy protectionLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: Cp.e
        public final Object invoke() {
            return CommerceTalkStoreActivity.H7(this.C);
        }
    });

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public String billingReferrer = "talk_etc";

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public boolean isProgressBar = true;

    /* JADX INFO: renamed from: P2, reason: from kotlin metadata */
    public boolean isFirstOnStart = true;

    /* JADX INFO: renamed from: Q2, reason: from kotlin metadata */
    public final List<WebView> popupWebViews = new ArrayList();

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    public C0622e chromeFileChooser = new C0622e(this);

    /* JADX INFO: renamed from: X2, reason: from kotlin metadata */
    public final Lazy baseCommerceViewModel = new k0(Reflection.c(C3040c.class), new l(this), new k(this), new m(null, this));

    /* JADX INFO: renamed from: P3, reason: from kotlin metadata */
    public final Lazy commerceLiveViewModel = new k0(Reflection.c(C3293b.class), new o(this), new n(this), new p(null, this));

    /* JADX INFO: renamed from: Q3, reason: from kotlin metadata */
    public final Handler navigationHandler = new i(Looper.getMainLooper());

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/commerce/ui/store/CommerceTalkStoreActivity$StoreScriptInterface;", "", "<init>", "(Lcom/kakao/talk/commerce/ui/store/CommerceTalkStoreActivity;)V", "openStoreShortcut", "", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class StoreScriptInterface {

        /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/commerce/ui/store/CommerceTalkStoreActivity$StoreScriptInterface$a", "LIZ/a0$b;", "", "b", "()Ljava/lang/Boolean;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends a0.b<Boolean> {
            public final /* synthetic */ CommerceTalkStoreActivity C;

            public a(CommerceTalkStoreActivity commerceTalkStoreActivity) {
                this.C = commerceTalkStoreActivity;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                this.C.E6();
                return Boolean.TRUE;
            }
        }

        public StoreScriptInterface() {
        }

        @JavascriptInterface
        public final void openStoreShortcut() {
            a0.a.o(new a(CommerceTalkStoreActivity.this));
        }
    }

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RL.m.values().length];
            try {
                iArr[RL.m.Never.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RL.m.Wifi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RL.m.Always.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity$collectCommerceLiveViewModelEvent$1", f = "CommerceTalkStoreActivity.kt", l = {1038}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements uy0.h {
            public final /* synthetic */ CommerceTalkStoreActivity C;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0262a {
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

            public a(CommerceTalkStoreActivity commerceTalkStoreActivity) {
                this.C = commerceTalkStoreActivity;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair<? extends EnumC3292a, ? extends Object> pair, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                if (C0262a.a[((EnumC3292a) pair.g()).ordinal()] != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                Object objH = pair.h();
                PipInfoData pipInfoData = objH instanceof PipInfoData ? (PipInfoData) objH : null;
                if (pipInfoData == null) {
                    return Unit.a;
                }
                WebView webView = ((com.kakao.talk.activity.g) this.C).M;
                if (webView != null) {
                    CommerceTalkStoreActivity commerceTalkStoreActivity = this.C;
                    String eventName = pipInfoData.getEventName();
                    String string = pipInfoData.getJsonPayload().toString();
                    Intrinsics.i(string, "toString(...)");
                    commerceTalkStoreActivity.I6(webView, eventName, string);
                }
                return Unit.a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceTalkStoreActivity.this.new c(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                G<Pair<EnumC3292a, Object>> gE2 = CommerceTalkStoreActivity.this.N6().e2();
                a aVar = new a(CommerceTalkStoreActivity.this);
                this.C = 1;
                if (gE2.collect(aVar, this) == objF) {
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

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity$collectPipEventFlow$1", f = "CommerceTalkStoreActivity.kt", l = {1028}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity$collectPipEventFlow$1$1", f = "CommerceTalkStoreActivity.kt", l = {1029}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ CommerceTalkStoreActivity D;

            /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0263a<T> implements uy0.h {
                public final /* synthetic */ CommerceTalkStoreActivity C;

                public C0263a(CommerceTalkStoreActivity commerceTalkStoreActivity) {
                    this.C = commerceTalkStoreActivity;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(FloatingEvent floatingEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    this.C.N6().f2(floatingEvent);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CommerceTalkStoreActivity commerceTalkStoreActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = commerceTalkStoreActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.g gVarE = KakaoTVSis.a.e();
                    C0263a c0263a = new C0263a(this.D);
                    this.C = 1;
                    if (gVarE.collect(c0263a, this) == objF) {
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

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceTalkStoreActivity.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                CommerceTalkStoreActivity commerceTalkStoreActivity = CommerceTalkStoreActivity.this;
                s.b bVar = s.b.STARTED;
                a aVar = new a(commerceTalkStoreActivity, null);
                this.C = 1;
                if (U.b(commerceTalkStoreActivity, bVar, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/kakao/talk/commerce/ui/store/CommerceTalkStoreActivity$e", "Lcom/kakao/talk/widget/CommonWebViewClient;", "", "url", "", "shouldLoadNative", "(Ljava/lang/String;)Z", "", "a", "()Ljava/lang/Void;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends CommonWebViewClient {
        public Void a() {
            return null;
        }

        public /* bridge */ /* synthetic */ String getBaseUrlHost() {
            return (String) a();
        }

        public boolean shouldLoadNative(String url) {
            Intrinsics.j(url, "url");
            return !com.kakao.talk.util.i.f0.matcher(url).matches();
        }
    }

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(d1 = {"\u0000Q\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ3\u0010#\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"com/kakao/talk/commerce/ui/store/CommerceTalkStoreActivity$f", "Lcom/kakao/talk/widget/CommonWebChromeClient;", "Landroid/webkit/WebView;", "window", "", "onCloseWindow", "(Landroid/webkit/WebView;)V", "", "skipWaitingDialog", "()Z", "view", "", "progress", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "webView", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "Landroid/webkit/WebChromeClient$FileChooserParams;", "fileChooserParams", "onShowFileChooser", "(Landroid/webkit/WebView;Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)Z", "Landroid/view/View;", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "()V", "isDialog", "isUserGesture", "Landroid/os/Message;", "resultMsg", "onCreateWindow", "(Landroid/webkit/WebView;ZZLandroid/os/Message;)Z", "C", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "customViewCallback", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f extends CommonWebChromeClient {

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public WebChromeClient.CustomViewCallback customViewCallback;

        /* JADX WARN: Multi-variable type inference failed */
        public f(ProgressBar progressBar) {
            super(CommerceTalkStoreActivity.this, progressBar);
        }

        public static final void n(CommerceTalkStoreActivity commerceTalkStoreActivity) {
            ProgressBar progressBar = ((com.kakao.talk.activity.g) commerceTalkStoreActivity).N;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        }

        public static final void o(CommerceTalkStoreActivity commerceTalkStoreActivity, WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            commerceTalkStoreActivity.chromeFileChooser.s(webView, valueCallback, fileChooserParams);
        }

        public void onCloseWindow(WebView window) {
            Intrinsics.j(window, "window");
            CommerceTalkStoreActivity.this.A6();
        }

        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            WebView.HitTestResult hitTestResult = view != null ? view.getHitTestResult() : null;
            if (hitTestResult != null) {
                hitTestResult.getExtra();
            }
            WebView webViewD6 = CommerceTalkStoreActivity.this.D6();
            CommerceTalkStoreActivity.this.s7(webViewD6);
            CommerceTalkStoreActivity.this.R6().addView(webViewD6, new ViewGroup.LayoutParams(-1, -1));
            CommerceTalkStoreActivity.this.popupWebViews.add(webViewD6);
            Object obj = resultMsg != null ? resultMsg.obj : null;
            Intrinsics.h(obj, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
            ((WebView.WebViewTransport) obj).setWebView(webViewD6);
            resultMsg.sendToTarget();
            return true;
        }

        public void onHideCustomView() {
            try {
                if (CommerceTalkStoreActivity.this.isVideoFullscreen) {
                    CommerceTalkStoreActivity.this.isVideoFullscreen = false;
                    View view = CommerceTalkStoreActivity.this.customView;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    CommerceTalkStoreActivity.this.P6().removeView(CommerceTalkStoreActivity.this.customView);
                    CommerceTalkStoreActivity.this.customView = null;
                    WebChromeClient.CustomViewCallback customViewCallback = this.customViewCallback;
                    if (customViewCallback != null) {
                        customViewCallback.onCustomViewHidden();
                    }
                    CommerceTalkStoreActivity.this.P6().setVisibility(8);
                    this.customViewCallback = null;
                    WebView webView = ((com.kakao.talk.activity.g) CommerceTalkStoreActivity.this).M;
                    if (webView != null) {
                        webView.clearFocus();
                    }
                }
            } catch (IllegalStateException | NullPointerException unused) {
            }
        }

        public void onProgressChanged(WebView view, int progress) {
            ProgressBar progressBar;
            Intrinsics.j(view, "view");
            if (skipWaitingDialog() || !CommerceTalkStoreActivity.this.isProgressBar) {
                return;
            }
            ProgressBar progressBar2 = ((com.kakao.talk.activity.g) CommerceTalkStoreActivity.this).N;
            if (progressBar2 != null) {
                progressBar2.setVisibility(0);
            }
            ProgressBar progressBar3 = ((com.kakao.talk.activity.g) CommerceTalkStoreActivity.this).N;
            if (progressBar3 != null) {
                progressBar3.setProgress(progress);
            }
            if (progress < 90 || (progressBar = ((com.kakao.talk.activity.g) CommerceTalkStoreActivity.this).N) == null) {
                return;
            }
            final CommerceTalkStoreActivity commerceTalkStoreActivity = CommerceTalkStoreActivity.this;
            progressBar.postDelayed(new Runnable() { // from class: Cp.x
                @Override // java.lang.Runnable
                public final void run() {
                    CommerceTalkStoreActivity.f.n(commerceTalkStoreActivity);
                }
            }, 500L);
        }

        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            Intrinsics.j(view, "view");
            Intrinsics.j(callback, "callback");
            CommerceTalkStoreActivity.this.isVideoFullscreen = true;
            CommerceTalkStoreActivity.this.P6().addView(view);
            CommerceTalkStoreActivity.this.customView = view;
            CommerceTalkStoreActivity.this.P6().setVisibility(0);
            CommerceTalkStoreActivity.this.P6().bringToFront();
            this.customViewCallback = callback;
        }

        public boolean onShowFileChooser(final WebView webView, final ValueCallback<Uri[]> filePathCallback, final WebChromeClient.FileChooserParams fileChooserParams) {
            Intrinsics.j(webView, "webView");
            Intrinsics.j(filePathCallback, "filePathCallback");
            Intrinsics.j(fileChooserParams, "fileChooserParams");
            CommerceTalkStoreActivity.this.g7();
            Handler handler = new Handler(Looper.getMainLooper());
            final CommerceTalkStoreActivity commerceTalkStoreActivity = CommerceTalkStoreActivity.this;
            handler.postDelayed(new Runnable() { // from class: Cp.y
                @Override // java.lang.Runnable
                public final void run() {
                    CommerceTalkStoreActivity.f.o(commerceTalkStoreActivity, webView, filePathCallback, fileChooserParams);
                }
            }, CommerceTalkStoreActivity.this.chromeFileChooser.getShowChooserDelay());
            return true;
        }

        public boolean skipWaitingDialog() {
            return CommerceTalkStoreActivity.this.g5();
        }
    }

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0015\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 R\"\u0010#\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010+\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u0006¨\u0006,"}, d2 = {"com/kakao/talk/commerce/ui/store/CommerceTalkStoreActivity$g", "Lcom/kakao/talk/widget/CommonWebViewClient;", "", "failingUrl", "", "e", "(Ljava/lang/String;)V", "url", "", "isBaseUrl", "(Ljava/lang/String;)Z", "shouldLoadNative", "getBaseUrlHost", "()Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "shouldOverrideUrlLoading", "(Landroid/webkit/WebView;Ljava/lang/String;)Z", "view", "Landroid/graphics/Bitmap;", "favicon", "onPageStarted", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "errorCode", "description", "onReceivedError", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/WebResourceResponse;", "shouldInterceptRequest", "(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;", "a", "Z", "isErrorOccured", "()Z", "setErrorOccured", "(Z)V", "b", "Ljava/lang/String;", "getPreUrl", "setPreUrl", "preUrl", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g extends CommonWebViewClient {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public boolean isErrorOccured;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String preUrl;

        public g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void e(final java.lang.String r6) {
            /*
                r5 = this;
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                android.view.View r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.U5(r0)
                r1 = 0
                r0.setVisibility(r1)
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                android.view.View r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.V5(r0)
                r2 = 8
                r0.setVisibility(r2)
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                android.view.View r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.T5(r0)
                r0.setVisibility(r1)
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                android.widget.Button r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.K5(r0)
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r3 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                android.webkit.WebView r3 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.W5(r3)
                if (r3 == 0) goto L34
                boolean r3 = r3.canGoBack()
                r4 = 1
                if (r3 != r4) goto L34
                goto L35
            L34:
                r4 = r1
            L35:
                if (r4 == 0) goto L38
                goto L39
            L38:
                r1 = r2
            L39:
                r0.setVisibility(r1)
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                android.widget.Button r0 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.L5(r0)
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r1 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                Cp.A r2 = new Cp.A
                r2.<init>()
                r0.setOnClickListener(r2)
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r6 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                android.widget.Button r6 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.K5(r6)
                com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity r5 = com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.this
                Cp.B r0 = new Cp.B
                r0.<init>()
                r6.setOnClickListener(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.g.e(java.lang.String):void");
        }

        public static final void f(CommerceTalkStoreActivity commerceTalkStoreActivity, String str, View view) {
            commerceTalkStoreActivity.B7(str);
        }

        public static final void g(CommerceTalkStoreActivity commerceTalkStoreActivity, View view) {
            commerceTalkStoreActivity.c7();
        }

        public static final void h(CommerceTalkStoreActivity commerceTalkStoreActivity) {
            ProgressBar progressBar = ((com.kakao.talk.activity.g) commerceTalkStoreActivity).N;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
            ProgressBar progressBar2 = ((com.kakao.talk.activity.g) commerceTalkStoreActivity).N;
            if (progressBar2 != null) {
                progressBar2.setVisibility(8);
            }
        }

        public static final Unit i(String str, CommerceTalkStoreActivity commerceTalkStoreActivity, long j, String str2) {
            if (str.length() > 0) {
                commerceTalkStoreActivity.K6().o2(str, j, str2);
            }
            return Unit.a;
        }

        public String getBaseUrlHost() {
            return C0710j.S;
        }

        public boolean isBaseUrl(String url) {
            Intrinsics.j(url, "url");
            String host = Uri.parse(url).getHost();
            return Intrinsics.e(host, C0710j.R) || Intrinsics.e(host, C0710j.T);
        }

        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            CommerceTalkStoreActivity.this.N6().c2(url);
            if (!CommerceTalkStoreActivity.this.isNotStartedPage) {
                if (!CommerceTalkStoreActivity.this.isCheckedShoppingHeaderFlag) {
                    CommerceTalkStoreActivity.this.w6();
                }
                this.preUrl = "";
                CommerceTalkStoreActivity.this.isProgressBar = true;
                WebViewHelper.Companion.getInstance().syncCookie();
                if (((com.kakao.talk.activity.g) CommerceTalkStoreActivity.this).M == null) {
                    return;
                }
                ProgressBar progressBar = ((com.kakao.talk.activity.g) CommerceTalkStoreActivity.this).N;
                if (progressBar != null) {
                    final CommerceTalkStoreActivity commerceTalkStoreActivity = CommerceTalkStoreActivity.this;
                    progressBar.postDelayed(new Runnable() { // from class: Cp.C
                        @Override // java.lang.Runnable
                        public final void run() {
                            CommerceTalkStoreActivity.g.h(commerceTalkStoreActivity);
                        }
                    }, 500L);
                }
                CommerceTalkStoreActivity.this.g7();
                CommerceTalkStoreActivity.this.a7().setVisibility(!CommerceTalkStoreActivity.this.isAppNavigationSchemeCalled ? 0 : 8);
            }
            CommerceTalkStoreActivity.this.K7(url);
            if (this.isErrorOccured) {
                CommerceTalkStoreActivity.this.V6().setVisibility(0);
                CommerceTalkStoreActivity.this.W6().setVisibility(8);
            } else {
                CommerceTalkStoreActivity.this.U6().setVisibility(8);
            }
            WebView webView = ((com.kakao.talk.activity.g) CommerceTalkStoreActivity.this).M;
            if (webView != null) {
                CommerceTalkStoreActivity commerceTalkStoreActivity2 = CommerceTalkStoreActivity.this;
                commerceTalkStoreActivity2.I6(webView, "changeWifiConnection", commerceTalkStoreActivity2.y7());
            }
        }

        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            if (!iy0.s.J(url, this.preUrl, true)) {
                CommerceTalkStoreActivity.this.isAppNavigationSchemeCalled = false;
                this.isErrorOccured = false;
                CommerceTalkStoreActivity.this.backmessage = "";
                this.preUrl = url;
            }
            CommerceTalkStoreActivity.this.isProgressBar = true;
            CommerceTalkStoreActivity.this.K7(url);
            CommerceTalkStoreActivity.this.isNotStartedPage = false;
        }

        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            Intrinsics.j(view, "view");
            Intrinsics.j(description, "description");
            Intrinsics.j(failingUrl, "failingUrl");
            this.isErrorOccured = true;
            e(failingUrl);
        }

        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            Intrinsics.j(view, "view");
            Intrinsics.j(url, "url");
            if (iy0.s.Y(url, "app://navigation", false, 2, (Object) null)) {
                CommerceTalkStoreActivity.this.I7(url);
            }
            return null;
        }

        public boolean shouldLoadNative(String url) {
            Intrinsics.j(url, "url");
            return !com.kakao.talk.util.i.f0.matcher(url).matches();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean shouldOverrideUrlLoading(android.webkit.WebView r10, java.lang.String r11) throws kotlin.NoWhenBranchMatchedException {
            /*
                Method dump skipped, instruction units count: 352
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity.g.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
        }
    }

    /* JADX INFO: compiled from: CommonPermissionRequestLauncher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class h implements Function2<String[], E, Unit> {
        public final /* synthetic */ Context C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ String F;

        public h(Context context, String str, String str2, String str3) {
            this.C = context;
            this.D = str;
            this.E = str2;
            this.F = str3;
        }

        public final void a(String[] strArr, E e) {
            Intrinsics.j(strArr, "<unused var>");
            Intrinsics.j(e, "resultMap");
            if (e.l()) {
                WebViewHelper.Companion.getInstance().processDownload(this.C, this.D, this.E, this.F);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String[]) obj, (E) obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/commerce/ui/store/CommerceTalkStoreActivity$i", "Landroid/os/Handler;", "Landroid/os/Message;", "msg", "", "handleMessage", "(Landroid/os/Message;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i extends Handler {
        public i(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.j(msg, "msg");
            CommerceTalkStoreActivity.this.f7(msg.getData().getString("url"));
        }
    }

    /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity$observeViewModel$1", f = "CommerceTalkStoreActivity.kt", l = {210}, m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: CommerceTalkStoreActivity.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpp/a;", "event", "", "<anonymous>", "(Lpp/a;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.ui.store.CommerceTalkStoreActivity$observeViewModel$1$1", f = "CommerceTalkStoreActivity.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<InterfaceC3038a, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ CommerceTalkStoreActivity E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CommerceTalkStoreActivity commerceTalkStoreActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = commerceTalkStoreActivity;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC3038a interfaceC3038a, Continuation<? super Unit> continuation) {
                return create(interfaceC3038a, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws JSONException, NoWhenBranchMatchedException {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                InterfaceC3038a interfaceC3038a = (InterfaceC3038a) this.D;
                if (interfaceC3038a instanceof InterfaceC3038a.Pip) {
                    if (!OverlayPermissionChecker.a.a(this.E)) {
                        if (Uri.parse(((InterfaceC3038a.Pip) interfaceC3038a).getReturnUrl()).getBooleanQueryParameter("askPermission", false)) {
                            this.E.F7();
                            return Unit.a;
                        }
                        if (this.E.K6().getShouldShowOverlayPermissionAlert()) {
                            this.E.K6().w2(false);
                            this.E.F7();
                            return Unit.a;
                        }
                    }
                    C0633o c0633o = C0633o.a;
                    InterfaceC3038a.Pip pip = (InterfaceC3038a.Pip) interfaceC3038a;
                    c0633o.d(pip.getVideoUrl(), pip.getReturnUrl(), pip.getIsMute());
                    String openUrl = pip.getOpenUrl();
                    if (openUrl != null) {
                        com.kakao.talk.activity.g gVar = this.E;
                        if (c0633o.b(openUrl)) {
                            Dr.c.a(Uri.parse(openUrl), gVar, null, true, a.b.a);
                        }
                    }
                    if (pip.getCloseWebView()) {
                        this.E.K6().m2();
                    }
                } else if (interfaceC3038a instanceof InterfaceC3038a.CallPipClose) {
                    JSONObject jSONObject = new JSONObject();
                    InterfaceC3038a.CallPipClose callPipClose = (InterfaceC3038a.CallPipClose) interfaceC3038a;
                    jSONObject.put("startSec", callPipClose.getStartSec());
                    jSONObject.put("videoUrl", callPipClose.getVideoUrl());
                    WebView webView = ((com.kakao.talk.activity.g) this.E).M;
                    if (webView != null) {
                        CommerceTalkStoreActivity commerceTalkStoreActivity = this.E;
                        String schemeId = callPipClose.getSchemeId();
                        String string = jSONObject.toString();
                        Intrinsics.i(string, "toString(...)");
                        commerceTalkStoreActivity.H6(webView, schemeId, string);
                    }
                } else if (Intrinsics.e(interfaceC3038a, InterfaceC3038a.d.a)) {
                    IntentUtils.e(this.E, false, 2, (Object) null);
                    this.E.finish();
                }
                return Unit.a;
            }
        }

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommerceTalkStoreActivity.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                G<InterfaceC3038a> gH2 = CommerceTalkStoreActivity.this.K6().h2();
                a aVar = new a(CommerceTalkStoreActivity.this, null);
                this.C = 1;
                if (uy0.i.l(gH2, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class k extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m35invoke() {
            return this.C.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class l extends Lambda implements Function0<m0> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m36invoke() {
            return this.C.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class m extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ ComponentActivity D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.C = function0;
            this.D = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m37invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (L3.a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class n extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m38invoke() {
            return this.C.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class o extends Lambda implements Function0<m0> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m39invoke() {
            return this.C.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class p extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ ComponentActivity D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.C = function0;
            this.D = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m40invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (L3.a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    private final void A7(Intent intent) {
        String strP = v.p();
        Uri data = intent.getData();
        if (data == null || !Intrinsics.e(data.getHost(), "shopping")) {
            String stringExtra = intent.getStringExtra("url");
            if (stringExtra != null) {
                strP = stringExtra;
            }
        } else {
            String string = data.toString();
            Intrinsics.i(string, "toString(...)");
            if (!TextUtils.isEmpty(string)) {
                if (StringsKt__StringsKt.w0(string, "kakaotalk://shopping/store", 0, false, 6, (Object) null) >= 0) {
                    strP = iy0.s.S(string, "kakaotalk://shopping/store", v.p(), false, 4, (Object) null);
                } else if (StringsKt__StringsKt.w0(string, "kakaotalk://shopping/order", 0, false, 6, (Object) null) >= 0) {
                    strP = iy0.s.S(string, "kakaotalk://shopping/order", v.o(), false, 4, (Object) null);
                } else if (StringsKt__StringsKt.w0(string, "kakaotalk://shopping/buy", 0, false, 6, (Object) null) >= 0) {
                    strP = iy0.s.S(string, "kakaotalk://shopping/buy", v.l(), false, 4, (Object) null);
                }
            }
        }
        if (N20.c.g(strP, new String[]{C0710j.S, C0710j.T, C0710j.R, C0710j.y1, C0710j.D0})) {
            K7(strP);
            B7(strP);
        }
    }

    private final void B6() {
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new c(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B7(String url) {
        if (url == null) {
            return;
        }
        HashMap<String, String> mapQ6 = Q6();
        mapQ6.putAll(yP.d.a.f());
        if (mapQ6.isEmpty()) {
            WebView webView = ((com.kakao.talk.activity.g) this).M;
            if (webView != null) {
                webView.loadUrl(url);
                return;
            }
            return;
        }
        WebView webView2 = ((com.kakao.talk.activity.g) this).M;
        if (webView2 != null) {
            webView2.loadUrl(url, mapQ6);
        }
    }

    private final void C6() {
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new d(null), 3, (Object) null);
    }

    private final void D7() {
        bU.i.b(this, new j(null));
    }

    public static final ViewGroup E7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return (ViewGroup) commerceTalkStoreActivity.findViewById(2131366263);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void F7() {
        new AlertDialog.Builder(this).setTitle(2132023761).setMessage(getString(2132023759) + "\n\n· " + getString(2132023760)).setPositiveButton(2132017165, new DialogInterface.OnClickListener() { // from class: Cp.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                CommerceTalkStoreActivity.G7(this.C, dialogInterface, i2);
            }
        }).create().show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void G7(CommerceTalkStoreActivity commerceTalkStoreActivity, DialogInterface dialogInterface, int i2) {
        OverlayPermissionChecker.a.c(commerceTalkStoreActivity);
    }

    public static final ProtectionLayout H7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return commerceTalkStoreActivity.findViewById(2131366051);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I6(WebView webView, String eventName, String jsonPayload) {
        y0.a.c(eventName);
        webView.evaluateJavascript(iy0.l.m("\n                webview.commerce.emitEvent(\"" + eventName + "\", " + jsonPayload + ")\n        "), null);
    }

    public static final FrameLayout J6(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return (FrameLayout) commerceTalkStoreActivity.findViewById(2131363993);
    }

    public static final ImageView L7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return (ImageView) commerceTalkStoreActivity.findViewById(2131366774);
    }

    public static final View M7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return commerceTalkStoreActivity.findViewById(2131367681);
    }

    public static final View N7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return commerceTalkStoreActivity.findViewById(2131367682);
    }

    public static final View O7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return commerceTalkStoreActivity.findViewById(2131367683);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout P6() {
        Object value = this.fullScreenView.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public static final View P7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return commerceTalkStoreActivity.findViewById(2131367824);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, String> Q6() {
        HashMap<String, String> map = new HashMap<>();
        map.put("kakao_shopping_version", "1.3");
        map.put("x-shopping-store-talk-inflow", this.billingReferrer);
        map.put("x-commerce-auto-play", X6());
        map.put("x-commerce-wifi-connection", z7());
        return map;
    }

    public static final View Q7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return commerceTalkStoreActivity.findViewById(2131367827);
    }

    public static final View R7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return commerceTalkStoreActivity.findViewById(2131367837);
    }

    private final ProtectionLayout S6() {
        Object value = this.protectionLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ProtectionLayout) value;
    }

    public static final View S7(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return commerceTalkStoreActivity.findViewById(2131367838);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c7() {
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        if (webView != null) {
            webView.goBack();
        }
    }

    private final void e7() {
        WebView webView = (WebView) CollectionsKt.last(this.popupWebViews);
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            R6().removeView(webView);
            this.popupWebViews.remove(webView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g7() {
        View currentFocus;
        IBinder windowToken;
        Object systemService = getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null || !inputMethodManager.isActive() || (currentFocus = getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    private final boolean h7() {
        CommonWebChromeClient commonWebChromeClient = this.webChromeClient;
        if (commonWebChromeClient == null || !this.isVideoFullscreen) {
            return false;
        }
        if (commonWebChromeClient == null) {
            return true;
        }
        commonWebChromeClient.onHideCustomView();
        return true;
    }

    private final void i7() {
        WebViewHelper.Companion companion = WebViewHelper.Companion;
        CookieManager cookieManagerInstance = companion.getInstance().getCookieManagerInstance();
        cookieManagerInstance.setAcceptCookie(true);
        cookieManagerInstance.setAcceptThirdPartyCookies(((com.kakao.talk.activity.g) this).M, true);
        WebViewHelper companion2 = companion.getInstance();
        companion2.removeCookie(this.cookieSiteName, "ksdi");
        companion2.removeCookie(this.cookieSiteName, "kakao_shopping_version");
        companion2.removeCookie(this.cookieSiteName, "shopping_header_flag");
        J7();
        companion.getInstance().syncCookie();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void j7() {
        View viewFindViewById = findViewById(2131367357);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setText(Html.fromHtml(getString(2132018956), 0));
        }
        Y6().setOnClickListener(new View.OnClickListener() { // from class: Cp.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceTalkStoreActivity.k7(this.C, view);
            }
        });
        a7().setOnClickListener(new View.OnClickListener() { // from class: Cp.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceTalkStoreActivity.l7(this.C, view);
            }
        });
        Z6().setOnClickListener(new View.OnClickListener() { // from class: Cp.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceTalkStoreActivity.m7(this.C, view);
            }
        });
        b7().setOnClickListener(new View.OnClickListener() { // from class: Cp.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceTalkStoreActivity.n7(this.C, view);
            }
        });
        T6().setOnClickListener(new View.OnClickListener() { // from class: Cp.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommerceTalkStoreActivity.o7(this.C, view);
            }
        });
        S2.h.b(S6(), getColor(2131100724), 0, 2, null);
    }

    public static final void k7(CommerceTalkStoreActivity commerceTalkStoreActivity, View view) {
        commerceTalkStoreActivity.c7();
    }

    public static final void l7(CommerceTalkStoreActivity commerceTalkStoreActivity, View view) {
        commerceTalkStoreActivity.c7();
    }

    public static final void m7(CommerceTalkStoreActivity commerceTalkStoreActivity, View view) {
        commerceTalkStoreActivity.x6();
    }

    public static final void n7(CommerceTalkStoreActivity commerceTalkStoreActivity, View view) {
        commerceTalkStoreActivity.x6();
    }

    public static final void o7(CommerceTalkStoreActivity commerceTalkStoreActivity, View view) {
        commerceTalkStoreActivity.B7(v.p());
    }

    private final void p7() {
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        if (webView != null) {
            webView.setScrollBarStyle(33554432);
        }
        WebView webView2 = ((com.kakao.talk.activity.g) this).M;
        if (webView2 != null) {
            s7(webView2);
        }
        WebView webView3 = ((com.kakao.talk.activity.g) this).M;
        if (webView3 != null) {
            webView3.addJavascriptInterface(new StoreScriptInterface(), "kakaoTalk");
        }
        CustomWebView customWebView = ((com.kakao.talk.activity.g) this).M;
        CustomWebView customWebView2 = customWebView instanceof CustomWebView ? customWebView : null;
        if (customWebView2 != null) {
            customWebView2.addAppCacheSupport();
        }
        WebView webView4 = ((com.kakao.talk.activity.g) this).M;
        if (webView4 != null) {
            webView4.setOnTouchListener(new View.OnTouchListener() { // from class: Cp.q
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return CommerceTalkStoreActivity.q7(view, motionEvent);
                }
            });
        }
        WebView webView5 = ((com.kakao.talk.activity.g) this).M;
        if (webView5 != null) {
            webView5.setWebViewClient(G6());
        }
        WebChromeClient webChromeClientF6 = F6();
        this.webChromeClient = webChromeClientF6;
        WebView webView6 = ((com.kakao.talk.activity.g) this).M;
        if (webView6 != null) {
            webView6.setWebChromeClient(webChromeClientF6);
        }
        WebView webView7 = ((com.kakao.talk.activity.g) this).M;
        if (webView7 != null) {
            webView7.setDownloadListener(new DownloadListener() { // from class: Cp.r
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    CommerceTalkStoreActivity.r7(this.C, str, str2, str3, str4, j2);
                }
            });
        }
    }

    public static final boolean q7(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if ((action != 0 && action != 1) || view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    public static final void r7(CommerceTalkStoreActivity commerceTalkStoreActivity, String str, String str2, String str3, String str4, long j2) {
        Context context;
        WebView webView = ((com.kakao.talk.activity.g) commerceTalkStoreActivity).M;
        if (webView == null || (context = webView.getContext()) == null) {
            return;
        }
        cT.l.n(commerceTalkStoreActivity.c5(), (C2.c) null, new h(context, str, str3, str4), 1, (Object) null);
    }

    public static final Button u6(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return (Button) commerceTalkStoreActivity.findViewById(2131362410);
    }

    public static final Button v6(CommerceTalkStoreActivity commerceTalkStoreActivity) {
        return (Button) commerceTalkStoreActivity.findViewById(2131362411);
    }

    public static final Unit y6(CommerceTalkStoreActivity commerceTalkStoreActivity, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "dialog");
        dialog.dismiss();
        commerceTalkStoreActivity.finish();
        return Unit.a;
    }

    public static final Unit z6(Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "dialog");
        dialog.cancel();
        return Unit.a;
    }

    public final void A6() {
        if (this.popupWebViews.isEmpty()) {
            return;
        }
        WebView webView = (WebView) CollectionsKt.last(this.popupWebViews);
        R6().removeView(webView);
        webView.destroy();
        List<WebView> list = this.popupWebViews;
        list.remove(CollectionsKt.getLastIndex(list));
    }

    public L0 C4(View contentView, L0 insets) {
        Intrinsics.j(contentView, "contentView");
        Intrinsics.j(insets, "insets");
        G2.b bVarA = S2.L0.a(insets);
        R6().setPadding(bVarA.a, bVarA.b, bVarA.c, bVarA.d);
        L0 l0 = L0.b;
        Intrinsics.i(l0, "with(...)");
        return l0;
    }

    public final boolean C7(String url) {
        if (url == null) {
            return false;
        }
        return Pattern.compile("\\b(?:(?:http|https)://)?" + iy0.s.S(C0710j.R, ".", "\\.", false, 4, (Object) null) + "/shopping-front/\\S*(?:\\b|\\b/|$)", 10).matcher(url).matches();
    }

    public final WebView D6() {
        Context context = R6().getContext();
        Intrinsics.i(context, "getContext(...)");
        CustomWebView customWebView = new CustomWebView(context, "TALKSTORE");
        customWebView.setWebViewClient(new e());
        customWebView.setWebChromeClient(F6());
        return customWebView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E6() {
        Context applicationContext = getApplicationContext();
        Intrinsics.i(applicationContext, "getApplicationContext(...)");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("kakaotalk://shopping/store"));
        String string = getString(2132026357);
        Intrinsics.i(string, "getString(...)");
        jm.e.h(applicationContext, intent, "store", string, new jm.c(2131235933));
    }

    public final CommonWebChromeClient F6() {
        return new f(((com.kakao.talk.activity.g) this).N);
    }

    public final WebViewClient G6() {
        return new g();
    }

    public final void H6(WebView webView, String schemeId, String jsonPayload) {
        y0.a.c(schemeId);
        webView.evaluateJavascript(iy0.l.m("\n                webview.commerce.callback(\"" + schemeId + "\", " + jsonPayload + ")\n            "), null);
    }

    public final void I7(String url) {
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putString("url", url);
        message.setData(bundle);
        this.navigationHandler.sendMessage(message);
    }

    public final void J7() {
        CookieManager cookieManagerInstance = WebViewHelper.Companion.getInstance().getCookieManagerInstance();
        String str = this.cookieSiteName;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str2 = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{"kakao_shopping_version", "1.3"}, 2));
        Intrinsics.i(str2, "format(...)");
        cookieManagerInstance.setCookie(str, str2);
    }

    public final C3040c K6() {
        return (C3040c) this.baseCommerceViewModel.getValue();
    }

    public final void K7(String url) {
        if (w7(url) || u7(url)) {
            if (C7(url)) {
                V6().setVisibility(8);
                W6().setVisibility(8);
                return;
            } else {
                V6().setVisibility(8);
                W6().setVisibility(0);
                return;
            }
        }
        if (x7(url) || v7(url) || t7(url)) {
            W6().setVisibility(8);
            V6().setVisibility(8);
        } else {
            V6().setVisibility(0);
            W6().setVisibility(8);
        }
    }

    public final Button L6() {
        Object value = this.btnErrorBack.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (Button) value;
    }

    public final Button M6() {
        Object value = this.btnErrorRefresh.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (Button) value;
    }

    public final C3293b N6() {
        return (C3293b) this.commerceLiveViewModel.getValue();
    }

    public final String O6(String siteName, String CookieName) {
        String cookie = CookieManager.getInstance().getCookie(siteName);
        if (cookie == null) {
            return null;
        }
        for (String str : (String[]) new Regex(";").o(cookie, 0).toArray(new String[0])) {
            if (StringsKt__StringsKt.f0(str, CookieName, false, 2, (Object) null)) {
                return ((String[]) new Regex("=").o(str, 0).toArray(new String[0]))[1];
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Q4() {
        H.a aVar = H.e;
        r.a(this, aVar.c(getColor(2131100724)), H.a.b(aVar, 0, 0, (Function1) null, 4, (Object) null));
        getWindow().setNavigationBarContrastEnforced(false);
    }

    public final ViewGroup R6() {
        Object value = this.parentView.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ImageView T6() {
        Object value = this.storeLogoView.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ImageView) value;
    }

    public final View U6() {
        Object value = this.vgErrorLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    public final View V6() {
        Object value = this.vgNaviLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    public final View W6() {
        Object value = this.vgOverlapNaviLayout.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final String X6() throws NoWhenBranchMatchedException {
        int i2 = b.a[RL.m.Companion.a(Integer.valueOf(HU.f.a.R1())).ordinal()];
        if (i2 == 1) {
            return "none";
        }
        if (i2 == 2) {
            return "wifi";
        }
        if (i2 == 3) {
            return "always";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final View Y6() {
        Object value = this.webViewNaviBackButton.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    public final View Z6() {
        Object value = this.webViewNaviCloseButton.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    public int a5() {
        return 2131561692;
    }

    public final View a7() {
        Object value = this.webViewOverlapNaviBackButton.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    public final View b7() {
        Object value = this.webViewOverlapNaviCloseButton.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (View) value;
    }

    public boolean d5() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d7() {
        if (!TextUtils.isEmpty(this.backmessage)) {
            b.a aVarD = b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, this, null, 2, null);
            aVarD.F(this.backmessage);
            b.a.U(aVarD, 2132017165, null, 2, null);
            aVarD.k0();
            return;
        }
        if (h7()) {
            return;
        }
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        if (webView == null || !webView.canGoBack()) {
            x6();
        } else {
            c7();
        }
    }

    public final void f7(String url) {
        Uri uri;
        if (url == null || (uri = Uri.parse(url)) == null) {
            return;
        }
        this.isAppNavigationSchemeCalled = true;
        a7().setVisibility(Intrinsics.e(uri.getQueryParameter("backenabled"), "true") ? 0 : 8);
        String queryParameter = uri.getQueryParameter("backmessage");
        if (queryParameter != null) {
            this.backmessage = queryParameter;
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        WebView webView;
        String url;
        if (requestCode != 1) {
            super/*com.kakao.talk.activity.d*/.onActivityResult(requestCode, resultCode, data);
            return;
        }
        if (resultCode == -1) {
            boolean booleanExtra = false;
            if (data != null && data.hasExtra("isItemStoreSucceedSnapShot")) {
                booleanExtra = data.getBooleanExtra("isItemStoreSucceedSnapShot", false);
            }
            if (!booleanExtra || (webView = ((com.kakao.talk.activity.g) this).M) == null || (url = webView.getUrl()) == null) {
                return;
            }
            B7(url);
        }
    }

    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        if (this.popupWebViews.isEmpty()) {
            d7();
        } else {
            e7();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if ((getIntent().getFlags() & 1048576) == 1048576) {
            IntentUtils.e(this, false, 2, (Object) null);
            finish();
            return;
        }
        D7();
        j7();
        i7();
        p7();
        C6();
        B6();
        String stringExtra = getIntent().getStringExtra("BillingReferer");
        if (stringExtra != null && !StringsKt__StringsKt.z0(stringExtra)) {
            this.billingReferrer = stringExtra;
        }
        Intent intent = getIntent();
        Intrinsics.i(intent, "getIntent(...)");
        A7(intent);
    }

    public void onDestroy() {
        super.onDestroy();
        WebViewHelper companion = WebViewHelper.Companion.getInstance();
        companion.removeCookie(this.cookieSiteName, "ksdi");
        companion.removeCookie(this.cookieSiteName, "shopping_ref");
        companion.removeCookie(this.cookieSiteName, "kakao_shopping_version");
        this.chromeFileChooser.r();
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        if (webView != null) {
            webView.clearFocus();
        }
    }

    @tA0.l(threadMode = ThreadMode.MAIN)
    public final void onEvent(L event) {
        WebView webView;
        Intrinsics.j(event, "event");
        if (getLifecycle().d() == s.b.RESUMED && event.getType() == 4 && (webView = ((com.kakao.talk.activity.g) this).M) != null) {
            I6(webView, "changeWifiConnection", y7());
        }
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super/*com.kakao.talk.activity.d*/.onNewIntent(intent);
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        if (webView != null) {
            webView.clearHistory();
        }
        A7(intent);
    }

    public void onPause() {
        CommonWebChromeClient commonWebChromeClient;
        super/*com.kakao.talk.activity.d*/.onPause();
        if (this.isVideoFullscreen && (commonWebChromeClient = this.webChromeClient) != null) {
            commonWebChromeClient.onHideCustomView();
        }
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        if (webView != null) {
            webView.onPause();
        }
    }

    public void onRestart() {
        super/*com.kakao.talk.activity.d*/.onRestart();
        C3293b c3293bN6 = N6();
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        c3293bN6.c2(webView != null ? webView.getUrl() : null);
    }

    public void onResume() {
        super/*com.kakao.talk.activity.d*/.onResume();
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        if (webView != null) {
            webView.onResume();
        }
    }

    public void onStart() {
        super/*com.kakao.talk.activity.d*/.onStart();
        String strO6 = O6(this.cookieSiteName, "kakao_shopping_version");
        if (strO6 == null || strO6.length() == 0) {
            J7();
        }
        if (!this.isFirstOnStart) {
            if (this.shoppingRef == null) {
                WebViewHelper.Companion.getInstance().removeCookie(this.cookieSiteName, "shopping_ref");
            } else {
                CookieManager cookieManagerInstance = WebViewHelper.Companion.getInstance().getCookieManagerInstance();
                String str = this.cookieSiteName;
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String str2 = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{"shopping_ref", this.shoppingRef}, 2));
                Intrinsics.i(str2, "format(...)");
                cookieManagerInstance.setCookie(str, str2);
            }
        }
        this.isFirstOnStart = false;
    }

    public void onStop() {
        super/*com.kakao.talk.activity.d*/.onStop();
        this.shoppingRef = O6(this.cookieSiteName, "shopping_ref");
    }

    public final void s7(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setSupportMultipleWindows(true);
        settings.setCacheMode(2);
        settings.setTextZoom(100);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setMixedContentMode(0);
        WebViewHelper companion = WebViewHelper.Companion.getInstance();
        Intrinsics.g(settings);
        companion.setMixedContentModeToAlwaysAllow(settings);
    }

    public final boolean t7(String url) {
        Uri uri;
        String host = (url == null || (uri = Uri.parse(url)) == null) ? null : uri.getHost();
        return Intrinsics.e(host, C0710j.G) || Intrinsics.e(host, C0710j.C);
    }

    public final boolean u7(String url) {
        Uri uri;
        return Intrinsics.e(C0710j.R, (url == null || (uri = Uri.parse(url)) == null) ? null : uri.getHost());
    }

    public final boolean v7(String url) {
        Uri uri;
        return Intrinsics.e(C0710j.D0, (url == null || (uri = Uri.parse(url)) == null) ? null : uri.getHost());
    }

    public final void w6() {
        this.isShoppingHeaderFlag = iy0.s.J(O6(this.cookieSiteName, "shopping_header_flag"), "TRUE", true);
        this.isCheckedShoppingHeaderFlag = true;
    }

    public final boolean w7(String url) {
        Uri uri;
        return Intrinsics.e(C0710j.T, (url == null || (uri = Uri.parse(url)) == null) ? null : uri.getHost());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x6() {
        WebView webView = ((com.kakao.talk.activity.g) this).M;
        if (webView == null || !webView.canGoBack()) {
            finish();
            return;
        }
        Pair pairA = Intrinsics.e(r50.h.a.a(), Locale.KOREAN.getLanguage()) ? TuplesKt.a(2132025528, 2132025093) : TuplesKt.a(2132017165, 2132017156);
        b.a aVarD = b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, this, null, 2, null);
        aVarD.E(2132021178);
        aVarD.v(false);
        aVarD.S(((Number) pairA.g()).intValue(), new Function2() { // from class: Cp.l
            public final Object invoke(Object obj, Object obj2) {
                return CommerceTalkStoreActivity.y6(this.C, (Dialog) obj, obj2);
            }
        });
        aVarD.G(((Number) pairA.h()).intValue(), new Function2() { // from class: Cp.p
            public final Object invoke(Object obj, Object obj2) {
                return CommerceTalkStoreActivity.z6((Dialog) obj, obj2);
            }
        });
        aVarD.k0();
    }

    public final boolean x7(String url) {
        Uri uri;
        return Intrinsics.e(C0710j.S, (url == null || (uri = Uri.parse(url)) == null) ? null : uri.getHost());
    }

    public final String y7() {
        return "{\"connection\": " + z7() + "}";
    }

    public final String z7() {
        String strD = Sz0.d.d(h50.b.a.i());
        Intrinsics.i(strD, "toStringTrueFalse(...)");
        return strD;
    }
}
