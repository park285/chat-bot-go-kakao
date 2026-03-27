package uy0;

import Bs.d;
import android.content.Intent;
import com.kakao.talk.application.App;
import com.kakao.talk.drawer.error.DrawerModuleLoadFailedNoticeActivity;
import cs.J;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import ls.v;
import ry0.C2730t;

/* JADX INFO: compiled from: DummyWarehouseInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0096@¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00042\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010 \u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0017J\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0017J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0017J\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0017J\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0017R*\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"LAs/s;", "LBs/d;", "<init>", "()V", "", "", "chatIds", "", "n", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatId", "", "getChatFlag", "o", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "Lcs/J;", "a", "(J)Lcs/J;", "chatLogId", "b", "(JJ)V", "g", "(J)Z", "", "f", "(J)Ljava/util/List;", "Lhp/t;", "chatRoom", "Lls/v;", "meta", "linkId", "e", "(Lhp/t;Lls/v;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "userId", "d", "(JJ)Z", "j", "c", "l", "k", "Ljava/util/List;", "h", "()Ljava/util/List;", "setInfoList", "(Ljava/util/List;)V", "infoList", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s implements d {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static List<J> infoList;
    public static final s a = new s();
    public static final int c = 8;

    @Override // Bs.d
    public J a(long chatId) {
        DrawerModuleLoadFailedNoticeActivity.Companion companion = DrawerModuleLoadFailedNoticeActivity.INSTANCE;
        App.a aVar = App.I;
        Intent intentA = companion.a(aVar.a());
        intentA.addFlags(335544320);
        aVar.a().startActivity(intentA);
        return null;
    }

    @Override // Bs.d
    public boolean c(long chatId) {
        return false;
    }

    @Override // Bs.d
    public boolean d(long chatId, long userId) {
        return false;
    }

    @Override // Bs.d
    public Object e(C2730t c2730t, v vVar, long j, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Bs.d
    public List<String> f(long chatId) {
        return CollectionsKt.emptyList();
    }

    @Override // Bs.d
    public boolean g(long chatId) {
        return false;
    }

    @Override // Bs.d
    public List<J> h() {
        return infoList;
    }

    @Override // Bs.d
    public boolean j(long chatId) {
        return false;
    }

    @Override // Bs.d
    public boolean k(long chatId) {
        return false;
    }

    @Override // Bs.d
    public boolean l(long chatId) {
        return false;
    }

    @Override // Bs.d
    public boolean m(long chatId) {
        return false;
    }

    @Override // Bs.d
    public Object n(List<Long> list, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Bs.d
    public Object o(long j, boolean z, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Bs.d
    public void i() {
    }

    @Override // Bs.d
    public void b(long chatId, long chatLogId) {
    }
}
