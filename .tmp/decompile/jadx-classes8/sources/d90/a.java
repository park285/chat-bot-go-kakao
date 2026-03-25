package d90;

import android.content.Context;
import android.content.Intent;
import com.kakaopay.account.sdk.client.PayOAuthClientActivity;
import com.kakaopay.shared.error.exception.PayOAuthClientException;
import d90.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayOAuthKakaoAuthorizeContract.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \n2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\nB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ld90/a;", "Lr/a;", "Ld90/a$b;", "Ld90/b;", "<init>", "()V", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ld90/a$b;)Landroid/content/Intent;", "", "resultCode", "intent", "b", "(ILandroid/content/Intent;)Ld90/b;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends r.a<Input, b> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d90.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PayOAuthKakaoAuthorizeContract.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ld90/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ld90/a$b;", "input", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ld90/a$b;)Landroid/content/Intent;", "", "resultCode", "intent", "Ld90/b;", "b", "(ILandroid/content/Intent;)Ld90/b;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, Input input) {
            Intrinsics.j(context, "context");
            Intrinsics.j(input, "input");
            return PayOAuthClientActivity.INSTANCE.a(context, input.getRequiredTerms(), input.getPrompt(), input.getScopes());
        }

        public final b b(int resultCode, Intent intent) {
            if (resultCode == -1) {
                String stringExtra = intent != null ? intent.getStringExtra("RESPONSE_AUTHORIZE_CODE") : null;
                return stringExtra != null ? new b.Success(stringExtra) : new b.Failure(new PayOAuthClientException.UnavailableCondition());
            }
            if (resultCode != 0) {
                return new b.Failure(new PayOAuthClientException.UnavailableCondition());
            }
            return new b.Failure(intent != null ? (Throwable) D2.c.c(intent, "RESPONSE_ERROR", Throwable.class) : null);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: d90.a$b, reason: from toString */
    /* JADX INFO: compiled from: PayOAuthKakaoAuthorizeContract.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0011\u0010\n¨\u0006\u0017"}, d2 = {"Ld90/a$b;", "", "", "requiredTerms", "", "scopes", "prompt", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/lang/String;", "c", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Input {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean requiredTerms;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String scopes;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String prompt;

        public Input(boolean z, String str, String str2) {
            this.requiredTerms = z;
            this.scopes = str;
            this.prompt = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPrompt() {
            return this.prompt;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getRequiredTerms() {
            return this.requiredTerms;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getScopes() {
            return this.scopes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return this.requiredTerms == input.requiredTerms && Intrinsics.e(this.scopes, input.scopes) && Intrinsics.e(this.prompt, input.prompt);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.requiredTerms) * 31;
            String str = this.scopes;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.prompt;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Input(requiredTerms=" + this.requiredTerms + ", scopes=" + this.scopes + ", prompt=" + this.prompt + ")";
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Intent createIntent(Context context, Input input) {
        Intrinsics.j(context, "context");
        Intrinsics.j(input, "input");
        return INSTANCE.a(context, input);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b parseResult(int resultCode, Intent intent) {
        return INSTANCE.b(resultCode, intent);
    }
}
