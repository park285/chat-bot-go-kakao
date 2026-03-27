package com.kakao.talk.commerce.ui.gift.mini;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.K;
import com.kakao.talk.activity.i;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewActivity;
import eA.C1938i;
import es.C2210j;
import iy0.l;
import iy0.r;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import q.c;
import r.k;
import ry0.AbstractC3058u;
import ry0.AbstractC3263a;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C3042e;

/* JADX INFO: compiled from: CommerceGiftMiniWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0004J)\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0016\u0010*\u001a\u0004\u0018\u00010'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0016\u0010,\u001a\u0004\u0018\u00010'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0016\u00100\u001a\u0004\u0018\u00010-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0016\u00104\u001a\u0004\u0018\u0001018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0016\u00108\u001a\u0004\u0018\u0001058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0016\u0010<\u001a\u0004\u0018\u0001098BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/mini/CommerceGiftMiniWebViewActivity;", "Ltp/a;", "Lcom/kakao/talk/activity/i;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "z5", "M6", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "K6", "", "G6", "()Ljava/lang/String;", "Les/j;", "X1", "Lkotlin/Lazy;", "F6", "()Les/j;", "binding", "Lq/c;", "i2", "Lq/c;", "I6", "()Lq/c;", "openSubMiniWebViewResultLauncher", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "Landroid/view/ViewGroup;", "B5", "()Landroid/view/ViewGroup;", "commerceCommonErrorRefreshView", "C5", "commerceCommonNativeHeaderView", "Lpp/u;", "G5", "()Lpp/u;", "webViewClient", "Lpp/e;", "F5", "()Lpp/e;", "webChromeClient", "Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "D5", "()Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "commerceWebView", "Lcom/kakao/talk/commerce/ui/gift/mini/a;", "H6", "()Lcom/kakao/talk/commerce/ui/gift/mini/a;", "miniWebViewDialogFragment", "x2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceGiftMiniWebViewActivity extends AbstractC3263a implements i {

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int y2 = 8;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public final Lazy binding = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.NONE, new b(this));

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public final c<Intent> openSubMiniWebViewResultLauncher = registerForActivityResult(new k(), new q.a() { // from class: sp.b
        public final void a(Object obj) {
            CommerceGiftMiniWebViewActivity.J6(this.C, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.gift.mini.CommerceGiftMiniWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceGiftMiniWebViewActivity.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jq\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0014\u0010 \u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0014\u0010!\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0017¨\u0006\""}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/mini/CommerceGiftMiniWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "billingReferer", "", "chatId", "linkifyId", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "receiversInfo", "", "linkifyFunnelShortening", "loggingInfo", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;JLjava/lang/String;Ljava/util/ArrayList;ZLjava/lang/String;)Landroid/content/Intent;", "TAG", "Ljava/lang/String;", "", "REQUEST_MINI_ACCOUNT_SETTING", "I", "CLOSE_SUB_WEB_VIEW_EVENT", "LINKIFY_ID", "LINKIFY_CHAT_ID", "LINKIFY_FUNNEL_SHORTENING", "INPUT_CHANNEL_ID", "LOGGING_INFO", "EXTRA_BUNDLE", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, Uri uri, String billingReferer, long chatId, String linkifyId, ArrayList<Long> receiversInfo, boolean linkifyFunnelShortening, String loggingInfo) {
            String queryParameter;
            Integer numU;
            Intrinsics.j(context, "context");
            Intrinsics.j(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) CommerceGiftMiniWebViewActivity.class);
            intent.addFlags(65536);
            intent.setData(uri);
            intent.putExtra("BillingReferer", billingReferer);
            intent.putExtra("url", uri.toString());
            intent.putExtra("nickname", com.kakao.talk.myprofile.data.a.a.j().f());
            if (chatId > 0) {
                intent.putExtra("linkify_chat_id", String.valueOf(chatId));
            }
            if (linkifyId != null) {
                intent.putExtra("linkify_id", linkifyId);
            }
            intent.putExtra("linkify_funnel_shortening", linkifyFunnelShortening);
            if (receiversInfo != null) {
                intent.putExtra("receivers_info", receiversInfo);
            }
            if (loggingInfo != null) {
                intent.putExtra("logging_info", loggingInfo);
            }
            if (uri.isHierarchical() && (queryParameter = uri.getQueryParameter("input_channel_id")) != null && (numU = r.u(queryParameter)) != null) {
                intent.putExtra("channel_id", numU.intValue());
            }
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Activity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function0<C2210j> {
        public final /* synthetic */ AppCompatActivity C;

        public b(AppCompatActivity appCompatActivity) {
            this.C = appCompatActivity;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2210j invoke() {
            LayoutInflater layoutInflater = this.C.getLayoutInflater();
            Intrinsics.i(layoutInflater, "getLayoutInflater(...)");
            return C2210j.c(layoutInflater);
        }
    }

    public static final void J6(CommerceGiftMiniWebViewActivity commerceGiftMiniWebViewActivity, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        Intent intentA = activityResult.a();
        String stringExtra = intentA != null ? intentA.getStringExtra("EXTRA_RESULT") : null;
        if (stringExtra == null || stringExtra.length() == 0) {
            BaseCommerceWebView baseCommerceWebViewD5 = commerceGiftMiniWebViewActivity.D5();
            if (baseCommerceWebViewD5 != null) {
                baseCommerceWebViewD5.c("closeSubWebView");
                return;
            }
            return;
        }
        BaseCommerceWebView baseCommerceWebViewD52 = commerceGiftMiniWebViewActivity.D5();
        if (baseCommerceWebViewD52 != null) {
            baseCommerceWebViewD52.d("closeSubWebView", stringExtra);
        }
    }

    public static final void L6(CommerceGiftMiniWebViewActivity commerceGiftMiniWebViewActivity, String str, Bundle bundle) {
        BaseCommerceWebView baseCommerceWebViewD5;
        Intrinsics.j(str, "key");
        Intrinsics.j(bundle, "bundle");
        String string = bundle.getString("receivers_info", "");
        long j = bundle.getLong("chatId", 0L);
        String string2 = bundle.getString("scheme_id", "");
        if (j == -1) {
            a aVarH6 = commerceGiftMiniWebViewActivity.H6();
            if (aVarH6 != null) {
                aVarH6.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        Intrinsics.g(string);
        if (string.length() <= 0 || j <= 0) {
            return;
        }
        Intrinsics.g(string2);
        if (string2.length() <= 0 || (baseCommerceWebViewD5 = commerceGiftMiniWebViewActivity.D5()) == null) {
            return;
        }
        baseCommerceWebViewD5.b(string2, l.m("                        \n                        {\n                            receivers : " + string + ",\n                            toMe : false\n                        }\n                    "));
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: B5 */
    public ViewGroup getCommerceCommonErrorRefreshView() {
        a aVarH6 = H6();
        if (aVarH6 != null) {
            return aVarH6.V3();
        }
        return null;
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: C5 */
    public ViewGroup getCommerceCommonNativeHeaderView() {
        return null;
    }

    @Override // ry0.AbstractC3052o
    public BaseCommerceWebView D5() {
        a aVarH6 = H6();
        if (aVarH6 != null) {
            return aVarH6.T3();
        }
        return null;
    }

    @Override // ry0.AbstractC3052o
    public C3042e F5() {
        a aVarH6 = H6();
        if (aVarH6 != null) {
            return aVarH6.A5();
        }
        return null;
    }

    public final C2210j F6() {
        return (C2210j) this.binding.getValue();
    }

    @Override // ry0.AbstractC3052o
    public AbstractC3058u G5() {
        a aVarH6 = H6();
        if (aVarH6 != null) {
            return aVarH6.B5();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String G6() {
        Uri uri;
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra == null || (uri = Uri.parse(stringExtra)) == null) {
            return null;
        }
        return uri.getQueryParameter("__h__");
    }

    public final a H6() {
        a aVarQ0 = getSupportFragmentManager().q0("CommerceMiniWebViewFragmentTag");
        a aVar = aVarQ0 instanceof a ? aVarQ0 : null;
        if (aVar == null || !aVar.isAdded() || aVar.getView() == null) {
            return null;
        }
        return aVar;
    }

    public final c<Intent> I6() {
        return this.openSubMiniWebViewResultLauncher;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K6() {
        getSupportFragmentManager().K1("memberPickerRequestKey", this, new K() { // from class: sp.c
            public final void a(String str, Bundle bundle) {
                CommerceGiftMiniWebViewActivity.L6(this.a, str, bundle);
            }
        });
        if (getSupportFragmentManager().q0("CommerceMiniWebViewFragmentTag") != null) {
            return;
        }
        a.INSTANCE.a(G6(), getIntent().getStringExtra("linkify_id")).show(getSupportFragmentManager(), "CommerceMiniWebViewFragmentTag");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M6() {
        com.kakao.talk.activity.a.a.o(this, 153);
    }

    @Override // com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity, ry0.AbstractC3052o
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        BaseCommerceWebView baseCommerceWebViewD5;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 153 || (baseCommerceWebViewD5 = D5()) == null) {
            return;
        }
        baseCommerceWebViewD5.c("closeAccountSetting");
    }

    @Override // ry0.AbstractC3263a, com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity, ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ConstraintLayout root = F6().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        I4(root, false);
        K6();
        G4(0, 2130772017);
    }

    public i.a t3() {
        return i.a.DARK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0.AbstractC3052o
    public void z5() {
        a aVarH6 = H6();
        if (aVarH6 != null) {
            aVarH6.dismissAllowingStateLoss();
        }
        String stringExtra = getIntent().getStringExtra("linkify_chat_id");
        if (stringExtra != null) {
            C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(Long.parseLong(stringExtra));
            if (c2730tD0 != null) {
                c2730tD0.B5(false);
            }
            Tp.a.a.c(new C1938i(122, null, 2, null), 300L);
        }
        super.z5();
    }
}
