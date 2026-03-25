package Sr;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.g;

/* JADX INFO: compiled from: UserProfileDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u000e\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u001e\u0010\b\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u00020\u00022\n\u0010\u0007\u001a\u00020\n\"\u00020\u0006H§@¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0006H§@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00112\u0006\u0010\r\u001a\u00020\u0006H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0006H'¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H§@¢\u0006\u0004\b\u0016\u0010\tJ)\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\u00112\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH§@¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010!\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H§@¢\u0006\u0004\b!\u0010\"J$\u0010%\u001a\u00020\u00022\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0#\"\u00020\u000eH§@¢\u0006\u0004\b%\u0010&J$\u0010'\u001a\u00020\u00022\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0#\"\u00020\u000eH\u0097@¢\u0006\u0004\b'\u0010&J#\u0010(\u001a\u00020\u00022\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0#\"\u00020\u000eH\u0017¢\u0006\u0004\b(\u0010)J#\u0010*\u001a\u00020\u00022\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0#\"\u00020\u000eH'¢\u0006\u0004\b*\u0010)J!\u0010,\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u001bH'¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u001bH'¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002H§@¢\u0006\u0004\b0\u0010\u0004¨\u00061"}, d2 = {"LSr/b;", "", "", "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "ids", "e", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "([JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "LSr/e;", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luy0/g;", "c", "(J)Luy0/g;", "l", "(J)LSr/e;", "f", "a", "(Ljava/util/List;)Luy0/g;", "n", "(Ljava/util/List;)Ljava/util/List;", "", "profileAction", "", "i", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastSeenSeconds", "o", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "entities", "h", "([LSr/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "m", "([LSr/e;)V", "j", "profileId", "k", "(JLjava/lang/String;)I", "p", "(Ljava/lang/String;)V", "d", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: UserProfileDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: Sr.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UserProfileDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.userprofile.data.local.UserProfileDao$DefaultImpls", f = "UserProfileDao.kt", l = {73}, m = "upsertUserProfileLegacy")
        public static final class C0158a extends ContinuationImpl {
            public Object C;
            public Object D;
            public int E;
            public int F;
            public /* synthetic */ Object G;
            public int H;

            public C0158a(Continuation<? super C0158a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.G = obj;
                this.H |= Integer.MIN_VALUE;
                return a.a(null, null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0060 -> B:20:0x0062). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object a(Sr.b r6, Sr.UserProfileEntity[] r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                boolean r0 = r8 instanceof Sr.b.a.C0158a
                if (r0 == 0) goto L13
                r0 = r8
                Sr.b$a$a r0 = (Sr.b.a.C0158a) r0
                int r1 = r0.H
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.H = r1
                goto L18
            L13:
                Sr.b$a$a r0 = new Sr.b$a$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.G
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.H
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r6 = r0.F
                int r7 = r0.E
                java.lang.Object r2 = r0.D
                Sr.e[] r2 = (Sr.UserProfileEntity[]) r2
                java.lang.Object r4 = r0.C
                Sr.b r4 = (Sr.b) r4
                kotlin.ResultKt.b(r8)
                r8 = r2
                goto L62
            L36:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3e:
                kotlin.ResultKt.b(r8)
                int r8 = r7.length
                r2 = 0
                r5 = r7
                r7 = r6
                r6 = r8
                r8 = r5
            L47:
                if (r2 >= r6) goto L66
                r4 = r8[r2]
                Sr.e[] r4 = new Sr.UserProfileEntity[]{r4}
                r0.C = r7
                r0.D = r8
                r0.E = r2
                r0.F = r6
                r0.H = r3
                java.lang.Object r4 = r7.h(r4, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                r4 = r7
                r7 = r2
            L62:
                int r2 = r7 + 1
                r7 = r4
                goto L47
            L66:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: Sr.b.a.a(Sr.b, Sr.e[], kotlin.coroutines.Continuation):java.lang.Object");
        }

        public static void b(b bVar, UserProfileEntity... userProfileEntityArr) {
            Intrinsics.j(userProfileEntityArr, "entities");
            for (UserProfileEntity userProfileEntity : userProfileEntityArr) {
                bVar.j(userProfileEntity);
            }
        }
    }

    g<List<UserProfileEntity>> a(List<Long> ids);

    Object b(long j, Continuation<? super UserProfileEntity> continuation);

    g<UserProfileEntity> c(long id);

    Object d(Continuation<? super Unit> continuation);

    Object e(List<Long> list, Continuation<? super Unit> continuation);

    Object f(List<Long> list, Continuation<? super List<UserProfileEntity>> continuation);

    Object g(long[] jArr, Continuation<? super Unit> continuation);

    Object h(UserProfileEntity[] userProfileEntityArr, Continuation<? super Unit> continuation);

    Object i(long j, String str, Continuation<? super Integer> continuation);

    void j(UserProfileEntity... entities);

    int k(long id, String profileId);

    UserProfileEntity l(long id);

    void m(UserProfileEntity... entities);

    List<UserProfileEntity> n(List<Long> ids);

    Object o(long j, long j2, Continuation<? super Integer> continuation);

    void p(String profileId);

    Object q(UserProfileEntity[] userProfileEntityArr, Continuation<? super Unit> continuation);

    Object r(Continuation<? super Unit> continuation);
}
