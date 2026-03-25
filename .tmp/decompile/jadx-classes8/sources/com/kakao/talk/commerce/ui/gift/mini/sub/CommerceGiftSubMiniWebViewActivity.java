package com.kakao.talk.commerce.ui.gift.mini.sub;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.commerce.base.BaseCommerceWebView;
import es.C2210j;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC3058u;
import ry0.AbstractC3263a;
import ry0.C3042e;

/* JADX INFO: compiled from: CommerceGiftSubMiniWebViewActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u0004\u0018\u00010 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u0004\u0018\u00010$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u0004\u0018\u00010(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/mini/sub/CommerceGiftSubMiniWebViewActivity;", "Ltp/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "result", "G6", "(Ljava/lang/String;)V", "finish", "url", "F6", "Les/j;", "X1", "Lkotlin/Lazy;", "D6", "()Les/j;", "binding", "Landroid/view/ViewGroup;", "B5", "()Landroid/view/ViewGroup;", "commerceCommonErrorRefreshView", "C5", "commerceCommonNativeHeaderView", "Lpp/u;", "G5", "()Lpp/u;", "webViewClient", "Lpp/e;", "F5", "()Lpp/e;", "webChromeClient", "Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "D5", "()Lcom/kakao/talk/commerce/base/BaseCommerceWebView;", "commerceWebView", "Lcom/kakao/talk/commerce/ui/gift/mini/sub/a;", "E6", "()Lcom/kakao/talk/commerce/ui/gift/mini/sub/a;", "miniWebViewDialogFragment", "i2", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class CommerceGiftSubMiniWebViewActivity extends AbstractC3263a {

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int x2 = 8;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public final Lazy binding = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.NONE, new b(this));

    /* JADX INFO: renamed from: com.kakao.talk.commerce.ui.gift.mini.sub.CommerceGiftSubMiniWebViewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceGiftSubMiniWebViewActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/commerce/ui/gift/mini/sub/CommerceGiftSubMiniWebViewActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "title", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "TAG", "Ljava/lang/String;", "EXTRA_URL", "EXTRA_TITLE", "EXTRA_RESULT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String url, String title) {
            Intrinsics.j(context, "context");
            Intrinsics.j(url, "url");
            Intent intent = new Intent(context, (Class<?>) CommerceGiftSubMiniWebViewActivity.class);
            intent.addFlags(65536);
            intent.putExtra("EXTRA_URL", url);
            if (title != null) {
                intent.putExtra("EXTRA_TITLE", title);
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

    private final C2210j D6() {
        return (C2210j) this.binding.getValue();
    }

    @Override // ry0.AbstractC3052o
    /* JADX INFO: renamed from: B5 */
    public ViewGroup getCommerceCommonErrorRefreshView() {
        a aVarE6 = E6();
        if (aVarE6 != null) {
            return aVarE6.V3();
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
        a aVarE6 = E6();
        if (aVarE6 != null) {
            return aVarE6.T3();
        }
        return null;
    }

    public final a E6() {
        a aVarQ0 = getSupportFragmentManager().q0("commerceSubMiniWebViewFragmentTag");
        if (aVarQ0 instanceof a) {
            return aVarQ0;
        }
        return null;
    }

    @Override // ry0.AbstractC3052o
    public C3042e F5() {
        a aVarE6 = E6();
        if (aVarE6 != null) {
            return aVarE6.O4();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F6(String url) {
        if (url.length() == 0) {
            finish();
        } else {
            if (getSupportFragmentManager().q0("commerceSubMiniWebViewFragmentTag") != null) {
                return;
            }
            a.INSTANCE.a(url, getIntent().getStringExtra("EXTRA_TITLE")).show(getSupportFragmentManager(), "commerceSubMiniWebViewFragmentTag");
        }
    }

    @Override // ry0.AbstractC3052o
    public AbstractC3058u G5() {
        a aVarE6 = E6();
        if (aVarE6 != null) {
            return aVarE6.P4();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G6(String result) {
        if (result != null) {
            Intent intent = new Intent();
            intent.putExtra("EXTRA_RESULT", result);
            setResult(-1, intent);
        }
        z5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*com.kakao.talk.activity.d*/.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry0.AbstractC3263a, com.kakao.talk.commerce.ui.gift.BaseCommerceGiftActivity, ry0.AbstractC3052o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ConstraintLayout root = D6().getRoot();
        Intrinsics.i(root, "getRoot(...)");
        I4(root, false);
        String stringExtra = getIntent().getStringExtra("EXTRA_URL");
        if (stringExtra != null) {
            F6(stringExtra);
        } else {
            finish();
        }
    }
}
