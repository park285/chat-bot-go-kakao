package Rr;

import Qr.PartialUpdateNewBadgeUpdateAtModel;
import Qr.PartialUpdateUserModel;
import Qr.ProfileFetchedUserUpdateModel;
import Qr.ProfileSeenUserUpdateModel;
import Qr.UserAddModelFromExpertProfile;
import Qr.UserAddOrUpdateModel;
import Qr.UserAddOrUpdateModelFromChatData;
import Qr.UserAddOrUpdateModelFromChatInfo;
import Qr.UserAddOrUpdateModelFromMember;
import Qr.m;
import Qr.w;
import com.kakao.talk.core.user.data.remote.model.DiffResponse;
import com.kakao.talk.core.user.data.remote.model.FriendByPhoneNumberResponse;
import com.kakao.talk.core.user.data.remote.model.FriendResponse;
import com.kakao.talk.core.user.data.remote.model.PurgeFriendResponse;
import com.kakao.talk.core.user.data.remote.model.SyncResponse;
import com.kakao.talk.core.user.data.remote.model.UploadContactsRequest;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import uy0.g;

/* JADX INFO: compiled from: UserRepositoryV2.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\t\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H¦@¢\u0006\u0004\b\t\u0010\u0007J\u001e\u0010\u000b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H¦@¢\u0006\u0004\b\u000b\u0010\u0007J\u001e\u0010\r\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H¦@¢\u0006\u0004\b\r\u0010\u0007J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b\u001b\u0010\u001aJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0002H¦@¢\u0006\u0004\b\u001d\u0010\u001aJ\u001b\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00020\u001eH&¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00020\u001eH&¢\u0006\u0004\b!\u0010 J\u001b\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00020\u001eH&¢\u0006\u0004\b\"\u0010 J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b#\u0010\u001aJ\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0002H¦@¢\u0006\u0004\b%\u0010\u001aJ\u001b\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00020\u001eH&¢\u0006\u0004\b&\u0010 J\u001b\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00020\u001eH&¢\u0006\u0004\b'\u0010 J\u001a\u0010(\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\b(\u0010\u0018J$\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b*\u0010\u0007J)\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00020\u001e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H&¢\u0006\u0004\b+\u0010,J>\u00100\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0014\u0018\u00010.j\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001`/0-2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b0\u0010\u0007J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b1\u0010\u001aJ4\u00105\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0014\u0012\b\u0012\u000603j\u0002`4020\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b5\u0010\u0007J\u001a\u00106\u001a\u0004\u0018\u00010$2\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\b6\u0010\u0018J\u001f\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\u001e2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b7\u00108J$\u00109\u001a\b\u0012\u0004\u0012\u00020$0\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b9\u0010\u0007J)\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u00020\u001e2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H&¢\u0006\u0004\b:\u0010,J\u0018\u0010;\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\b;\u0010\u0018J\u001a\u0010<\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\b<\u0010\u0018J\u001a\u0010=\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\b=\u0010\u0018J\u001e\u0010?\u001a\u00020\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020>0\u0002H¦@¢\u0006\u0004\b?\u0010\u0007J\u001e\u0010A\u001a\u00020\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020@0\u0002H¦@¢\u0006\u0004\bA\u0010\u0007J\u0010\u0010B\u001a\u00020\u0005H¦@¢\u0006\u0004\bB\u0010\u001aJ\u0010\u0010C\u001a\u00020\u0005H¦@¢\u0006\u0004\bC\u0010\u001aJ\u001e\u0010D\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\bD\u0010\u0007J*\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00020\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\bE\u0010\u0007J>\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u00102\u0006\u0010F\u001a\u00020\u00162\u0006\u0010G\u001a\u00020\u00162\u0006\u0010H\u001a\u00020\u00162\u0006\u0010I\u001a\u00020\u00162\u0006\u0010J\u001a\u00020\u0016H¦@¢\u0006\u0004\bL\u0010MJ\u001e\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\bN\u0010\u0018JL\u0010T\u001a\b\u0012\u0004\u0012\u00020S0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010O\u001a\u00020\u00162\u0006\u0010J\u001a\u00020\u00162\b\u0010P\u001a\u0004\u0018\u00010\u00162\b\u0010Q\u001a\u0004\u0018\u00010\u00142\b\u0010R\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0004\bT\u0010UJ$\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140VH¦@¢\u0006\u0004\bW\u0010XJ\u001e\u0010\\\u001a\b\u0012\u0004\u0012\u00020[0\u00102\u0006\u0010Z\u001a\u00020YH¦@¢\u0006\u0004\b\\\u0010]J$\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b_\u0010\u0007J$\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\b`\u0010\u0007J$\u0010b\u001a\b\u0012\u0004\u0012\u00020a0\u00102\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\bb\u0010\u0007J\u001e\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\bc\u0010\u0018J\u001e\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0004\bd\u0010\u0018J(\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010e\u001a\u0004\u0018\u00010\u00162\u0006\u0010g\u001a\u00020fH¦@¢\u0006\u0004\bh\u0010iJ(\u0010l\u001a\b\u0012\u0004\u0012\u00020k0\u00102\b\u0010e\u001a\u0004\u0018\u00010\u00162\u0006\u0010j\u001a\u00020\u0014H¦@¢\u0006\u0004\bl\u0010mJ\u001e\u0010n\u001a\u00020\u00052\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\bn\u0010\u0007J\u0018\u0010p\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u0014H¦@¢\u0006\u0004\bp\u0010\u0018J\"\u0010q\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010P\u001a\u0004\u0018\u00010\u0016H¦@¢\u0006\u0004\bq\u0010rJ\u001e\u0010s\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0004\bs\u0010\u0007J&\u0010u\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010t\u001a\u00020\u0005H¦@¢\u0006\u0004\bu\u0010vJ,\u0010y\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010w\u001a\u0004\u0018\u00010\u00162\b\u0010x\u001a\u0004\u0018\u00010\u0016H¦@¢\u0006\u0004\by\u0010zJ&\u0010|\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010{\u001a\u00020\u0014H¦@¢\u0006\u0004\b|\u0010}J!\u0010\u007f\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010~\u001a\u00020\u0005H¦@¢\u0006\u0005\b\u007f\u0010\u0080\u0001J%\u0010\u0082\u0001\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0016H¦@¢\u0006\u0005\b\u0082\u0001\u0010rJ)\u0010\u0084\u0001\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0007\u0010\u0083\u0001\u001a\u00020\u0005H¦@¢\u0006\u0005\b\u0084\u0001\u0010vJ(\u0010\u0085\u0001\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010o\u001a\u00020\u0014H¦@¢\u0006\u0005\b\u0085\u0001\u0010}J(\u0010\u0086\u0001\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\u0006\u0010o\u001a\u00020\u0014H¦@¢\u0006\u0005\b\u0086\u0001\u0010}J/\u0010\u0088\u0001\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010I\u001a\u0004\u0018\u00010\u00162\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0016H¦@¢\u0006\u0005\b\u0088\u0001\u0010zJ$\u0010\u008a\u0001\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0007\u0010\u0089\u0001\u001a\u00020\u0014H¦@¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J$\u0010\u008d\u0001\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\u0007\u0010\u008c\u0001\u001a\u00020\u0005H¦@¢\u0006\u0006\b\u008d\u0001\u0010\u0080\u0001J \u0010\u008e\u0001\u001a\u00020\u00112\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0005\b\u008e\u0001\u0010\u0007J \u0010\u008f\u0001\u001a\u00020\u00052\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002H¦@¢\u0006\u0005\b\u008f\u0001\u0010\u0007J\u001d\u0010\u0092\u0001\u001a\u00020\u00112\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001H¦@¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001d\u0010\u0096\u0001\u001a\u00020\u00112\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H¦@¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001¨\u0006\u0098\u0001"}, d2 = {"LRr/c;", "", "", "LQr/o;", "models", "", "G", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/p;", "P", "LQr/q;", "Y", "LQr/r;", "o", "LQr/n;", "model", "Lkotlin/Result;", "", "j", "(LQr/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "", "n0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "LQr/m$a;", "J", "Luy0/g;", "c", "()Luy0/g;", "e0", "h", "q", "LQr/m;", "R", "d", "b", "f", "ids", "n", "g", "(Ljava/util/List;)Luy0/g;", "", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "i0", "r", "Lkotlin/Pair;", "LQr/w;", "Lcom/kakao/talk/core/user/domain/local/model/Relation;", "M", "z", "a", "(J)Luy0/g;", "D", "e", "l0", "E", "B", "LQr/i;", "g0", "LQr/h;", "h0", "Z", "X", "V", "s", "friendName", "iso", "countryCode", "phoneNumber", "referrer", "Lcom/kakao/talk/core/user/data/remote/model/FriendByPhoneNumberResponse;", "T", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O", "pa", "accessPermit", "chatId", "isRiskAware", "Lcom/kakao/talk/core/user/data/remote/model/FriendResponse;", "c0", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "K", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LMr/a;", "diffParams", "Lcom/kakao/talk/core/user/data/remote/model/DiffResponse;", "S", "(LMr/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userIds", "N", "a0", "Lcom/kakao/talk/core/user/data/remote/model/PurgeFriendResponse;", "L", "f0", "U", "priorityLevel", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;", "param", "Q", "(Ljava/lang/String;Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "since", "Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;", "d0", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "timeStamp", "y", "I", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "isBrandNew", "m", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contactName", "phoneticName", "C", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createdAt", "l", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFavorite", "H", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendNickname", "k", "isHidden", "A", "t", "F", "rawPhoneNumber", "p", "screenToken", "i", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSuspectedImposter", "j0", "m0", "w", "LQr/j;", "profileFetchedUserUpdateModel", "b0", "(LQr/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/l;", "profileSeenUserUpdateModel", "k0", "(LQr/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c {
    Object A(List<Long> list, boolean z, Continuation<? super Boolean> continuation);

    Object B(long j, Continuation<? super Boolean> continuation);

    Object C(long j, String str, String str2, Continuation<? super Boolean> continuation);

    Object D(List<Long> list, Continuation<? super List<? extends m>> continuation);

    Object E(long j, Continuation<? super Boolean> continuation);

    Object F(List<Long> list, long j, Continuation<? super Boolean> continuation);

    Object G(List<UserAddOrUpdateModel> list, Continuation<? super Boolean> continuation);

    Object H(long j, boolean z, Continuation<? super Boolean> continuation);

    Object I(long j, String str, Continuation<? super Boolean> continuation);

    Object J(Continuation<? super List<m.Friend>> continuation);

    Object K(Set<Long> set, Continuation<? super Result<Unit>> continuation);

    Object L(List<Long> list, Continuation<? super Result<PurgeFriendResponse>> continuation);

    Object M(List<Long> list, Continuation<? super List<? extends Pair<Long, ? extends w>>> continuation);

    Object N(List<Long> list, Continuation<? super Result<Unit>> continuation);

    Object O(long j, Continuation<? super Result<Unit>> continuation);

    Object P(List<UserAddOrUpdateModelFromChatData> list, Continuation<? super Boolean> continuation);

    Object Q(String str, UploadContactsRequest uploadContactsRequest, Continuation<? super Result<Unit>> continuation);

    Object R(Continuation<? super List<? extends m>> continuation);

    Object S(Mr.a aVar, Continuation<? super Result<DiffResponse>> continuation);

    Object T(String str, String str2, String str3, String str4, String str5, Continuation<? super Result<FriendByPhoneNumberResponse>> continuation);

    Object U(long j, Continuation<? super Result<Unit>> continuation);

    Object V(List<Long> list, Continuation<? super Boolean> continuation);

    Object W(Continuation<? super List<Long>> continuation);

    Object X(Continuation<? super Boolean> continuation);

    Object Y(List<UserAddOrUpdateModelFromChatInfo> list, Continuation<? super Boolean> continuation);

    Object Z(Continuation<? super Boolean> continuation);

    g<m> a(long id);

    Object a0(List<Long> list, Continuation<? super Result<Unit>> continuation);

    g<List<Long>> b();

    Object b0(ProfileFetchedUserUpdateModel profileFetchedUserUpdateModel, Continuation<? super Unit> continuation);

    g<List<m.Friend>> c();

    Object c0(long j, String str, String str2, String str3, Long l, Boolean bool, Continuation<? super Result<? extends FriendResponse>> continuation);

    g<List<Long>> d();

    Object d0(String str, long j, Continuation<? super Result<SyncResponse>> continuation);

    g<List<m>> e(List<Long> ids);

    g<List<m.Friend>> e0();

    Object f(long j, Continuation<? super m.Friend> continuation);

    Object f0(long j, Continuation<? super Result<Unit>> continuation);

    g<List<m.Friend>> g(List<Long> ids);

    Object g0(List<PartialUpdateUserModel> list, Continuation<? super Unit> continuation);

    g<List<m.Friend>> h();

    Object h0(List<PartialUpdateNewBadgeUpdateAtModel> list, Continuation<? super Unit> continuation);

    Object i(long j, long j2, Continuation<? super Boolean> continuation);

    Object i0(List<Long> list, Continuation<? super Map<Long, ? extends HashSet<Long>>> continuation);

    Object j(UserAddModelFromExpertProfile userAddModelFromExpertProfile, Continuation<? super Result<Unit>> continuation);

    Object j0(long j, boolean z, Continuation<? super Boolean> continuation);

    Object k(long j, String str, Continuation<? super Boolean> continuation);

    Object k0(ProfileSeenUserUpdateModel profileSeenUserUpdateModel, Continuation<? super Unit> continuation);

    Object l(List<Long> list, long j, Continuation<? super Boolean> continuation);

    Object l0(long j, Continuation<? super Boolean> continuation);

    Object m(List<Long> list, boolean z, Continuation<? super Boolean> continuation);

    Object m0(List<Long> list, Continuation<? super Unit> continuation);

    Object n(List<Long> list, Continuation<? super List<m.Friend>> continuation);

    Object n0(long j, Continuation<? super String> continuation);

    Object o(List<UserAddOrUpdateModelFromMember> list, Continuation<? super Boolean> continuation);

    Object p(long j, String str, String str2, Continuation<? super Boolean> continuation);

    Object q(Continuation<? super List<Long>> continuation);

    Object r(Continuation<? super List<Long>> continuation);

    Object s(List<Long> list, Continuation<? super Result<? extends List<Long>>> continuation);

    Object t(List<Long> list, long j, Continuation<? super Boolean> continuation);

    Object u(List<Long> list, Continuation<? super Unit> continuation);

    Object v(List<Long> list, Continuation<? super Boolean> continuation);

    Object w(List<Long> list, Continuation<? super Boolean> continuation);

    Object x(Continuation<? super List<Long>> continuation);

    Object y(long j, Continuation<? super Boolean> continuation);

    Object z(long j, Continuation<? super m> continuation);
}
