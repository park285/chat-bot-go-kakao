package uy0;

import Bs.b;
import com.kakao.talk.drawer.model.UserInfoResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DummyDrawerUserInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u001a\u0010\u0011\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\u0015\u001a\u00020\u000b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0014\u0010\r¨\u0006\u0016"}, d2 = {"LAs/m;", "LBs/b;", "<init>", "()V", "Lcom/kakao/talk/drawer/model/UserInfoResponse;", "userInfoResponse", "", "referrer", "", "f", "(Lcom/kakao/talk/drawer/model/UserInfoResponse;Ljava/lang/String;)V", "", "c", "()Z", "d", "b", "Z", "isActivated", "a", "isSuspended", "e", "isSubscribe", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m implements b {
    public static final m a = new m();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final boolean isActivated = false;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final boolean isSuspended = false;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final boolean isSubscribe = false;

    @Override // Bs.b
    public boolean a() {
        return isSuspended;
    }

    @Override // Bs.b
    public boolean b() {
        return isActivated;
    }

    @Override // Bs.b
    public boolean c() {
        return false;
    }

    @Override // Bs.b
    public boolean d() {
        return false;
    }

    @Override // Bs.b
    public boolean e() {
        return isSubscribe;
    }

    @Override // Bs.b
    public void f(UserInfoResponse userInfoResponse, String referrer) {
        Intrinsics.j(userInfoResponse, "userInfoResponse");
    }
}
