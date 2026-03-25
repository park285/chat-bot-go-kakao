package Jr;

import Kr.UserEntity;
import Qr.PartialUpdateNewBadgeUpdateAtModel;
import Qr.PartialUpdateUserModel;
import Qr.ProfileFetchedUserUpdateModel;
import Qr.ProfileSeenUserUpdateModel;
import Qr.UserAddModelFromExpertProfile;
import Qr.UserAddOrUpdateModel;
import Qr.UserAddOrUpdateModelFromChatData;
import Qr.UserAddOrUpdateModelFromChatInfo;
import Qr.UserAddOrUpdateModelFromMember;
import Qr.w;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UserLocalDataSource.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH¦@¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\bH¦@¢\u0006\u0004\b\u000e\u0010\fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH¦@¢\u0006\u0004\b\u0010\u0010\fJ$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\bH¦@¢\u0006\u0004\b\u0012\u0010\fJ \u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00042\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u001c\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0004H¦@¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0004H¦@¢\u0006\u0004\b\u001a\u0010\u0019J\u001c\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u0004H¦@¢\u0006\u0004\b\u001c\u0010\u0019J\u001b\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u001dH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u001dH&¢\u0006\u0004\b \u0010\u001fJ\u001c\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0004H¦@¢\u0006\u0004\b!\u0010\u0019J\u001c\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u0004H¦@¢\u0006\u0004\b\"\u0010\u0019J\u001b\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u001dH&¢\u0006\u0004\b#\u0010\u001fJ\u001b\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u001dH&¢\u0006\u0004\b$\u0010\u001fJ \u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00042\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b%\u0010\u0017J*\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\b'\u0010\fJ)\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u001d2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH&¢\u0006\u0004\b(\u0010)JJ\u0010-\u001a.\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0013\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0013\u0018\u00010+j\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001`,0*0\b0\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\b-\u0010\fJ\u001c\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0004H¦@¢\u0006\u0004\b.\u0010\u0019J:\u00101\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0013\u0012\b\u0012\u00060/j\u0002`00*0\b0\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\b1\u0010\fJ \u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00042\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b2\u0010\u0017J\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001d2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b3\u00104J*\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\b5\u0010\fJ)\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u001d2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH&¢\u0006\u0004\b6\u0010)J \u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u00042\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b8\u0010\u0017J \u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u00042\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b9\u0010\u0017J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@¢\u0006\u0004\b:\u0010\u0019J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@¢\u0006\u0004\b;\u0010\u0019J$\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\b<\u0010\fJ*\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\b=\u0010\fJ\u001e\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010>\u001a\u00020\u0013H¦@¢\u0006\u0004\b?\u0010\u0017J$\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\bA\u0010\fJ(\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010B\u001a\u0004\u0018\u00010\u0015H¦@¢\u0006\u0004\bC\u0010DJ$\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\bE\u0010\fJ,\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010F\u001a\u000207H¦@¢\u0006\u0004\bG\u0010HJ\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010J\u001a\u00020IH¦@¢\u0006\u0004\bK\u0010LJ\u001e\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010N\u001a\u00020MH¦@¢\u0006\u0004\bO\u0010PJ2\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010Q\u001a\u0004\u0018\u00010\u00152\b\u0010R\u001a\u0004\u0018\u00010\u0015H¦@¢\u0006\u0004\bS\u0010TJ,\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010U\u001a\u00020\u0013H¦@¢\u0006\u0004\bV\u0010WJ&\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010X\u001a\u000207H¦@¢\u0006\u0004\bY\u0010ZJ(\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010[\u001a\u0004\u0018\u00010\u0015H¦@¢\u0006\u0004\b\\\u0010DJ,\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010]\u001a\u000207H¦@¢\u0006\u0004\b^\u0010HJ,\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010>\u001a\u00020\u0013H¦@¢\u0006\u0004\b_\u0010WJ,\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010>\u001a\u00020\u0013H¦@¢\u0006\u0004\b`\u0010WJ2\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010a\u001a\u0004\u0018\u00010\u00152\b\u0010b\u001a\u0004\u0018\u00010\u0015H¦@¢\u0006\u0004\bc\u0010TJ,\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\u0006\u0010e\u001a\u00020dH¦@¢\u0006\u0004\bf\u0010gJ&\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010h\u001a\u00020\u0013H¦@¢\u0006\u0004\bi\u0010jJ&\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010k\u001a\u000207H¦@¢\u0006\u0004\bl\u0010ZJ$\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\bH¦@¢\u0006\u0004\bm\u0010\fJ$\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020n0\bH¦@¢\u0006\u0004\bo\u0010\fJ$\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020p0\bH¦@¢\u0006\u0004\bq\u0010\f¨\u0006r"}, d2 = {"LJr/e;", "", "LQr/n;", "model", "Lkotlin/Result;", "", "j", "(LQr/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "LQr/o$a;", "models", "R", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/p;", "U", "LQr/q;", "A", "LQr/r;", "x", "", "id", "", "D", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Y", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "LKr/d;", "h0", "Luy0/g;", "c", "()Luy0/g;", "h", "T", "c0", "d", "b", "b0", "ids", "a0", "g", "(Ljava/util/List;)Luy0/g;", "Lkotlin/Pair;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "v", "e0", "LQr/w;", "Lcom/kakao/talk/core/user/domain/local/model/Relation;", "L", "H", "a", "(J)Luy0/g;", "d0", "e", "", "S", "F", "B", "I", "P", "s", "timeStamp", "i", "userIds", "g0", "accessPermit", "X", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "N", "isBrandNew", "t", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/j;", "profileFetchedUserUpdateModel", "K", "(LQr/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/l;", "profileSeenUserUpdateModel", "z", "(LQr/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contactName", "phoneticName", "y", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createdAt", "f", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFavorite", "G", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendNickname", "C", "isHidden", "E", "u", "O", "phoneNumber", "rawPhoneNumber", "Z", "", "relation", "W", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenToken", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSuspectedImposter", "f0", "w", "LQr/i;", "V", "LQr/h;", "J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e {
    Object A(List<UserAddOrUpdateModelFromChatInfo> list, Continuation<? super Result<Unit>> continuation);

    Object B(Continuation<? super Result<Unit>> continuation);

    Object C(long j, String str, Continuation<? super Result<Unit>> continuation);

    Object D(long j, Continuation<? super Result<String>> continuation);

    Object E(List<Long> list, boolean z, Continuation<? super Result<Unit>> continuation);

    Object F(long j, Continuation<? super Result<Boolean>> continuation);

    Object G(long j, boolean z, Continuation<? super Result<Unit>> continuation);

    Object H(long j, Continuation<? super Result<UserEntity>> continuation);

    Object I(Continuation<? super Result<Unit>> continuation);

    Object J(List<PartialUpdateNewBadgeUpdateAtModel> list, Continuation<? super Result<Unit>> continuation);

    Object K(ProfileFetchedUserUpdateModel profileFetchedUserUpdateModel, Continuation<? super Result<Unit>> continuation);

    Object L(List<Long> list, Continuation<? super Result<? extends List<? extends Pair<Long, ? extends w>>>> continuation);

    Object M(Continuation<? super Result<? extends List<Long>>> continuation);

    Object N(List<Long> list, Continuation<? super Result<Unit>> continuation);

    Object O(List<Long> list, long j, Continuation<? super Result<Unit>> continuation);

    Object P(List<Long> list, Continuation<? super Result<Unit>> continuation);

    Object Q(long j, long j2, Continuation<? super Result<Unit>> continuation);

    Object R(List<UserAddOrUpdateModel.User> list, Continuation<? super Result<Unit>> continuation);

    Object S(long j, Continuation<? super Result<Boolean>> continuation);

    Object T(Continuation<? super Result<? extends List<Long>>> continuation);

    Object U(List<UserAddOrUpdateModelFromChatData> list, Continuation<? super Result<Unit>> continuation);

    Object V(List<PartialUpdateUserModel> list, Continuation<? super Result<Unit>> continuation);

    Object W(List<Long> list, int i, Continuation<? super Result<Unit>> continuation);

    Object X(long j, String str, Continuation<? super Result<Unit>> continuation);

    Object Y(Continuation<? super Result<? extends List<Long>>> continuation);

    Object Z(long j, String str, String str2, Continuation<? super Result<Unit>> continuation);

    uy0.g<UserEntity> a(long id);

    Object a0(List<Long> list, Continuation<? super Result<? extends List<UserEntity>>> continuation);

    uy0.g<List<Long>> b();

    Object b0(long j, Continuation<? super Result<UserEntity>> continuation);

    uy0.g<List<UserEntity>> c();

    Object c0(Continuation<? super Result<? extends List<UserEntity>>> continuation);

    uy0.g<List<Long>> d();

    Object d0(List<Long> list, Continuation<? super Result<? extends List<UserEntity>>> continuation);

    uy0.g<List<UserEntity>> e(List<Long> ids);

    Object e0(Continuation<? super Result<? extends List<Long>>> continuation);

    Object f(List<Long> list, long j, Continuation<? super Result<Unit>> continuation);

    Object f0(long j, boolean z, Continuation<? super Result<Unit>> continuation);

    uy0.g<List<UserEntity>> g(List<Long> ids);

    Object g0(List<Long> list, Continuation<? super Result<Unit>> continuation);

    uy0.g<List<UserEntity>> h();

    Object h0(Continuation<? super Result<? extends List<UserEntity>>> continuation);

    Object i(long j, Continuation<? super Result<Unit>> continuation);

    Object j(UserAddModelFromExpertProfile userAddModelFromExpertProfile, Continuation<? super Result<Unit>> continuation);

    Object s(List<Long> list, Continuation<? super Result<? extends List<Long>>> continuation);

    Object t(List<Long> list, boolean z, Continuation<? super Result<Unit>> continuation);

    Object u(List<Long> list, long j, Continuation<? super Result<Unit>> continuation);

    Object v(List<Long> list, Continuation<? super Result<? extends List<? extends Pair<Long, ? extends HashSet<Long>>>>> continuation);

    Object w(List<Long> list, Continuation<? super Result<Unit>> continuation);

    Object x(List<UserAddOrUpdateModelFromMember> list, Continuation<? super Result<Unit>> continuation);

    Object y(long j, String str, String str2, Continuation<? super Result<Unit>> continuation);

    Object z(ProfileSeenUserUpdateModel profileSeenUserUpdateModel, Continuation<? super Result<Unit>> continuation);
}
