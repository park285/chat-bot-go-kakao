package ry0;

import as.AbstractC1628c;
import cs.ChatRoomEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ry0.InterfaceC2711n0;
import uy0.g;

/* JADX INFO: renamed from: hp.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lhp/h1;", "Lhp/n0;", "<init>", "()V", "Luy0/g;", "", "Lcs/g;", "a", "()Luy0/g;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2688h1 implements InterfaceC2711n0 {
    @Override // ry0.InterfaceC2711n0
    public g<List<ChatRoomEntity>> a() {
        return c().k();
    }

    @Override // ry0.InterfaceC2711n0
    public Object b(Continuation<? super Integer> continuation) {
        return c().j(continuation);
    }

    public AbstractC1628c c() {
        return InterfaceC2711n0.a.a(this);
    }
}
