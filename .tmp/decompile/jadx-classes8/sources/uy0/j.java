package uy0;

import Fs.a;
import XK.i;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.m;
import java.util.List;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import uy0.g;

/* JADX INFO: compiled from: DummyDrawerStorageManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ)\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u000bJ\u000f\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010\u0003J'\u0010&\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u000bJ\u001c\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110(0'H\u0096@¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b+\u0010*J\u0010\u0010,\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b,\u0010*J\u000f\u0010-\u001a\u00020\u0016H\u0016¢\u0006\u0004\b-\u0010\u0003J\u000f\u0010.\u001a\u00020\u0016H\u0016¢\u0006\u0004\b.\u0010\u0003J \u0010/\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b/\u00100¨\u00061"}, d2 = {"LAs/j;", "LFs/a;", "<init>", "()V", "", "filePath", "", "chatLogId", "token", "", "i", "(Ljava/lang/String;JLjava/lang/String;)Z", "sessionId", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "m", "c", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "LXK/i;", "type", "tokenStr", "", "g", "(Lcom/kakao/talk/db/model/chatlog/c;LXK/i;Ljava/lang/String;)V", "Lcom/kakao/talk/db/model/chatlog/m;", "", "position", "r", "(Lcom/kakao/talk/db/model/chatlog/m;LXK/i;I)V", "j", "Ljp/a;", "a", "(Ljp/a;)Z", "l", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "f", "h", "d", "Luy0/g;", "", "p", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "q", "n", "k", "o", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j implements a {
    public static final j a = new j();

    /* JADX INFO: renamed from: As.j$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: DummyDrawerStorageManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Luy0/h;", "", "Lcom/kakao/talk/db/model/chatlog/c;", "", "<anonymous>", "(Luy0/h;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.contract.dummy.DummyDrawerStorageManager$deletableMediaChatLogs$2", f = "DummyDrawerStorageManager.kt", l = {52}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<uy0.h<? super List<? extends c>>, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(continuation);
            hVar.D = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.h hVar = (uy0.h) this.D;
                List listEmptyList = CollectionsKt.emptyList();
                this.C = 1;
                if (hVar.emit(listEmptyList, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(uy0.h<? super List<? extends c>> hVar, Continuation<? super Unit> continuation) {
            return create(hVar, continuation).invokeSuspend(Unit.a);
        }
    }

    @Override // Fs.a
    public boolean a(EnumC2843a type) {
        Intrinsics.j(type, "type");
        return false;
    }

    @Override // Fs.a
    public Object b(Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Fs.a
    public boolean c(String filePath, long chatLogId, String token) {
        Intrinsics.j(filePath, "filePath");
        Intrinsics.j(token, "token");
        return false;
    }

    @Override // Fs.a
    public boolean d(String filePath, long chatLogId, String token) {
        Intrinsics.j(filePath, "filePath");
        Intrinsics.j(token, "token");
        return false;
    }

    @Override // Fs.a
    public boolean e(String filePath, String sessionId) {
        Intrinsics.j(filePath, "filePath");
        Intrinsics.j(sessionId, "sessionId");
        return false;
    }

    @Override // Fs.a
    public boolean f(String filePath, long chatLogId, String token) {
        Intrinsics.j(filePath, "filePath");
        Intrinsics.j(token, "token");
        return false;
    }

    @Override // Fs.a
    public void g(c chatLog, i type, String tokenStr) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(type, "type");
    }

    @Override // Fs.a
    public boolean i(String filePath, long chatLogId, String token) {
        Intrinsics.j(filePath, "filePath");
        Intrinsics.j(token, "token");
        return false;
    }

    @Override // Fs.a
    public void l(c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
    }

    @Override // Fs.a
    public boolean m(String filePath, long chatLogId, String token) {
        Intrinsics.j(filePath, "filePath");
        Intrinsics.j(token, "token");
        return false;
    }

    @Override // Fs.a
    public Object o(String str, String str2, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Fs.a
    public Object p(Continuation<? super g<? extends List<? extends c>>> continuation) {
        return i.R(new h(null));
    }

    @Override // Fs.a
    public Object q(Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // Fs.a
    public void r(m chatLog, i type, int position) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(type, "type");
    }

    @Override // Fs.a
    public void h() {
    }

    @Override // Fs.a
    public void j() {
    }

    @Override // Fs.a
    public void k() {
    }

    @Override // Fs.a
    public void n() {
    }
}
