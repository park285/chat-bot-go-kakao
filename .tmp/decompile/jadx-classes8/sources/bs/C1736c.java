package bs;

import as.InterfaceC1687o;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.database.CryptoDatabase;
import com.kakao.talk.db.model.chatlog.q;
import cs.C1919f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import zf.S0;

/* JADX INFO: renamed from: bs.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogSearchDaoHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\t¢\u0006\u0004\b%\u0010\rJ\u0015\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0004\b'\u0010#J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u0003J'\u0010)\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b)\u0010*R\u0016\u0010,\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010 ¨\u0006-"}, d2 = {"Lbs/c;", "", "<init>", "()V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "o", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "", "Lcs/f;", "searchEntities", "k", "(Ljava/util/List;)V", "chatLogs", "l", "", "g", "()I", "", "h", "()J", "p", "(Lcom/kakao/talk/db/model/chatlog/c;)Lcs/f;", "Lcom/kakao/talk/db/model/chatlog/q;", "", "", "includedKeySet", "r", "(Lcom/kakao/talk/db/model/chatlog/q;Ljava/util/Set;)V", "Las/o;", "j", "()Las/o;", "chatLogId", "d", "(J)V", "chatLogIds", "e", "chatId", "f", "c", "q", "(Lcom/kakao/talk/db/model/chatlog/q;Ljava/util/Set;)Lcs/f;", "i", "dao", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1736c {
    public static final C1736c a = new C1736c();

    public static final boolean m(com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "it");
        return S0.a.k(cVar);
    }

    public static final C1919f n(C1736c c1736c, com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "it");
        return c1736c.p(cVar);
    }

    public final void c() {
        Unit unit;
        try {
            Result.Companion companion = Result.D;
            InterfaceC1687o interfaceC1687oI = i();
            if (interfaceC1687oI != null) {
                interfaceC1687oI.d();
            }
            CryptoDatabase cryptoDatabaseE = CryptoDatabase.INSTANCE.e();
            if (cryptoDatabaseE != null) {
                cryptoDatabaseE.h();
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.b(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final void d(long chatLogId) {
        Unit unit;
        try {
            Result.Companion companion = Result.D;
            InterfaceC1687o interfaceC1687oI = i();
            if (interfaceC1687oI != null) {
                interfaceC1687oI.a(chatLogId);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.b(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final void e(List<Long> chatLogIds) {
        Unit unit;
        Intrinsics.j(chatLogIds, "chatLogIds");
        try {
            Result.Companion companion = Result.D;
            InterfaceC1687o interfaceC1687oI = i();
            if (interfaceC1687oI != null) {
                interfaceC1687oI.c(chatLogIds);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.b(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final void f(long chatId) {
        Unit unit;
        try {
            Result.Companion companion = Result.D;
            InterfaceC1687o interfaceC1687oI = i();
            if (interfaceC1687oI != null) {
                interfaceC1687oI.e(chatId);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.b(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final int g() {
        InterfaceC1687o interfaceC1687oI = i();
        if (interfaceC1687oI != null) {
            return interfaceC1687oI.b();
        }
        return 0;
    }

    public final long h() {
        InterfaceC1687o interfaceC1687oI = i();
        if (interfaceC1687oI != null) {
            return interfaceC1687oI.f();
        }
        return 0L;
    }

    public final InterfaceC1687o i() {
        CryptoDatabase cryptoDatabaseE = CryptoDatabase.INSTANCE.e();
        if (cryptoDatabaseE != null) {
            return cryptoDatabaseE.O();
        }
        return null;
    }

    public final InterfaceC1687o j() {
        return i();
    }

    public final void k(List<C1919f> searchEntities) {
        Unit unit;
        Intrinsics.j(searchEntities, "searchEntities");
        try {
            Result.Companion companion = Result.D;
            InterfaceC1687o interfaceC1687oI = i();
            if (interfaceC1687oI != null) {
                interfaceC1687oI.j(searchEntities);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.b(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final void l(List<? extends com.kakao.talk.db.model.chatlog.c> chatLogs) {
        Unit unit;
        Intrinsics.j(chatLogs, "chatLogs");
        try {
            Result.Companion companion = Result.D;
            InterfaceC1687o interfaceC1687oI = i();
            if (interfaceC1687oI != null) {
                interfaceC1687oI.j(SequencesKt___SequencesKt.s0(SequencesKt___SequencesKt.g0(SequencesKt___SequencesKt.R(CollectionsKt.asSequence(chatLogs), new Function1() { // from class: bs.a
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C1736c.m((com.kakao.talk.db.model.chatlog.c) obj));
                    }
                }), new Function1() { // from class: bs.b
                    public final Object invoke(Object obj) {
                        return C1736c.n(this.C, (com.kakao.talk.db.model.chatlog.c) obj);
                    }
                })));
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.b(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
    }

    public final void o(com.kakao.talk.db.model.chatlog.c chatLog) {
        Object objB;
        C1919f c1919fP;
        Unit unit;
        Intrinsics.j(chatLog, "chatLog");
        try {
            Result.Companion companion = Result.D;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (S0.a.k(chatLog) && (c1919fP = p(chatLog)) != null) {
            InterfaceC1687o interfaceC1687oI = i();
            if (interfaceC1687oI != null) {
                interfaceC1687oI.h(c1919fP);
                unit = Unit.a;
            } else {
                unit = null;
            }
            objB = Result.b(unit);
            Result.e(objB);
        }
    }

    public final C1919f p(com.kakao.talk.db.model.chatlog.c chatLog) {
        Object objB;
        if (chatLog == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.D;
            long id = chatLog.getId();
            Integer numValueOf = Integer.valueOf(chatLog.getType());
            long chatRoomId = chatLog.getChatRoomId();
            Long lValueOf = Long.valueOf(chatLog.getUserId());
            Long lValueOf2 = Long.valueOf(chatLog.getCreatedAt());
            Long lValueOf3 = Long.valueOf(chatLog.getDeletedAt());
            String strF = S0.a.f(chatLog);
            List<Mention> listG = chatLog.g();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listG, 10));
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Mention) it.next()).getUserId()));
            }
            objB = Result.b(new C1919f(id, numValueOf, chatRoomId, lValueOf, lValueOf2, lValueOf3, strF, new JSONArray((Collection) arrayList).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            thE.toString();
        }
        return (C1919f) (Result.g(objB) ? null : objB);
    }

    public final C1919f q(q chatLog, Set<String> includedKeySet) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            long id = chatLog.getId();
            Integer numValueOf = Integer.valueOf(chatLog.getType());
            long chatRoomId = chatLog.getChatRoomId();
            Long lValueOf = Long.valueOf(chatLog.getUserId());
            Long lValueOf2 = Long.valueOf(chatLog.getCreatedAt());
            Long lValueOf3 = Long.valueOf(chatLog.getDeletedAt());
            String strD = S0.a.d(chatLog, includedKeySet);
            List<Mention> listG = chatLog.g();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listG, 10));
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Mention) it.next()).getUserId()));
            }
            objB = Result.b(new C1919f(id, numValueOf, chatRoomId, lValueOf, lValueOf2, lValueOf3, strD, new JSONArray((Collection) arrayList).toString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            thE.toString();
        }
        if (Result.g(objB)) {
            objB = null;
        }
        return (C1919f) objB;
    }

    public final void r(q chatLog, Set<String> includedKeySet) {
        Object objB;
        Unit unit;
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(includedKeySet, "includedKeySet");
        try {
            Result.Companion companion = Result.D;
            C1919f c1919fQ = q(chatLog, includedKeySet);
            if (c1919fQ == null) {
                return;
            }
            InterfaceC1687o interfaceC1687oI = i();
            if (interfaceC1687oI != null) {
                interfaceC1687oI.h(c1919fQ);
                unit = Unit.a;
            } else {
                unit = null;
            }
            objB = Result.b(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }
}
