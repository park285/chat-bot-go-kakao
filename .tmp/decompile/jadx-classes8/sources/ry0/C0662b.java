package ry0;

import EP.a;
import FP.b;
import FP.e;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.kakao.talk.application.App;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.net.okhttp.model.Status;
import com.kakao.talk.net.retrofit.service.BizChatApiService;
import com.kakao.talk.util.IntentUtils;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONObject;
import ry0.C3093Z;
import sP.s;

/* JADX INFO: renamed from: Fp.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BizChatAsynchronousConnectable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0011"}, d2 = {"LFp/b;", "LFp/a;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "LsP/s;", "chain", "", "a", "(Landroid/content/Context;LsP/s;)V", "", "Ljava/lang/String;", "key", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0662b implements InterfaceC0661a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String key;

    /* JADX INFO: renamed from: Fp.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BizChatAsynchronousConnectable.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"LFp/b$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Intent;)Z", "", "RESPONSE_UNKNOWN", "I", "RESPONSE_SUCCESS", "RESPONSE_EXPIRED", "DONT_NEED_TO_MOVE_CHATROOM", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Intent intent) {
            Intrinsics.j(intent, "intent");
            return Intrinsics.e(intent.getScheme(), "kakaobizchat");
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Fp.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BizChatAsynchronousConnectable.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Fp/b$b", "LFP/b;", "Lkotlinx/serialization/json/JsonObject;", "Lcom/kakao/talk/net/okhttp/model/Status;", "status", "response", "", "c", "(Lcom/kakao/talk/net/okhttp/model/Status;Lkotlinx/serialization/json/JsonObject;)V", "onFailed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0025b extends b<JsonObject> {
        public final /* synthetic */ s C;
        public final /* synthetic */ Context D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0025b(s sVar, Context context, e eVar) {
            super(eVar);
            this.C = sVar;
            this.D = context;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSucceed(Status status, JsonObject response) {
            Intrinsics.j(status, "status");
            if (response != null) {
                JSONObject jSONObject = new JSONObject(response.toString());
                int iOptInt = jSONObject.optInt("code", -1);
                long jOptLong = jSONObject.optLong("chatId", 0L);
                if (iOptInt == -501) {
                    C3093Z.g(2132018851, 0, null, 0L, 14, null);
                    this.C.q(2);
                } else if (iOptInt != 0 || jOptLong == 0) {
                    C3093Z.h(App.I.a().getString(2132019377, Integer.valueOf(iOptInt)), 0, null, 6, null);
                    this.C.q(2);
                } else {
                    if (jOptLong != -1) {
                        Context context = this.D;
                        context.startActivity(IntentUtils.b.a.h(IntentUtils.b.a, context, jOptLong, EnumC2843a.PlusDirect, false, 8, (Object) null));
                    }
                    this.C.q(2);
                }
            }
        }

        public void onFailed() {
            this.C.q(1);
        }
    }

    public C0662b(Intent intent) throws ConnectValidationException {
        Intrinsics.j(intent, "intent");
        Uri data = intent.getData();
        if (data != null) {
            String string = data.toString();
            Intrinsics.i(string, "toString(...)");
            if (!StringsKt__StringsKt.z0(string)) {
                String host = data.getHost();
                if (host == null || StringsKt__StringsKt.z0(host)) {
                    throw new ConnectValidationException(2132019376);
                }
                this.key = host;
                return;
            }
        }
        throw new ConnectValidationException(2132019376);
    }

    @Override // ry0.InterfaceC0661a
    public void a(Context context, s chain) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chain, "chain");
        chain.q(0);
        ((BizChatApiService) a.a(BizChatApiService.class)).a(this.key).j0(new C0025b(chain, context, e.f.a().h(2)));
    }
}
