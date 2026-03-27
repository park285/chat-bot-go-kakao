package ry0;

import Dr.a;
import Sz0.t;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import cT.E;
import com.kakao.talk.activity.chatroom.picker.ChatRoomPickerActivity;
import com.kakao.talk.activity.chatroom.picker.ChatRoomPickerType;
import com.kakao.talk.activity.friend.picker.CommerceTabPickerActivity;
import com.kakao.talk.activity.friend.picker.model.PickerTitle;
import com.kakao.talk.activity.g;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.picker.friend.CommerceChatType;
import com.kakao.talk.util.IntentUtils;
import com.kakao.talk.widget.CommonWebChromeClient;
import com.kakao.talk.widget.CommonWebViewClient;
import com.kakao.talk.widget.CustomWebView;
import com.kakao.talk.widget.webview.WebViewHelper;
import com.kakao.tv.sis.utils.OverlayPermissionChecker;
import eA.C1938i;
import iy0.l;
import java.util.List;
import jp.C2844b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.a;
import q.c;
import r.k;
import ry0.AbstractC3052o;
import ry0.C0623f;
import ry0.C0633o;
import ry0.C0989d;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.InterfaceC3038a;
import uy0.G;
import uy0.i;

/* JADX INFO: renamed from: pp.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseCommerceWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 g2\u00020\u0001:\u0001hB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J!\u0010\u000f\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0014¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0004H\u0014¢\u0006\u0004\b#\u0010\u0003J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0004H\u0017¢\u0006\u0004\b%\u0010\u0003J)\u0010*\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b*\u0010+J-\u00100\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\r2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u00103J-\u00107\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\r2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b042\u0006\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020=8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR$\u0010H\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010 R\u0014\u0010J\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bI\u0010DR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020(0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020(0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010MR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020(0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010MR\u0016\u0010V\u001a\u0004\u0018\u00010S8&X¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0016\u0010Z\u001a\u0004\u0018\u00010W8&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0016\u0010^\u001a\u0004\u0018\u00010[8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0016\u0010`\u001a\u0004\u0018\u00010[8&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010]R\u0016\u0010d\u001a\u0004\u0018\u00010a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010\t¨\u0006i"}, d2 = {"Lpp/o;", "Lcom/kakao/talk/activity/g;", "<init>", "()V", "", "O5", "T5", "", "H5", "()Z", "V5", "", "receiver_info", "", "count", "R5", "(Ljava/lang/String;I)Z", "U5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/webkit/WebView;", "webView", "P5", "(Landroid/webkit/WebView;)V", "I5", "L5", "Z5", "S5", "agentString", "Y5", "(Ljava/lang/String;)V", "onPause", "onResume", "onDestroy", "z5", "onBackPressed", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onPermissionsGranted", "(I)V", "", "deniedPermissions", "isPermanentlyDenied", "onPermissionsDenied", "(ILjava/util/List;Z)V", "LeA/i;", "event", "onEvent", "(LeA/i;)V", "Lpp/c;", "R", "Lkotlin/Lazy;", "A5", "()Lpp/c;", "baseCommerceViewModel", "S", "Ljava/lang/String;", "E5", "()Ljava/lang/String;", "X5", "startUrl", "T", "SCHEME_ID", "Lq/c;", "U", "Lq/c;", "commerceChatRoomPickerResultLauncher", "V", "commerceFriendPickerResultLauncher", "W", "commerceTabPickerResultLauncher", "Lpp/e;", "F5", "()Lpp/e;", "webChromeClient", "Lpp/u;", "G5", "()Lpp/u;", "webViewClient", "Landroid/view/ViewGroup;", "B5", "()Landroid/view/ViewGroup;", "commerceCommonErrorRefreshView", "C5", "commerceCommonNativeHeaderView", "Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "D5", "()Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "commerceWebView", "d5", "isUseBaseLayout", "X", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC3052o extends g {
    public static final int Y = 8;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public String startUrl;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Lazy baseCommerceViewModel = new k0(Reflection.c(C3040c.class), new e(this), new d(this), new f(null, this));

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final String SCHEME_ID = "SCHEME_ID";

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final c<Intent> commerceChatRoomPickerResultLauncher = registerForActivityResult(new k(), new a() { // from class: pp.j
        public final void a(Object obj) {
            AbstractC3052o.w5(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final c<Intent> commerceFriendPickerResultLauncher = registerForActivityResult(new k(), new a() { // from class: pp.k
        public final void a(Object obj) {
            AbstractC3052o.x5(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final c<Intent> commerceTabPickerResultLauncher = registerForActivityResult(new k(), new a() { // from class: pp.l
        public final void a(Object obj) {
            AbstractC3052o.y5(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: pp.o$b */
    /* JADX INFO: compiled from: CommonPermissionRequestLauncher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function2<String[], E, Unit> {
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ String F;

        public b(String str, String str2, String str3) {
            this.D = str;
            this.E = str2;
            this.F = str3;
        }

        public final void a(String[] strArr, E e) {
            Intrinsics.j(strArr, "<unused var>");
            Intrinsics.j(e, "resultMap");
            if (e.l()) {
                WebViewHelper.Companion.getInstance().processDownload(AbstractC3052o.this, this.D, this.E, this.F);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String[]) obj, (E) obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: pp.o$c, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: BaseCommerceWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.base.BaseCommerceWebViewActivity$observeViewModel$1", f = "BaseCommerceWebViewActivity.kt", l = {258}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: renamed from: pp.o$c$a */
        /* JADX INFO: compiled from: BaseCommerceWebViewActivity.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpp/a;", "event", "", "<anonymous>", "(Lpp/a;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.base.BaseCommerceWebViewActivity$observeViewModel$1$1", f = "BaseCommerceWebViewActivity.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<InterfaceC3038a, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ AbstractC3052o E;

            /* JADX INFO: renamed from: pp.o$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BaseCommerceWebViewActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0462a implements Function1<Uri, Unit> {
                public final /* synthetic */ Intent C;
                public final /* synthetic */ AbstractC3052o D;
                public final /* synthetic */ String E;
                public final /* synthetic */ AlertDialog F;
                public final /* synthetic */ InterfaceC3038a G;

                public C0462a(Intent intent, AbstractC3052o abstractC3052o, String str, AlertDialog alertDialog, InterfaceC3038a interfaceC3038a) {
                    this.C = intent;
                    this.D = abstractC3052o;
                    this.E = str;
                    this.F = alertDialog;
                    this.G = interfaceC3038a;
                }

                public final void a(Uri uri) {
                    Intrinsics.j(uri, "imageUri");
                    Intent intent = this.C;
                    InterfaceC3038a interfaceC3038a = this.G;
                    intent.putExtra("interactive_asset_uri", uri);
                    InterfaceC3038a.InstagramShare instagramShare = (InterfaceC3038a.InstagramShare) interfaceC3038a;
                    String topColor = instagramShare.getTopColor();
                    if (topColor != null) {
                        intent.putExtra("top_background_color", "#" + topColor);
                    }
                    String bottomColor = instagramShare.getBottomColor();
                    if (bottomColor != null) {
                        intent.putExtra("bottom_background_color", "#" + bottomColor);
                    }
                    this.D.grantUriPermission(this.E, uri, 1);
                    if (this.D.getPackageManager().resolveActivity(this.C, 0) != null) {
                        this.D.startActivity(this.C);
                    } else {
                        this.F.show();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Uri) obj);
                    return Unit.a;
                }
            }

            /* JADX INFO: renamed from: pp.o$c$a$b */
            /* JADX INFO: compiled from: BaseCommerceWebViewActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class b {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[CommerceChatType.values().length];
                    try {
                        iArr[CommerceChatType.NONE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CommerceChatType.OPEN.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CommerceChatType.NORMAL.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    a = iArr;
                }
            }

            /* JADX INFO: renamed from: pp.o$c$a$c */
            /* JADX INFO: compiled from: CommonPermissionRequestLauncher.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class c implements Function2<String[], E, Unit> {
                public final /* synthetic */ InterfaceC3038a C;
                public final /* synthetic */ AbstractC3052o D;

                public c(InterfaceC3038a interfaceC3038a, AbstractC3052o abstractC3052o) {
                    this.C = interfaceC3038a;
                    this.D = abstractC3052o;
                }

                public final void a(String[] strArr, E e) {
                    Intrinsics.j(strArr, "<unused var>");
                    Intrinsics.j(e, "resultMap");
                    if (e.l()) {
                        C0623f.d(C0623f.a, ((InterfaceC3038a.DownloadMedia) this.C).getType(), this.D.D5(), ((InterfaceC3038a.DownloadMedia) this.C).getSchemeId(), ((InterfaceC3038a.DownloadMedia) this.C).getDownloadUrl(), ((InterfaceC3038a.DownloadMedia) this.C).getShowToast(), null, null, 96, null);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((String[]) obj, (E) obj2);
                    return Unit.a;
                }
            }

            /* JADX INFO: renamed from: pp.o$c$a$d */
            /* JADX INFO: compiled from: CommonPermissionRequestLauncher.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class d implements Function2<String[], E, Unit> {
                public final /* synthetic */ AbstractC3052o C;
                public final /* synthetic */ InterfaceC3038a D;
                public final /* synthetic */ Intent E;
                public final /* synthetic */ String F;
                public final /* synthetic */ AlertDialog G;

                public d(AbstractC3052o abstractC3052o, InterfaceC3038a interfaceC3038a, Intent intent, String str, AlertDialog alertDialog) {
                    this.C = abstractC3052o;
                    this.D = interfaceC3038a;
                    this.E = intent;
                    this.F = str;
                    this.G = alertDialog;
                }

                public final void a(String[] strArr, E e) {
                    Intrinsics.j(strArr, "<unused var>");
                    Intrinsics.j(e, "resultMap");
                    if (e.l()) {
                        C0623f.d(C0623f.a, InterfaceC3038a.DownloadMedia.EnumC0459a.IMAGE, this.C.D5(), null, ((InterfaceC3038a.InstagramShare) this.D).getStickerImage(), false, new C0462a(this.E, this.C, this.F, this.G, this.D), null, 64, null);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    a((String[]) obj, (E) obj2);
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC3052o abstractC3052o, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = abstractC3052o;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static final void j(AbstractC3052o abstractC3052o, String str, DialogInterface dialogInterface, int i) {
                abstractC3052o.startActivity(IntentUtils.f.a.d(IntentUtils.f.a, abstractC3052o, str, 0, 4, (Object) null));
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC3038a interfaceC3038a, Continuation<? super Unit> continuation) {
                return create(interfaceC3038a, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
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
            public final Object invokeSuspend(Object obj) throws JSONException, NoWhenBranchMatchedException {
                Intent intentG;
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                InterfaceC3038a interfaceC3038a = (InterfaceC3038a) this.D;
                if (Intrinsics.e(interfaceC3038a, InterfaceC3038a.d.a)) {
                    this.E.z5();
                } else if (interfaceC3038a instanceof InterfaceC3038a.LoadCommerceAuthUrl) {
                    CustomWebView customWebViewD5 = this.E.D5();
                    if (customWebViewD5 != null) {
                        C0623f.a.i(customWebViewD5, ((InterfaceC3038a.LoadCommerceAuthUrl) interfaceC3038a).getUrl());
                    }
                } else if (Intrinsics.e(interfaceC3038a, InterfaceC3038a.m.a)) {
                    CustomWebView customWebViewD52 = this.E.D5();
                    if (customWebViewD52 != null) {
                        customWebViewD52.clearFocus();
                    }
                } else if (Intrinsics.e(interfaceC3038a, InterfaceC3038a.l.a)) {
                    com.kakao.talk.activity.a.a.o(this.E, 100);
                } else {
                    if (interfaceC3038a instanceof InterfaceC3038a.SetWebViewAsVisible) {
                        CustomWebView customWebViewD53 = this.E.D5();
                        if (customWebViewD53 != null) {
                            customWebViewD53.setVisibility(((InterfaceC3038a.SetWebViewAsVisible) interfaceC3038a).getShouldVisible() ? 0 : 8);
                        }
                    } else if (interfaceC3038a instanceof InterfaceC3038a.StartCommerceChatRoomPicker) {
                        ChatRoomPickerActivity.a aVar = ChatRoomPickerActivity.O;
                        g gVar = this.E;
                        Bundle bundle = new Bundle();
                        InterfaceC3038a.StartCommerceChatRoomPicker startCommerceChatRoomPicker = (InterfaceC3038a.StartCommerceChatRoomPicker) interfaceC3038a;
                        bundle.putString(this.E.SCHEME_ID, startCommerceChatRoomPicker.getSchemeId());
                        bundle.putParcelable("chat_room_picker_type", ChatRoomPickerType.SingleSelect.Commerce.D);
                        bundle.putParcelable("commerce_picker_type", startCommerceChatRoomPicker.getParams().getType());
                        bundle.putParcelable("commerce_filter", startCommerceChatRoomPicker.getParams().getFilter());
                        PickerTitle title = startCommerceChatRoomPicker.getParams().getTitle();
                        if (title != null) {
                            bundle.putParcelable("title", title);
                        }
                        Integer min = startCommerceChatRoomPicker.getParams().getMin();
                        if (min != null) {
                            bundle.putInt("min_member_count", min.intValue());
                        }
                        Unit unit = Unit.a;
                        this.E.commerceChatRoomPickerResultLauncher.b(aVar.a(gVar, bundle));
                    } else if (interfaceC3038a instanceof InterfaceC3038a.StartCommerceTabPicker) {
                        InterfaceC3038a.StartCommerceTabPicker startCommerceTabPicker = (InterfaceC3038a.StartCommerceTabPicker) interfaceC3038a;
                        this.E.commerceTabPickerResultLauncher.b(CommerceTabPickerActivity.V.a(this.E, startCommerceTabPicker.getSchemeId(), startCommerceTabPicker.getTab(), startCommerceTabPicker.getTitle(), startCommerceTabPicker.getFocus(), startCommerceTabPicker.getFriendPickerParams().getMax(), startCommerceTabPicker.getFriendPickerParams().getIsShowMe(), startCommerceTabPicker.getChatRoomPickerParams().getType(), startCommerceTabPicker.getChatRoomPickerParams().getFilter(), startCommerceTabPicker.getChatRoomPickerParams().getMin()));
                    } else if (interfaceC3038a instanceof InterfaceC3038a.CallBackNoNativeHeaderHost) {
                        BaseCommerceWebView baseCommerceWebViewD5 = this.E.D5();
                        if (baseCommerceWebViewD5 != null) {
                            baseCommerceWebViewD5.b(((InterfaceC3038a.CallBackNoNativeHeaderHost) interfaceC3038a).getSchemeId(), l.m("\n                            [\n                                " + this.E.A5().e2() + "\n                            ]\n                            "));
                        }
                    } else if (interfaceC3038a instanceof InterfaceC3038a.DownloadMedia) {
                        cT.l.n(this.E.c5(), (C2.c) null, new c(interfaceC3038a, this.E), 1, (Object) null);
                    } else if (interfaceC3038a instanceof InterfaceC3038a.FriendPicker) {
                        InterfaceC3038a.FriendPicker friendPicker = (InterfaceC3038a.FriendPicker) interfaceC3038a;
                        int i = b.a[friendPicker.getParams().getChatType().ordinal()];
                        if (i == 1) {
                            intentG = com.kakao.talk.activity.friend.picker.d.a.g(this.E, friendPicker.getParams().getMax(), friendPicker.getParams().getReceivers(), friendPicker.getSchemeId(), friendPicker.getParams().getIsShowMe(), friendPicker.getParams().getTitle());
                        } else if (i == 2) {
                            intentG = com.kakao.talk.activity.friend.picker.d.a.i(this.E, friendPicker.getParams().getMax(), friendPicker.getParams().getReceivers(), friendPicker.getParams().getChatId(), friendPicker.getSchemeId(), friendPicker.getParams().getTitle());
                        } else {
                            if (i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            intentG = com.kakao.talk.activity.friend.picker.d.a.h(this.E, friendPicker.getParams().getMax(), friendPicker.getParams().getReceivers(), friendPicker.getParams().getChatId(), friendPicker.getSchemeId(), friendPicker.getParams().getTitle());
                        }
                        this.E.commerceFriendPickerResultLauncher.b(intentG);
                    } else if (interfaceC3038a instanceof InterfaceC3038a.InstagramShare) {
                        Intent intent = new Intent("com.instagram.share.ADD_TO_STORY");
                        intent.setFlags(1);
                        intent.setType("image/*");
                        intent.putExtra("source_application", "750289408385555");
                        AlertDialog.Builder negativeButton = new AlertDialog.Builder(this.E).setMessage(2132018641).setNegativeButton(2132017156, (DialogInterface.OnClickListener) null);
                        final AbstractC3052o abstractC3052o = this.E;
                        final String str = "com.instagram.android";
                        AlertDialog alertDialogCreate = negativeButton.setPositiveButton(2132018642, new DialogInterface.OnClickListener() { // from class: pp.p
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i2) {
                                AbstractC3052o.M.a.j(abstractC3052o, str, dialogInterface, i2);
                            }
                        }).create();
                        if (this.E.getPackageManager().resolveActivity(intent, 0) == null) {
                            alertDialogCreate.show();
                        } else {
                            cT.l.n(this.E.c5(), (C2.c) null, new d(this.E, interfaceC3038a, intent, "com.instagram.android", alertDialogCreate), 1, (Object) null);
                        }
                    } else if (interfaceC3038a instanceof InterfaceC3038a.Pip) {
                        if (!OverlayPermissionChecker.a.a(this.E)) {
                            if (Uri.parse(((InterfaceC3038a.Pip) interfaceC3038a).getReturnUrl()).getBooleanQueryParameter("askPermission", false)) {
                                this.E.V5();
                                return Unit.a;
                            }
                            if (this.E.A5().getShouldShowOverlayPermissionAlert()) {
                                this.E.A5().w2(false);
                                this.E.V5();
                                return Unit.a;
                            }
                        }
                        C0633o c0633o = C0633o.a;
                        InterfaceC3038a.Pip pip = (InterfaceC3038a.Pip) interfaceC3038a;
                        c0633o.d(pip.getVideoUrl(), pip.getReturnUrl(), pip.getIsMute());
                        String openUrl = pip.getOpenUrl();
                        if (openUrl != null) {
                            g gVar2 = this.E;
                            if (c0633o.b(openUrl)) {
                                Dr.c.a(Uri.parse(openUrl), gVar2, null, true, a.b.a);
                            }
                        }
                        if (pip.getCloseWebView()) {
                            this.E.A5().m2();
                        }
                    } else {
                        if (!(interfaceC3038a instanceof InterfaceC3038a.CallPipClose)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        JSONObject jSONObject = new JSONObject();
                        InterfaceC3038a.CallPipClose callPipClose = (InterfaceC3038a.CallPipClose) interfaceC3038a;
                        jSONObject.put("startSec", callPipClose.getStartSec());
                        jSONObject.put("videoUrl", callPipClose.getVideoUrl());
                        BaseCommerceWebView baseCommerceWebViewD52 = this.E.D5();
                        if (baseCommerceWebViewD52 != null) {
                            String schemeId = callPipClose.getSchemeId();
                            String string = jSONObject.toString();
                            Intrinsics.i(string, "toString(...)");
                            baseCommerceWebViewD52.b(schemeId, string);
                        }
                    }
                }
                return Unit.a;
            }
        }

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC3052o.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                G<InterfaceC3038a> gH2 = AbstractC3052o.this.A5().h2();
                a aVar = new a(AbstractC3052o.this, null);
                this.C = 1;
                if (i.l(gH2, aVar, this) == objF) {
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

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: pp.o$d */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/l0$c;", "invoke", "()Landroidx/lifecycle/l0$c;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class d extends Lambda implements Function0<l0.c> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final l0.c m59invoke() {
            return this.C.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: pp.o$e */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class e extends Lambda implements Function0<m0> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m60invoke() {
            return this.C.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: pp.o$f */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class f extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ ComponentActivity D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.C = function0;
            this.D = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m61invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (L3.a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    private final boolean H5() {
        C3042e c3042eF5 = F5();
        if (c3042eF5 == null || !c3042eF5.getIsVideoFullscreen()) {
            return false;
        }
        C3042e c3042eF52 = F5();
        if (c3042eF52 != null) {
            c3042eF52.onHideCustomView();
        }
        return true;
    }

    public static final void J5(AbstractC3052o abstractC3052o, View view) {
        abstractC3052o.A5().v2(true);
        abstractC3052o.S5();
    }

    public static final void K5(AbstractC3052o abstractC3052o, View view) {
        abstractC3052o.finish();
    }

    public static final void M5(AbstractC3052o abstractC3052o, View view) {
        abstractC3052o.finish();
    }

    public static final void N5(AbstractC3052o abstractC3052o, View view) {
        abstractC3052o.Z5();
    }

    private final void O5() {
        I5();
        L5();
    }

    public static final void Q5(AbstractC3052o abstractC3052o, String str, String str2, String str3, String str4, long j) {
        cT.l.n(abstractC3052o.c5(), (C2.c) null, abstractC3052o.new b(str, str3, str4), 1, (Object) null);
    }

    private final void T5() {
        bU.i.b(this, new M(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void W5(AbstractC3052o abstractC3052o, DialogInterface dialogInterface, int i) {
        OverlayPermissionChecker.a.c(abstractC3052o);
    }

    public static final void w5(AbstractC3052o abstractC3052o, ActivityResult activityResult) {
        String stringExtra;
        String strW1;
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            long longExtra = intentA != null ? intentA.getLongExtra("result_id", -1L) : 0L;
            C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(longExtra);
            Intent intentA2 = activityResult.a();
            String str = "";
            if (intentA2 == null || (stringExtra = intentA2.getStringExtra(abstractC3052o.SCHEME_ID)) == null) {
                stringExtra = "";
            }
            int iS = c2730tD0 != null ? c2730tD0.S() : 0;
            if (c2730tD0 != null && (strW1 = c2730tD0.w1()) != null) {
                str = strW1;
            }
            String str2 = C2844b.p(c2730tD0 != null ? c2730tD0.y1() : null) ? "OpenChat" : "Normal";
            BaseCommerceWebView baseCommerceWebViewD5 = abstractC3052o.D5();
            if (baseCommerceWebViewD5 != null) {
                baseCommerceWebViewD5.b(stringExtra, l.m("\n                {\n                    id : \"" + longExtra + "\",\n                    memberCount : " + iS + ",\n                    title : \"" + str + "\",\n                    type : \"" + str2 + "\"                  \n                }\n                "));
            }
        }
    }

    public static final void x5(AbstractC3052o abstractC3052o, ActivityResult activityResult) {
        String stringExtra;
        BaseCommerceWebView baseCommerceWebViewD5;
        String stringExtra2;
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            String str = "";
            if (intentA == null || (stringExtra = intentA.getStringExtra("commerce_scheme_id")) == null) {
                stringExtra = "";
            }
            Intent intentA2 = activityResult.a();
            if (intentA2 != null && (stringExtra2 = intentA2.getStringExtra("receivers_info")) != null) {
                str = stringExtra2;
            }
            Intent intentA3 = activityResult.a();
            int intExtra = intentA3 != null ? intentA3.getIntExtra("receivers_count", 0) : 0;
            if (!t.u(str) || intExtra <= 0 || (baseCommerceWebViewD5 = abstractC3052o.D5()) == null) {
                return;
            }
            baseCommerceWebViewD5.b(stringExtra, l.m("                        \n                        {\n                            receivers : " + str + ",\n                            toMe : " + abstractC3052o.R5(str, intExtra) + "\n                        }\n                    "));
        }
    }

    public static final void y5(AbstractC3052o abstractC3052o, ActivityResult activityResult) {
        String stringExtra;
        int intExtra;
        String stringExtra2;
        String strW1;
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            String str = "";
            if (intentA == null || (stringExtra = intentA.getStringExtra("schemeId")) == null) {
                stringExtra = "";
            }
            Intent intentA2 = activityResult.a();
            long longExtra = intentA2 != null ? intentA2.getLongExtra("chatRoomId", -1L) : -1L;
            if (longExtra <= 0) {
                Intent intentA3 = activityResult.a();
                if (intentA3 != null && (stringExtra2 = intentA3.getStringExtra("receivers_info")) != null) {
                    str = stringExtra2;
                }
                Intent intentA4 = activityResult.a();
                intExtra = intentA4 != null ? intentA4.getIntExtra("receivers_count", 0) : 0;
                BaseCommerceWebView baseCommerceWebViewD5 = abstractC3052o.D5();
                if (baseCommerceWebViewD5 != null) {
                    baseCommerceWebViewD5.b(stringExtra, l.m("\n                        {\n                            type: \"friendPicker\",\n                            data: {\n                                receivers : " + str + ",\n                                toMe : " + abstractC3052o.R5(str, intExtra) + "\n                            }\n                        }\n                        "));
                    return;
                }
                return;
            }
            C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(longExtra);
            intExtra = c2730tD0 != null ? c2730tD0.S() : 0;
            if (c2730tD0 != null && (strW1 = c2730tD0.w1()) != null) {
                str = strW1;
            }
            String str2 = C2844b.p(c2730tD0 != null ? c2730tD0.y1() : null) ? "OpenChat" : "Normal";
            BaseCommerceWebView baseCommerceWebViewD52 = abstractC3052o.D5();
            if (baseCommerceWebViewD52 != null) {
                baseCommerceWebViewD52.b(stringExtra, l.m("\n                        {\n                            type: \"chatRoom\",\n                            data: {\n                                id : \"" + longExtra + "\",\n                                memberCount : " + intExtra + ",\n                                title : \"" + str + "\",\n                                type : \"" + str2 + "\"       \n                            }\n                        }\n                        "));
            }
        }
    }

    public final C3040c A5() {
        return (C3040c) this.baseCommerceViewModel.getValue();
    }

    public abstract ViewGroup B5();

    public abstract ViewGroup C5();

    public BaseCommerceWebView D5() {
        Object obj = ((g) this).M;
        if (obj instanceof BaseCommerceWebView) {
            return (BaseCommerceWebView) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: E5, reason: from getter */
    public final String getStartUrl() {
        return this.startUrl;
    }

    public abstract C3042e F5();

    public abstract AbstractC3058u G5();

    public void I5() {
        ImageView imageView;
        ImageView imageView2;
        TextView textView;
        ViewGroup viewGroupB5 = B5();
        if (viewGroupB5 != null && (textView = (TextView) viewGroupB5.findViewById(2131366167)) != null) {
            textView.setText(2132019275);
        }
        ViewGroup viewGroupB52 = B5();
        if (viewGroupB52 != null && (imageView2 = (ImageView) viewGroupB52.findViewById(2131366166)) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: pp.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractC3052o.J5(this.C, view);
                }
            });
        }
        ViewGroup viewGroupB53 = B5();
        if (viewGroupB53 == null || (imageView = (ImageView) viewGroupB53.findViewById(2131362859)) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: pp.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC3052o.K5(this.C, view);
            }
        });
    }

    public void L5() {
        ImageView imageView;
        ImageView imageView2;
        ViewGroup viewGroupC5 = C5();
        if (viewGroupC5 != null && (imageView2 = (ImageView) viewGroupC5.findViewById(2131364115)) != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: pp.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractC3052o.M5(this.C, view);
                }
            });
        }
        ViewGroup viewGroupC52 = C5();
        if (viewGroupC52 == null || (imageView = (ImageView) viewGroupC52.findViewById(2131364114)) == null) {
            return;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: pp.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC3052o.N5(this.C, view);
            }
        });
    }

    public void P5(WebView webView) {
        WebSettings settings;
        CommonWebViewClient commonWebViewClientG5 = G5();
        if (commonWebViewClientG5 != null && webView != null) {
            webView.setWebViewClient(commonWebViewClientG5);
        }
        CommonWebChromeClient commonWebChromeClientF5 = F5();
        if (commonWebChromeClientF5 != null && webView != null) {
            webView.setWebChromeClient(commonWebChromeClientF5);
        }
        if (webView != null) {
            webView.setDownloadListener(new DownloadListener() { // from class: pp.m
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    AbstractC3052o.Q5(this.C, str, str2, str3, str4, j);
                }
            });
        }
        if (webView == null || (settings = webView.getSettings()) == null) {
            return;
        }
        settings.setDomStorageEnabled(true);
        settings.setTextZoom(100);
    }

    public final boolean R5(String receiver_info, int count) {
        if (count <= 1) {
            try {
                String strValueOf = String.valueOf(C0989d.a(Kp.b.a).getUserId());
                JSONArray jSONArray = new JSONArray(receiver_info);
                if (jSONArray.length() <= 1) {
                    return t.m(strValueOf, jSONArray.getJSONObject(0).optString("serviceUserId"));
                }
            } catch (JSONException unused) {
                return false;
            }
        }
        return false;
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
    public final void S5() {
        String str = this.startUrl;
        if (str != null) {
            C0623f c0623f = C0623f.a;
            c0623f.j(D5(), str, c0623f.f());
        }
    }

    public final void U5() {
        C0633o.a.c(D5());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V5() {
        new AlertDialog.Builder(this).setTitle(2132023761).setMessage(getString(2132023759) + "\n\n· " + getString(2132023760)).setPositiveButton(2132017165, new DialogInterface.OnClickListener() { // from class: pp.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AbstractC3052o.W5(this.C, dialogInterface, i);
            }
        }).create().show();
    }

    public final void X5(String str) {
        this.startUrl = str;
    }

    public final void Y5(String agentString) {
        WebSettings settings;
        WebSettings settings2;
        WebSettings settings3;
        Intrinsics.j(agentString, "agentString");
        CustomWebView customWebViewD5 = D5();
        String userAgentString = (customWebViewD5 == null || (settings3 = customWebViewD5.getSettings()) == null) ? null : settings3.getUserAgentString();
        if (!t.u(userAgentString)) {
            CustomWebView customWebViewD52 = D5();
            if (customWebViewD52 == null || (settings = customWebViewD52.getSettings()) == null) {
                return;
            }
            settings.setUserAgentString(agentString);
            return;
        }
        CustomWebView customWebViewD53 = D5();
        if (customWebViewD53 == null || (settings2 = customWebViewD53.getSettings()) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(userAgentString);
        sb.append(";" + agentString);
        settings2.setUserAgentString(sb.toString());
    }

    public void Z5() {
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 == null || !customWebViewD5.canGoBack()) {
            z5();
            return;
        }
        BaseCommerceWebView baseCommerceWebViewD5 = D5();
        if (baseCommerceWebViewD5 != null) {
            baseCommerceWebViewD5.goBack();
        }
    }

    public boolean d5() {
        return false;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        CustomWebView customWebViewD5;
        super/*com.kakao.talk.activity.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == -1) {
            boolean booleanExtra = false;
            if (data != null && data.hasExtra("isItemStoreSucceedSnapShot")) {
                booleanExtra = data.getBooleanExtra("isItemStoreSucceedSnapShot", false);
            }
            if (!booleanExtra || (customWebViewD5 = D5()) == null) {
                return;
            }
            customWebViewD5.reload();
        }
    }

    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        List<WebView> listN;
        C3042e c3042eF5 = F5();
        if (c3042eF5 != null && (listN = c3042eF5.n()) != null && listN.isEmpty()) {
            if (H5()) {
                return;
            }
            Z5();
        } else {
            C3042e c3042eF52 = F5();
            if (c3042eF52 != null) {
                c3042eF52.o();
            }
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        T5();
        O5();
        P5(D5());
    }

    public void onDestroy() {
        C3042e c3042eF5 = F5();
        if (c3042eF5 != null) {
            c3042eF5.r();
        }
        super.onDestroy();
    }

    @tA0.l(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1938i event) {
        Intrinsics.j(event, "event");
        if (event.getType() == 13) {
            U5();
        }
    }

    public void onPause() {
        C3042e c3042eF5;
        super/*com.kakao.talk.activity.d*/.onPause();
        C3042e c3042eF52 = F5();
        if (c3042eF52 != null && c3042eF52.getIsVideoFullscreen() && (c3042eF5 = F5()) != null) {
            c3042eF5.onHideCustomView();
        }
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 != null) {
            customWebViewD5.onPause();
        }
        C3042e c3042eF53 = F5();
        if (c3042eF53 != null) {
            c3042eF53.onPause();
        }
    }

    public void onPermissionsDenied(int requestCode, List<String> deniedPermissions, boolean isPermanentlyDenied) {
        Intrinsics.j(deniedPermissions, "deniedPermissions");
        super/*com.kakao.talk.activity.d*/.onPermissionsDenied(requestCode, deniedPermissions, isPermanentlyDenied);
        C3042e c3042eF5 = F5();
        if (c3042eF5 != null) {
            c3042eF5.onPermissionsDenied(requestCode, deniedPermissions, isPermanentlyDenied);
        }
    }

    public void onPermissionsGranted(int requestCode) {
        super/*com.kakao.talk.activity.d*/.onPermissionsGranted(requestCode);
        C3042e c3042eF5 = F5();
        if (c3042eF5 != null) {
            c3042eF5.onPermissionsGranted(requestCode);
        }
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.j(permissions, "permissions");
        Intrinsics.j(grantResults, "grantResults");
        super/*com.kakao.talk.activity.d*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        C3042e c3042eF5 = F5();
        if (c3042eF5 != null) {
            c3042eF5.onRequestPermissionResult(requestCode, permissions, grantResults);
        }
    }

    public void onResume() {
        super/*com.kakao.talk.activity.d*/.onResume();
        CustomWebView customWebViewD5 = D5();
        if (customWebViewD5 != null) {
            customWebViewD5.onResume();
        }
        C3042e c3042eF5 = F5();
        if (c3042eF5 != null) {
            c3042eF5.onResume();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z5() {
        IntentUtils.e(this, false, 2, (Object) null);
        finish();
    }
}
