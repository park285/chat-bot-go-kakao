package as;

import cs.C1913A;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: as.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicPlayListDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\u0007\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H§@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0004\b\u0010\u0010\u0005J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0003H§@¢\u0006\u0004\b\u0011\u0010\nJ\u0018\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\rH§@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Las/f0;", "", "", "Lcs/A;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "playListSongEntity", "e", "(Lcs/A;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "songId", "", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "d", "id", "g", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1635f0 {
    Object a(Continuation<? super Unit> continuation);

    Object b(String str, Continuation<? super Long> continuation);

    Object c(Continuation<? super List<C1913A>> continuation);

    Object d(C1913A c1913a, Continuation<? super Long> continuation);

    Object e(C1913A c1913a, Continuation<? super Unit> continuation);

    Object f(Continuation<? super Long> continuation);

    Object g(long j, Continuation<? super Unit> continuation);
}
