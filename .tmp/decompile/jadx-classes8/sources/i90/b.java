package i90;

import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayOauthClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0007\u0003R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Li90/b;", "", "", "a", "()Z", "refresh", "", "b", "()Ljava/lang/String;", "xVersion", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "c", "()Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "Li90/b$a;", "Li90/b$b;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, d2 = {"Li90/b$a;", "Li90/b;", "<init>", "()V", "", "b", "Z", "a", "()Z", "refresh", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "xVersion", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "d", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "()Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements b {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final boolean refresh = false;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final PaySceneType sceneType = null;
        public static final a a = new a();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final String xVersion = "V2";

        @Override // i90.b
        /* JADX INFO: renamed from: a */
        public boolean getRefresh() {
            return refresh;
        }

        @Override // i90.b
        /* JADX INFO: renamed from: b */
        public String getXVersion() {
            return xVersion;
        }

        @Override // i90.b
        /* JADX INFO: renamed from: c */
        public PaySceneType getSceneType() {
            return sceneType;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean getRefresh();

    /* JADX INFO: renamed from: b */
    String getXVersion();

    /* JADX INFO: renamed from: c */
    PaySceneType getSceneType();

    /* JADX INFO: renamed from: i90.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\b\u0010\u0011¨\u0006\u0013"}, d2 = {"Li90/b$b;", "Li90/b;", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "", "xVersion", "<init>", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Ljava/lang/String;)V", "a", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "c", "()Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "", "Z", "()Z", "refresh", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0413b implements b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final PaySceneType sceneType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String xVersion;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean refresh;

        public C0413b(PaySceneType paySceneType, String str) {
            Intrinsics.j(str, "xVersion");
            this.sceneType = paySceneType;
            this.xVersion = str;
            this.refresh = true;
        }

        @Override // i90.b
        /* JADX INFO: renamed from: a, reason: from getter */
        public boolean getRefresh() {
            return this.refresh;
        }

        @Override // i90.b
        /* JADX INFO: renamed from: b, reason: from getter */
        public String getXVersion() {
            return this.xVersion;
        }

        @Override // i90.b
        /* JADX INFO: renamed from: c, reason: from getter */
        public PaySceneType getSceneType() {
            return this.sceneType;
        }

        public /* synthetic */ C0413b(PaySceneType paySceneType, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(paySceneType, (i & 2) != 0 ? "V2" : str);
        }
    }
}
