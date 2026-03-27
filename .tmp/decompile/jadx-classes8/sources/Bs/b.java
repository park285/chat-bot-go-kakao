package Bs;

import com.kakao.talk.drawer.model.UserInfoResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: IDrawerUserInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0013"}, d2 = {"LBs/b;", "", "Lcom/kakao/talk/drawer/model/UserInfoResponse;", "userInfoResponse", "", "referrer", "", "f", "(Lcom/kakao/talk/drawer/model/UserInfoResponse;Ljava/lang/String;)V", "", "c", "()Z", "d", "b", "isActivated", "a", "isSuspended", "e", "isSubscribe", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: IDrawerUserInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(b bVar, UserInfoResponse userInfoResponse, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateUserInfo");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            bVar.f(userInfoResponse, str);
        }
    }

    boolean a();

    boolean b();

    boolean c();

    boolean d();

    boolean e();

    void f(UserInfoResponse userInfoResponse, String referrer);
}
