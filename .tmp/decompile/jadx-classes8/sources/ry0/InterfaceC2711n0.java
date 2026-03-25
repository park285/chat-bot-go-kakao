package ry0;

import as.AbstractC1628c;
import com.kakao.talk.database.MasterDatabase;
import cs.ChatRoomEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import uy0.g;

/* JADX INFO: renamed from: hp.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lhp/n0;", "", "Luy0/g;", "", "Lcs/g;", "a", "()Luy0/g;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2711n0 {

    /* JADX INFO: renamed from: hp.n0$a */
    /* JADX INFO: compiled from: ChatRoomDataSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static AbstractC1628c a(InterfaceC2711n0 interfaceC2711n0) {
            return MasterDatabase.INSTANCE.c().O();
        }
    }

    g<List<ChatRoomEntity>> a();

    Object b(Continuation<? super Integer> continuation);
}
