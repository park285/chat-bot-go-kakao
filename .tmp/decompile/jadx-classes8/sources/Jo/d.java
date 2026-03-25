package Jo;

import FK.i;
import IZ.W1;
import Kz0.N;
import Kz0.z;
import XK.o;
import XK.s;
import com.kakao.talk.chat.transport.ChatUploadException;
import com.kakao.talk.loco.exception.LocoArgumentException;
import com.kakao.talk.loco.exception.LocoStatusException;
import com.kakao.talk.loco.net.exception.LocoException;
import com.kakao.talk.log.noncrash.MultiPhotoUploadException;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import eq.AbstractC1996l2;
import eq.G2;
import eq.Response;
import hq.LocoSocketAddress;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import jq.m;
import jq.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.C1298d;
import ry0.C1560c;
import ry0.InterfaceC1314t;
import ry0.InterfaceC1569i;
import ry0.LocoArgumentError;
import ry0.LocoStatusError;
import v0.y;

/* JADX INFO: compiled from: ChatUploader.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\"*\u00020&H\u0002¢\u0006\u0004\b'\u0010(J%\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010-J\u0013\u0010.\u001a\u00020\r*\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010\u000fJ\u0019\u0010/\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0017H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b6\u00107J%\u00109\u001a\u00020\"2\u0006\u0010\u0016\u001a\u0002082\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b9\u0010:R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00170;8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"LJo/d;", "", "<init>", "()V", "Lcom/kakao/talk/manager/send/sending/ChatSendingLog;", "sendingLog", "Lhp/t;", "chatRoom", "Lkotlin/Pair;", "Leq/I;", "", "p", "(Lcom/kakao/talk/manager/send/sending/ChatSendingLog;Lhp/t;)Lkotlin/Pair;", "", "r", "(Lcom/kakao/talk/manager/send/sending/ChatSendingLog;)V", "messageId", "c", "(J)V", "", "token", "", "type", "LXK/s;", "g", "(Ljava/lang/String;I)LXK/s;", "LXK/o;", "uploadRequest", "", "LLK/b;", "tokens", "LLK/a;", "f", "(Lcom/kakao/talk/manager/send/sending/ChatSendingLog;LXK/o;Ljava/util/List;)Ljava/util/List;", "", "blocking", "o", "(Lcom/kakao/talk/manager/send/sending/ChatSendingLog;Z)V", "Ljq/m;", "i", "(Ljq/m;)Z", "j", "(Lcom/kakao/talk/manager/send/sending/ChatSendingLog;LXK/o;)Ljava/util/List;", "Leq/c1;", "n", "(LXK/o;)Leq/c1;", "d", "h", "(Ljava/lang/String;)LXK/s;", "trailerHost", "k", "(Ljava/lang/String;LXK/s;)V", "l", "(Ljava/lang/String;)V", "m", "(Ljava/util/List;)V", "LOp/c;", "e", "(LOp/c;Ljava/util/List;)Z", "Lv0/y;", "b", "Lv0/y;", "trailerHostCache", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final y<String, s> trailerHostCache = new y<>(40);
    public static final int c = 8;

    public static final void q(f fVar, Ref.LongRef longRef, long j, long j2) {
        fVar.a(j);
        longRef.C = j;
    }

    public static final void s(g gVar, long j, long j2) {
        gVar.a(j);
    }

    public final void c(long messageId) {
        C1298d.b.q(messageId);
    }

    public final void d(ChatSendingLog chatSendingLog) throws ChatUploadException {
        if (chatSendingLog.G0()) {
            throw new ChatUploadException("Cancelled");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean e(Op.c type, List<LK.b> tokens) throws LocoArgumentException, LocoStatusException, NoWhenBranchMatchedException, ChatUploadException {
        int value = Ao.d.b(type).getValue();
        try {
            C1298d c1298dB = i.b(C1298d.b);
            List<Integer> listNCopies = Collections.nCopies(tokens.size(), Integer.valueOf(value));
            Intrinsics.i(listNCopies, "nCopies(...)");
            List<LK.b> list = tokens;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LK.b) it.next()).b());
            }
            com.kakao.talk.core.loco.f<Response> fVarV = c1298dB.V(listNCopies, arrayList);
            if (fVarV != null) {
                Object value2 = fVarV.getValue();
                InterfaceC1314t interfaceC1314tD = com.kakao.talk.core.loco.f.d(value2);
                if (interfaceC1314tD != null) {
                    if (interfaceC1314tD instanceof LocoArgumentError) {
                        throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                    }
                    if (interfaceC1314tD instanceof LocoStatusError) {
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Response response = (Response) value2;
                if (response != null) {
                    return response.a().isEmpty();
                }
            }
            throw new LocoException();
        } catch (LocoException e) {
            throw new ChatUploadException((Throwable) e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072 A[EDGE_INSN: B:32:0x0072->B:21:0x0072 BREAK  A[LOOP:1: B:10:0x001f->B:33:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<LK.a> f(com.kakao.talk.manager.send.sending.ChatSendingLog r7, XK.o r8, java.util.List<LK.b> r9) throws com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.chat.transport.ChatUploadException {
        /*
            r6 = this;
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L72
            r0 = r9
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            if (r2 == 0) goto L1b
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1b
            goto L32
        L1b:
            java.util.Iterator r2 = r0.iterator()
        L1f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L32
            java.lang.Object r3 = r2.next()
            LK.b r3 = (LK.b) r3
            boolean r3 = r3.c()
            if (r3 == 0) goto L1f
            goto L72
        L32:
            Op.c r2 = r7.w0()
            boolean r9 = r6.e(r2, r9)
            if (r9 == 0) goto L72
            Op.c r9 = r7.w0()
            int r9 = r9.getValue()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L53:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L73
            java.lang.Object r3 = r0.next()
            LK.b r3 = (LK.b) r3
            Jo.d r4 = Jo.d.a
            java.lang.String r5 = r3.b()
            XK.s r4 = r4.g(r5, r9)
            LK.a r5 = new LK.a
            r5.<init>(r3, r4)
            r2.add(r5)
            goto L53
        L72:
            r2 = r1
        L73:
            if (r2 != 0) goto Lc1
            int r9 = r8.d()
            r0 = 30
            if (r9 > r0) goto L82
            java.util.List r6 = r6.j(r7, r8)
            return r6
        L82:
            Zq.c r6 = ry0.C1560c.a
            Zq.i r6 = r6.j()
            com.kakao.talk.core.exception.NonCrashLogException r7 = new com.kakao.talk.core.exception.NonCrashLogException
            int r9 = r8.d()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "MSHIP error max count:"
            r0.append(r2)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r7.<init>(r9)
            r9 = 2
            ry0.InterfaceC1569i.a.a(r6, r7, r1, r9, r1)
            com.kakao.talk.chat.transport.ChatUploadException r6 = new com.kakao.talk.chat.transport.ChatUploadException
            int r7 = r8.d()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Error to upload image max count:"
            r8.append(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
        Lc1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Jo.d.f(com.kakao.talk.manager.send.sending.ChatSendingLog, XK.o, java.util.List):java.util.List");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final s g(String token, int type) throws LocoStatusException, NoWhenBranchMatchedException, ChatUploadException {
        s sVarH = h(token);
        if (sVarH != null) {
            return sVarH;
        }
        try {
            com.kakao.talk.core.loco.f<eq.Response> fVarN = i.b(C1298d.b).N(token, Op.c.INSTANCE.c(type));
            if (fVarN != null) {
                Object value = fVarN.getValue();
                InterfaceC1314t interfaceC1314tD = com.kakao.talk.core.loco.f.d(value);
                if (interfaceC1314tD != null) {
                    if (interfaceC1314tD instanceof LocoArgumentError) {
                        throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                    }
                    if (interfaceC1314tD instanceof LocoStatusError) {
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                eq.Response response = (eq.Response) value;
                if (response != null) {
                    s sVar = new s(response.getPort(), response.getV2slHost(), response.getV2slHost6());
                    k(token, sVar);
                    return sVar;
                }
            }
            throw new LocoException();
        } catch (LocoException e) {
            throw new ChatUploadException("Failed to get trailer, " + e);
        } catch (LocoArgumentException e2) {
            throw new ChatUploadException("Failed to get trailer, " + e2);
        } catch (LocoStatusException e3) {
            throw new ChatUploadException("Failed to get trailer, " + e3);
        }
    }

    public final s h(String token) {
        s sVar;
        y<String, s> yVar = trailerHostCache;
        synchronized (yVar) {
            sVar = (s) yVar.get(token);
        }
        return sVar;
    }

    public final boolean i(m mVar) {
        return mVar == m.InvalidFile || mVar == m.InvalidChecksum;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<LK.a> j(ChatSendingLog sendingLog, o uploadRequest) throws LocoStatusException, NoWhenBranchMatchedException, ChatUploadException {
        eq.Response responseN = n(uploadRequest);
        List<String> listC = responseN.c();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listC, 10));
        int i = 0;
        for (Object obj : listC) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            LK.a aVar = new LK.a(new LK.b((String) obj, 0L, 2, (DefaultConstructorMarker) null), new s(responseN.b().get(i).intValue(), responseN.e().get(i), responseN.d().get(i)));
            a.k(aVar.a().b(), aVar.b());
            arrayList.add(aVar);
            i = i2;
        }
        ChatSendingLog.g gVarE0 = sendingLog.e0();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((LK.a) it.next()).a());
        }
        gVarE0.I(arrayList2, responseN.a());
        o(sendingLog, true);
        return arrayList;
    }

    public final void k(String token, s trailerHost) {
        y<String, s> yVar = trailerHostCache;
        synchronized (yVar) {
        }
    }

    public final void l(String token) {
        y<String, s> yVar = trailerHostCache;
        synchronized (yVar) {
        }
    }

    public final void m(List<LK.b> tokens) {
        synchronized (trailerHostCache) {
            try {
                Iterator<T> it = tokens.iterator();
                while (it.hasNext()) {
                    trailerHostCache.remove(((LK.b) it.next()).b());
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final eq.Response n(o uploadRequest) throws LocoStatusException, NoWhenBranchMatchedException, ChatUploadException {
        try {
            JSONObject jSONObjectP = uploadRequest.g().P();
            C1298d c1298dB = i.b(C1298d.b);
            long jA = uploadRequest.a();
            List<Long> listI = uploadRequest.i();
            if (listI == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int iE = uploadRequest.e();
            List<String> listB = uploadRequest.b();
            List<String> listC = uploadRequest.c();
            if (jSONObjectP.length() == 0) {
                jSONObjectP = null;
            }
            com.kakao.talk.core.loco.f<eq.Response> fVarW = c1298dB.W(jA, listI, iE, listB, listC, jSONObjectP != null ? jSONObjectP.toString() : null);
            if (fVarW != null) {
                Object value = fVarW.getValue();
                InterfaceC1314t interfaceC1314tD = com.kakao.talk.core.loco.f.d(value);
                if (interfaceC1314tD != null) {
                    if (interfaceC1314tD instanceof LocoArgumentError) {
                        throw LocoArgumentException.C.a((LocoArgumentError) interfaceC1314tD);
                    }
                    if (interfaceC1314tD instanceof LocoStatusError) {
                        throw LocoStatusException.G.a((LocoStatusError) interfaceC1314tD);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                eq.Response response = (eq.Response) value;
                if (response != null) {
                    return response;
                }
            }
            throw new LocoException();
        } catch (LocoArgumentException e) {
            throw new ChatUploadException("Failed to ship, " + e);
        } catch (LocoException e2) {
            throw new ChatUploadException("Failed to ship, " + e2);
        } catch (LocoStatusException e3) {
            if (e3.c() == m.InternalServerErrorByCarriageOrTrailer) {
                C1560c c1560c = C1560c.a;
                long jA2 = uploadRequest.a();
                String strT = uploadRequest.g().e0().t();
                List listI2 = uploadRequest.i();
                List listU = uploadRequest.g().e0().u();
                Integer numValueOf = listU != null ? Integer.valueOf(listU.size()) : null;
                InterfaceC1569i.a.a(c1560c, new MultiPhotoUploadException("chatId: " + jA2 + ", origin: " + strT + ", uploadSize: " + listI2 + ", photoList: " + numValueOf + ", photos: " + uploadRequest.g().e0().optString("photos")), null, 2, null);
            }
            throw new ChatUploadException("Failed to ship, " + e3);
        }
    }

    public final void o(ChatSendingLog sendingLog, boolean blocking) throws ChatUploadException {
        try {
            sendingLog.t1(blocking);
        } catch (Exception e) {
            throw new ChatUploadException("Failed to save sending log", e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoArgumentException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a4 A[Catch: all -> 0x025e, TryCatch #14 {all -> 0x025e, blocks: (B:83:0x0235, B:85:0x0241, B:94:0x0264, B:96:0x0268, B:97:0x0270, B:98:0x0271, B:99:0x0276, B:100:0x0277, B:101:0x027e, B:102:0x027f, B:103:0x0299, B:104:0x029a, B:106:0x02a4, B:107:0x02b2), top: B:127:0x0105 }] */
    /* JADX WARN: Type inference failed for: r3v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<eq.Response, java.lang.Long> p(com.kakao.talk.manager.send.sending.ChatSendingLog r42, ry0.C2730t r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Jo.d.p(com.kakao.talk.manager.send.sending.ChatSendingLog, hp.t):kotlin.Pair");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
    public final void r(ChatSendingLog sendingLog) throws Throwable {
        int i;
        AtomicReference<n> atomicReference;
        n nVar;
        Intrinsics.j(sendingLog, "sendingLog");
        if (sendingLog.w0() != Op.c.MultiPhoto) {
            throw new IllegalArgumentException(("Not a multi-photo type: " + sendingLog.w0()).toString());
        }
        o oVarB1 = sendingLog.b1();
        d(sendingLog);
        List<LK.b> listS = sendingLog.e0().s();
        List<LK.a> listF = f(sendingLog, oVarB1, listS);
        d(sendingLog);
        List listF2 = oVarB1.f();
        if (listF2.size() != listF.size()) {
            throw new ChatUploadException("Could not match partial reqs, post info list and mime types");
        }
        int size = listF2.size();
        e eVar = new e(sendingLog, size, oVarB1.h());
        int iH0 = sendingLog.h0();
        if (iH0 > 1) {
            i = iH0 - 1;
            List listSubList = listF2.subList(0, iH0);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
            Iterator it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((o.b) it.next()).a()));
            }
            Iterator it2 = arrayList.iterator();
            if (!it2.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object next = it2.next();
            while (it2.hasNext()) {
                next = Long.valueOf(((Number) next).longValue() + ((Number) it2.next()).longValue());
            }
            eVar.i(iH0, ((Number) next).longValue());
        } else {
            i = 0;
        }
        while (i < size) {
            LK.a aVar = listF.get(i);
            o.b bVar = (o.b) listF2.get(i);
            N nK = z.k(new FileInputStream(bVar.c()));
            final g gVarF = eVar.f(bVar.a());
            AtomicReference<n> atomicReference2 = new AtomicReference<>(new n() { // from class: Jo.b
                @Override // jq.n
                public final void onProgress(long j, long j2) {
                    d.s(gVarF, j, j2);
                }
            });
            try {
                d(sendingLog);
                s sVarB = aVar.b();
                h50.b bVar2 = h50.b.a;
                LocoSocketAddress locoSocketAddressA = sVarB.a(bVar2.j("booking-loco.kakao.com"));
                int i2 = W1.a.a() ? 4 : 1;
                gVarF.b(bVar.a());
                List<LK.a> list = listF;
                nVar = null;
                try {
                    try {
                        G2 g2B0 = i.b(C1298d.b).b0(C0989d.a(Kp.b.a).getUserId(), aVar.a().b(), bVar.b(), bVar.a(), m50.d.d(m50.d.a, 0, 1, (Object) null), bVar2.i(), "26.2.1", i2, locoSocketAddressA, nK, sendingLog.T(), atomicReference2, sendingLog.m0(), sendingLog.r0());
                        atomicReference = atomicReference2;
                        if (g2B0 == null) {
                            throw new ChatUploadException("Failed to upload");
                        }
                        try {
                            try {
                                AbstractC1996l2 status = g2B0.getStatus();
                                if (!Intrinsics.e(status, AbstractC1996l2.b.b)) {
                                    if (!(status instanceof AbstractC1996l2.Error)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    LocoStatusException.a aVar2 = LocoStatusException.G;
                                    AbstractC1996l2 status2 = g2B0.getStatus();
                                    Intrinsics.h(status2, "null cannot be cast to non-null type com.kakao.talk.core.loco.model.protocol.Status.Error");
                                    throw aVar2.b((AbstractC1996l2.Error) status2);
                                }
                                gVarF.onComplete();
                                atomicReference.set(null);
                                d50.a.a(nK);
                                o(sendingLog, false);
                                i++;
                                listF = list;
                            } catch (Throwable th) {
                                th = th;
                                atomicReference.set(nVar);
                                d50.a.a(nK);
                                throw th;
                            }
                        } catch (Exception e) {
                            e = e;
                            throw new ChatUploadException("Failed to upload, " + nx0.b.b(e));
                        } catch (LocoStatusException e2) {
                            e = e2;
                            if (i(e.c())) {
                                m(listS);
                                sendingLog.e0().g();
                            }
                            throw e;
                        }
                    } catch (LocoStatusException e3) {
                        e = e3;
                    } catch (Exception e4) {
                        e = e4;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = atomicReference2;
                    }
                } catch (Exception e5) {
                    e = e5;
                } catch (LocoStatusException e6) {
                    e = e6;
                } catch (Throwable th3) {
                    th = th3;
                    atomicReference = atomicReference2;
                }
            } catch (LocoStatusException e7) {
                e = e7;
            } catch (Exception e8) {
                e = e8;
            } catch (Throwable th4) {
                th = th4;
                atomicReference = atomicReference2;
                nVar = null;
            }
        }
        m(listS);
    }
}
