package Ir;

import Kr.UserEntity;
import Qr.PartialUpdateNewBadgeUpdateAtModel;
import Qr.PartialUpdateUserModel;
import Qr.UserAddOrUpdateModel;
import Qr.UserAddOrUpdateModelFromChatData;
import Qr.UserAddOrUpdateModelFromChatInfo;
import Qr.UserAddOrUpdateModelFromMember;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: UserDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b[\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0097@¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\t\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0097@¢\u0006\u0004\b\t\u0010\u0007J\u001e\u0010\u000b\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H\u0097@¢\u0006\u0004\b\u000b\u0010\u0007J\u001e\u0010\r\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H\u0097@¢\u0006\u0004\b\r\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u0005H§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b\u0012\u0010\u0007J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H\u0097@¢\u0006\u0004\b\u0013\u0010\u0007J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0010H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b\u0018\u0010\u000fJ\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002H§@¢\u0006\u0004\b\u001a\u0010\u000fJ\u001b\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00020\u001bH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00020\u001bH'¢\u0006\u0004\b\u001e\u0010\u001dJ\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010 \u001a\u00020\u001fH§@¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002H§@¢\u0006\u0004\b#\u0010\u000fJ\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002H'¢\u0006\u0004\b$\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b&\u0010\u000fJ\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002H§@¢\u0006\u0004\b'\u0010\u000fJ\u001b\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00020\u001bH'¢\u0006\u0004\b(\u0010\u001dJ\u001b\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00020\u001bH'¢\u0006\u0004\b)\u0010\u001dJ\u001a\u0010*\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u0010H§@¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u0010H'¢\u0006\u0004\b,\u0010-J$\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b.\u0010\u0007J)\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00020\u001b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H'¢\u0006\u0004\b/\u00100J$\u00102\u001a\b\u0012\u0004\u0012\u0002010\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b2\u0010\u0007J\u0019\u00104\u001a\u0004\u0018\u00010\u00102\u0006\u00103\u001a\u00020\u0010H'¢\u0006\u0004\b4\u00105J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b6\u0010\u000fJ$\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b8\u0010\u0007J\u001a\u00109\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u0010H§@¢\u0006\u0004\b9\u0010+J\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001b2\u0006\u0010\u0014\u001a\u00020\u0010H'¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u0004\u0018\u00010\u00102\u0006\u00103\u001a\u00020\u0010H'¢\u0006\u0004\b<\u00105J*\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100>2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b?\u0010\u0007J$\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\b@\u0010\u0007J\u0019\u0010A\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u0010H'¢\u0006\u0004\bA\u0010-J$\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\bB\u0010\u0007J)\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00020\u001b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H'¢\u0006\u0004\bC\u00100J#\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00190\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H'¢\u0006\u0004\bD\u0010EJ$\u0010H\u001a\u00020\u00052\u0012\u0010G\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190F\"\u00020\u0019H§@¢\u0006\u0004\bH\u0010IJ#\u0010J\u001a\u00020\u00052\u0012\u0010G\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190F\"\u00020\u0019H'¢\u0006\u0004\bJ\u0010KJ$\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\bL\u0010\u0007J\u001a\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010\u0014\u001a\u00020\u0010H§@¢\u0006\u0004\bN\u0010+J\u001a\u0010O\u001a\u0004\u0018\u00010M2\u0006\u0010\u0014\u001a\u00020\u0010H§@¢\u0006\u0004\bO\u0010+J\u0010\u0010P\u001a\u00020\u0005H§@¢\u0006\u0004\bP\u0010\u000fJ\u001e\u0010Q\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\bQ\u0010\u0007J\u001e\u0010S\u001a\u00020\u00052\f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\bS\u0010\u0007J\u0018\u0010U\u001a\u00020\u00052\u0006\u0010T\u001a\u00020\u0010H§@¢\u0006\u0004\bU\u0010+J\"\u0010W\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010V\u001a\u0004\u0018\u00010\u0015H§@¢\u0006\u0004\bW\u0010XJ\u001e\u0010Y\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0004\bY\u0010\u0007J&\u0010[\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010Z\u001a\u00020MH§@¢\u0006\u0004\b[\u0010\\J,\u0010_\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010]\u001a\u0004\u0018\u00010\u00152\b\u0010^\u001a\u0004\u0018\u00010\u0015H§@¢\u0006\u0004\b_\u0010`J!\u0010b\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010a\u001a\u0004\u0018\u00010\u0015H'¢\u0006\u0004\bb\u0010cJ&\u0010e\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010d\u001a\u00020\u0010H§@¢\u0006\u0004\be\u0010fJ \u0010h\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010g\u001a\u00020MH§@¢\u0006\u0004\bh\u0010iJ\"\u0010k\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010j\u001a\u0004\u0018\u00010\u0015H§@¢\u0006\u0004\bk\u0010XJ!\u0010m\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010l\u001a\u0004\u0018\u00010\u0015H'¢\u0006\u0004\bm\u0010cJ&\u0010o\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010n\u001a\u00020MH§@¢\u0006\u0004\bo\u0010\\J\"\u0010q\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010p\u001a\u0004\u0018\u00010\u0015H§@¢\u0006\u0004\bq\u0010XJ&\u0010s\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010r\u001a\u00020\u0010H§@¢\u0006\u0004\bs\u0010fJ&\u0010t\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010r\u001a\u00020\u0010H§@¢\u0006\u0004\bt\u0010fJ!\u0010v\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010u\u001a\u0004\u0018\u00010\u0015H'¢\u0006\u0004\bv\u0010cJ,\u0010y\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010w\u001a\u0004\u0018\u00010\u00152\b\u0010x\u001a\u0004\u0018\u00010\u0015H§@¢\u0006\u0004\by\u0010`J!\u0010{\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010z\u001a\u0004\u0018\u00010\u0015H'¢\u0006\u0004\b{\u0010cJ&\u0010|\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010 \u001a\u00020\u001fH§@¢\u0006\u0004\b|\u0010}J!\u0010\u007f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010~\u001a\u00020\u0010H§@¢\u0006\u0005\b\u007f\u0010\u0080\u0001J#\u0010\u0082\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0007\u0010\u0081\u0001\u001a\u00020MH§@¢\u0006\u0005\b\u0082\u0001\u0010iJ \u0010\u0083\u0001\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H§@¢\u0006\u0005\b\u0083\u0001\u0010\u0007J \u0010\u0084\u0001\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H\u0097@¢\u0006\u0005\b\u0084\u0001\u0010\u0007J \u0010\u0085\u0001\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0097@¢\u0006\u0005\b\u0085\u0001\u0010\u0007J \u0010\u0086\u0001\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H\u0097@¢\u0006\u0005\b\u0086\u0001\u0010\u0007J \u0010\u0087\u0001\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\n0\u0002H\u0097@¢\u0006\u0005\b\u0087\u0001\u0010\u0007Jc\u0010\u008b\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0007\u0010\u0089\u0001\u001a\u00020M2\u0007\u0010\u008a\u0001\u001a\u00020\u00152\b\u0010V\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u0081\u0001\u001a\u00020M2\b\u0010p\u001a\u0004\u0018\u00010\u0015H§@¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001JÀ\u0001\u0010\u0094\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00102\u0007\u0010\u0088\u0001\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0007\u0010\u0089\u0001\u001a\u00020M2\u0007\u0010\u008d\u0001\u001a\u00020M2\u0007\u0010\u008a\u0001\u001a\u00020\u00152\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00152\u0006\u0010~\u001a\u00020\u00102\b\u0010z\u001a\u0004\u0018\u00010\u00152\b\u0010l\u001a\u0004\u0018\u00010\u00152\b\u0010u\u001a\u0004\u0018\u00010\u00152\u0006\u0010w\u001a\u00020\u00152\u0007\u0010\u008f\u0001\u001a\u00020M2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u0091\u0001\u001a\u00020M2\u0007\u0010\u0092\u0001\u001a\u00020M2\u0007\u0010\u0081\u0001\u001a\u00020M2\u0007\u0010\u0093\u0001\u001a\u00020MH§@¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001Jz\u0010\u009b\u0001\u001a\u00020\u00052\u0007\u0010\u0096\u0001\u001a\u00020\u00102\u0007\u0010\u0097\u0001\u001a\u00020\u00152\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00152\b\u0010z\u001a\u0004\u0018\u00010\u00152\b\u0010l\u001a\u0004\u0018\u00010\u00152\b\u0010u\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u0098\u0001\u001a\u00020M2\u0007\u0010\u008f\u0001\u001a\u00020M2\u0006\u0010~\u001a\u00020\u00102\u0007\u0010\u0099\u0001\u001a\u00020M2\u0007\u0010\u009a\u0001\u001a\u00020MH§@¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J.\u0010\u009f\u0001\u001a\u00020\u00052\u0007\u0010\u0096\u0001\u001a\u00020\u00102\u0007\u0010\u009d\u0001\u001a\u00020\u00102\u0007\u0010\u009e\u0001\u001a\u00020MH§@¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J#\u0010¡\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0007\u0010\u008a\u0001\u001a\u00020\u0015H§@¢\u0006\u0005\b¡\u0001\u0010XJ$\u0010¢\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010z\u001a\u0004\u0018\u00010\u0015H§@¢\u0006\u0005\b¢\u0001\u0010XJ.\u0010£\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\b\u0010a\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u008d\u0001\u001a\u00020MH§@¢\u0006\u0006\b£\u0001\u0010¤\u0001J'\u0010¦\u0001\u001a\u00020\u001f2\u0013\u0010¥\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190F\"\u00020\u0019H§@¢\u0006\u0005\b¦\u0001\u0010IJ'\u0010§\u0001\u001a\u00020\u001f2\u0013\u0010¥\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190F\"\u00020\u0019H'¢\u0006\u0006\b§\u0001\u0010¨\u0001J)\u0010ª\u0001\u001a\u00020\u00052\u0014\u0010\u0004\u001a\u000b\u0012\u0007\b\u0001\u0012\u00030©\u00010F\"\u00030©\u0001H\u0097@¢\u0006\u0006\bª\u0001\u0010«\u0001J)\u0010\u00ad\u0001\u001a\u00020\u00052\u0014\u0010\u0004\u001a\u000b\u0012\u0007\b\u0001\u0012\u00030¬\u00010F\"\u00030¬\u0001H\u0097@¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J_\u0010¯\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0007\u0010\u0097\u0001\u001a\u00020\u00152\b\u0010j\u001a\u0004\u0018\u00010\u00152\b\u0010z\u001a\u0004\u0018\u00010\u00152\b\u0010l\u001a\u0004\u0018\u00010\u00152\b\u0010u\u001a\u0004\u0018\u00010\u00152\b\u0010V\u001a\u0004\u0018\u00010\u00152\u0007\u0010\u0098\u0001\u001a\u00020MH§@¢\u0006\u0006\b¯\u0001\u0010°\u0001J$\u0010²\u0001\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00102\u0007\u0010±\u0001\u001a\u00020\u0010H§@¢\u0006\u0006\b²\u0001\u0010\u0080\u0001¨\u0006³\u0001"}, d2 = {"LIr/j;", "", "", "LQr/r;", "models", "", "o", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/q;", "w0", "LQr/p;", "N", "LQr/o$a;", "G", "o0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ids", "j", "g0", "id", "", "S", "(J)Ljava/lang/String;", "x", "LKr/d;", "J", "Luy0/g;", "c", "()Luy0/g;", "h", "", "relation", "c0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E0", "C0", "()Ljava/util/List;", "q", "B0", "d", "b", "f", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L", "(J)LKr/d;", "n", "g", "(Ljava/util/List;)Luy0/g;", "LIr/f;", "P", "accountId", "A0", "(J)Ljava/lang/Long;", "r", "LIr/g;", "D0", "z", "a", "(J)Luy0/g;", "p0", "accountIds", "", "r0", "M", "v0", "D", "e", "a0", "(Ljava/util/List;)Ljava/util/List;", "", "entities", "T", "([LKr/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b0", "([LKr/d;)V", "e0", "", "E", "B", "q0", "n0", "userIds", "v", "stamp", "y", "accessPermit", "I", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "brandNew", "m", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contactName", "phoneticName", "C", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countryIso", "h0", "(JLjava/lang/String;)V", "createdAt", "l", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFavorite", "H", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendNickname", "k", "fullProfileImageUrl", "X", "isHidden", "A", "involvedChatIds", "y0", "timeStamp", "t", "F", "originalProfileImageUrl", "l0", "phoneNumber", "rawPhoneNumber", "p", "profileImageUrl", "m0", "R", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenToken", "i", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suspectedImpostor", "s0", "w", "t0", "z0", "x0", "Z", "userType", "suspended", "nickName", "Q", "(JJIIZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "memorial", "statusMessage", "verifiedCreator", "friendNickName", "favorite", "hidden", "purged", "u0", "(JJIIZZLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userId", "nickname", "isMemorial", "isSuspended", "isSuspectedImpostor", "O", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZJZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newBadgeSeenAt", "isBrandNew", "U", "(JJZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "V", "f0", "d0", "(JLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entity", "K", "W", "([LKr/d;)I", "LQr/i;", "k0", "([LQr/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/h;", "Y", "([LQr/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i0", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newBadgeUpdatedAt", "j0", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface j {

    /* JADX INFO: compiled from: UserDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a {

        /* JADX INFO: renamed from: Ir.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {94, 112, 115}, m = "addOrUpdateUserFromChatData")
        public static final class C0054a extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public C0054a(Continuation<? super C0054a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.a(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {64, 85, 88}, m = "addOrUpdateUserFromChatInfo")
        public static final class b extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.b(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {121, 155, 158}, m = "addOrUpdateUsers")
        public static final class c extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public c(Continuation<? super c> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.c(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {28, 55, 58}, m = "addOrUpdateUsersFromMember")
        public static final class d extends ContinuationImpl {
            public Object C;
            public Object D;
            public /* synthetic */ Object E;
            public int F;

            public d(Continuation<? super d> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.E = obj;
                this.F |= Integer.MIN_VALUE;
                return a.d(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {173, 175}, m = "deleteUsersIfNotInvolvedChat")
        public static final class e extends ContinuationImpl {
            public Object C;
            public /* synthetic */ Object D;
            public int E;

            public e(Continuation<? super e> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.D = obj;
                this.E |= Integer.MIN_VALUE;
                return a.e(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {674}, m = "partialUpdateNewBadgeUpdatedAt")
        public static final class f extends ContinuationImpl {
            public Object C;
            public Object D;
            public int E;
            public int F;
            public /* synthetic */ Object G;
            public int H;

            public f(Continuation<? super f> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.G = obj;
                this.H |= Integer.MIN_VALUE;
                return a.f(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {658}, m = "partialUpdateUsers")
        public static final class g extends ContinuationImpl {
            public Object C;
            public Object D;
            public int E;
            public int F;
            public /* synthetic */ Object G;
            public int H;

            public g(Continuation<? super g> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.G = obj;
                this.H |= Integer.MIN_VALUE;
                return a.g(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {442, 464}, m = "updateUsers")
        public static final class h extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public /* synthetic */ Object F;
            public int G;

            public h(Continuation<? super h> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.F = obj;
                this.G |= Integer.MIN_VALUE;
                return a.h(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {512, 513}, m = "updateUsersFromChatData")
        public static final class i extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public /* synthetic */ Object F;
            public int G;

            public i(Continuation<? super i> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.F = obj;
                this.G |= Integer.MIN_VALUE;
                return a.i(null, null, this);
            }
        }

        /* JADX INFO: renamed from: Ir.j$a$j, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {501, 502, 504}, m = "updateUsersFromChatInfo")
        public static final class C0055j extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public /* synthetic */ Object F;
            public int G;

            public C0055j(Continuation<? super C0055j> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.F = obj;
                this.G |= Integer.MIN_VALUE;
                return a.j(null, null, this);
            }
        }

        /* JADX INFO: compiled from: UserDao.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.user.data.local.dao.UserDao$DefaultImpls", f = "UserDao.kt", l = {472}, m = "updateUsersFromMember")
        public static final class k extends ContinuationImpl {
            public Object C;
            public Object D;
            public Object E;
            public /* synthetic */ Object F;
            public int G;

            public k(Continuation<? super k> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.F = obj;
                this.G |= Integer.MIN_VALUE;
                return a.k(null, null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x0156, code lost:
        
            if (r0.Z(r8, r3) == r4) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x014b  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object a(Ir.j r47, java.util.List<Qr.UserAddOrUpdateModelFromChatData> r48, kotlin.coroutines.Continuation<? super kotlin.Unit> r49) {
            /*
                Method dump skipped, instruction units count: 351
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.a(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x016a, code lost:
        
            if (r0.x0(r8, r3) == r4) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0160  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0170  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object b(Ir.j r48, java.util.List<Qr.UserAddOrUpdateModelFromChatInfo> r49, kotlin.coroutines.Continuation<? super kotlin.Unit> r50) {
            /*
                Method dump skipped, instruction units count: 371
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.b(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x018d, code lost:
        
            if (r0.t0(r8, r3) == r4) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0183  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object c(Ir.j r48, java.util.List<Qr.UserAddOrUpdateModel.User> r49, kotlin.coroutines.Continuation<? super kotlin.Unit> r50) {
            /*
                Method dump skipped, instruction units count: 406
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.c(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x018d, code lost:
        
            if (r0.z0(r8, r3) == r4) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0183  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object d(Ir.j r48, java.util.List<Qr.UserAddOrUpdateModelFromMember> r49, kotlin.coroutines.Continuation<? super kotlin.Unit> r50) {
            /*
                Method dump skipped, instruction units count: 406
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.d(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object e(Ir.j r5, java.util.List<java.lang.Long> r6, kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r7) {
            /*
                boolean r0 = r7 instanceof Ir.j.a.e
                if (r0 == 0) goto L13
                r0 = r7
                Ir.j$a$e r0 = (Ir.j.a.e) r0
                int r1 = r0.E
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.E = r1
                goto L18
            L13:
                Ir.j$a$e r0 = new Ir.j$a$e
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.D
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.E
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r5 = r0.C
                java.util.List r5 = (java.util.List) r5
                kotlin.ResultKt.b(r7)
                return r5
            L30:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L38:
                java.lang.Object r5 = r0.C
                Ir.j r5 = (Ir.j) r5
                kotlin.ResultKt.b(r7)
                goto L4e
            L40:
                kotlin.ResultKt.b(r7)
                r0.C = r5
                r0.E = r4
                java.lang.Object r7 = r5.M(r6, r0)
                if (r7 != r1) goto L4e
                goto L63
            L4e:
                java.util.List r7 = (java.util.List) r7
                r6 = r7
                java.util.Collection r6 = (java.util.Collection) r6
                boolean r6 = r6.isEmpty()
                if (r6 != 0) goto L64
                r0.C = r7
                r0.E = r3
                java.lang.Object r5 = r5.j(r7, r0)
                if (r5 != r1) goto L64
            L63:
                return r1
            L64:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.e(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0063 -> B:19:0x0066). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object f(Ir.j r10, Qr.PartialUpdateNewBadgeUpdateAtModel[] r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
            /*
                boolean r0 = r12 instanceof Ir.j.a.f
                if (r0 == 0) goto L13
                r0 = r12
                Ir.j$a$f r0 = (Ir.j.a.f) r0
                int r1 = r0.H
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.H = r1
                goto L18
            L13:
                Ir.j$a$f r0 = new Ir.j$a$f
                r0.<init>(r12)
            L18:
                java.lang.Object r12 = r0.G
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.H
                r3 = 1
                if (r2 == 0) goto L3f
                if (r2 != r3) goto L37
                int r10 = r0.F
                int r11 = r0.E
                java.lang.Object r2 = r0.D
                Qr.h[] r2 = (Qr.PartialUpdateNewBadgeUpdateAtModel[]) r2
                java.lang.Object r4 = r0.C
                Ir.j r4 = (Ir.j) r4
                kotlin.ResultKt.b(r12)
                r9 = r0
                r12 = r2
                goto L66
            L37:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L3f:
                kotlin.ResultKt.b(r12)
                int r12 = r11.length
                r2 = 0
                r4 = r10
                r10 = r12
                r9 = r0
                r12 = r11
                r11 = r2
            L49:
                if (r11 >= r10) goto L68
                r0 = r12[r11]
                long r5 = r0.getId()
                long r7 = r0.getNewBadgeUpdatedAt()
                r9.C = r4
                r9.D = r12
                r9.E = r11
                r9.F = r10
                r9.H = r3
                java.lang.Object r0 = r4.j0(r5, r7, r9)
                if (r0 != r1) goto L66
                return r1
            L66:
                int r11 = r11 + r3
                goto L49
            L68:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.f(Ir.j, Qr.h[], kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0088 -> B:20:0x008a). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object g(Ir.j r17, Qr.PartialUpdateUserModel[] r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
            /*
                r0 = r19
                boolean r1 = r0 instanceof Ir.j.a.g
                if (r1 == 0) goto L15
                r1 = r0
                Ir.j$a$g r1 = (Ir.j.a.g) r1
                int r2 = r1.H
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r2 & r3
                if (r4 == 0) goto L15
                int r2 = r2 - r3
                r1.H = r2
                goto L1a
            L15:
                Ir.j$a$g r1 = new Ir.j$a$g
                r1.<init>(r0)
            L1a:
                java.lang.Object r0 = r1.G
                java.lang.Object r2 = rx0.a.f()
                int r3 = r1.H
                r4 = 1
                if (r3 == 0) goto L41
                if (r3 != r4) goto L39
                int r3 = r1.F
                int r5 = r1.E
                java.lang.Object r6 = r1.D
                Qr.i[] r6 = (Qr.PartialUpdateUserModel[]) r6
                java.lang.Object r7 = r1.C
                Ir.j r7 = (Ir.j) r7
                kotlin.ResultKt.b(r0)
                r0 = r6
                r6 = r7
                goto L8a
            L39:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L41:
                kotlin.ResultKt.b(r0)
                r0 = r18
                int r3 = r0.length
                r5 = 0
                r6 = r17
            L4a:
                if (r5 >= r3) goto L8c
                r7 = r0[r5]
                r9 = r7
                long r7 = r9.getId()
                r10 = r9
                java.lang.String r9 = r10.getNickname()
                r11 = r10
                java.lang.String r10 = r11.getFriendNickname()
                r12 = r11
                java.lang.String r11 = r12.getProfileImageUrl()
                r13 = r12
                java.lang.String r12 = r13.getFullProfileImageUrl()
                r14 = r13
                java.lang.String r13 = r14.getOriginalProfileImageUrl()
                r15 = r14
                java.lang.String r14 = r15.getAccessPermit()
                boolean r15 = r15.getIsMemorial()
                r1.C = r6
                r1.D = r0
                r1.E = r5
                r1.F = r3
                r1.H = r4
                r16 = r1
                java.lang.Object r1 = r6.i0(r7, r9, r10, r11, r12, r13, r14, r15, r16)
                if (r1 != r2) goto L88
                return r2
            L88:
                r1 = r16
            L8a:
                int r5 = r5 + r4
                goto L4a
            L8c:
                kotlin.Unit r0 = kotlin.Unit.a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.g(Ir.j, Qr.i[], kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x005f A[PHI: r0 r1 r6
          0x005f: PHI (r0v6 java.util.Iterator) = (r0v4 java.util.Iterator), (r0v5 java.util.Iterator), (r0v8 java.util.Iterator) binds: [B:16:0x0052, B:24:0x00d0, B:29:0x00f3] A[DONT_GENERATE, DONT_INLINE]
          0x005f: PHI (r1v4 Ir.j$a$h) = (r1v2 Ir.j$a$h), (r1v3 Ir.j$a$h), (r1v7 Ir.j$a$h) binds: [B:16:0x0052, B:24:0x00d0, B:29:0x00f3] A[DONT_GENERATE, DONT_INLINE]
          0x005f: PHI (r6v2 Ir.j) = (r6v0 Ir.j), (r6v1 Ir.j), (r6v3 Ir.j) binds: [B:16:0x0052, B:24:0x00d0, B:29:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00f6  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00d0 -> B:17:0x005f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00f2 -> B:29:0x00f3). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object h(Ir.j r30, java.util.List<Qr.UserAddOrUpdateModel.User> r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) {
            /*
                Method dump skipped, instruction units count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.h(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0095 -> B:17:0x0058). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object i(Ir.j r8, java.util.List<Qr.UserAddOrUpdateModelFromChatData> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            /*
                boolean r0 = r10 instanceof Ir.j.a.i
                if (r0 == 0) goto L13
                r0 = r10
                Ir.j$a$i r0 = (Ir.j.a.i) r0
                int r1 = r0.G
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.G = r1
                goto L18
            L13:
                Ir.j$a$i r0 = new Ir.j$a$i
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.F
                java.lang.Object r1 = rx0.a.f()
                int r2 = r0.G
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L4f
                if (r2 == r4) goto L3f
                if (r2 != r3) goto L37
                java.lang.Object r8 = r0.D
                java.util.Iterator r8 = (java.util.Iterator) r8
                java.lang.Object r9 = r0.C
                Ir.j r9 = (Ir.j) r9
                kotlin.ResultKt.b(r10)
                r7 = r9
                r9 = r8
                r8 = r7
                goto L58
            L37:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3f:
                java.lang.Object r8 = r0.E
                Qr.p r8 = (Qr.UserAddOrUpdateModelFromChatData) r8
                java.lang.Object r9 = r0.D
                java.util.Iterator r9 = (java.util.Iterator) r9
                java.lang.Object r2 = r0.C
                Ir.j r2 = (Ir.j) r2
                kotlin.ResultKt.b(r10)
                goto L7d
            L4f:
                kotlin.ResultKt.b(r10)
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.Iterator r9 = r9.iterator()
            L58:
                boolean r10 = r9.hasNext()
                if (r10 == 0) goto L97
                java.lang.Object r10 = r9.next()
                Qr.p r10 = (Qr.UserAddOrUpdateModelFromChatData) r10
                long r5 = r10.getId()
                java.lang.String r2 = r10.getNickName()
                r0.C = r8
                r0.D = r9
                r0.E = r10
                r0.G = r4
                java.lang.Object r2 = r8.V(r5, r2, r0)
                if (r2 != r1) goto L7b
                goto L94
            L7b:
                r2 = r8
                r8 = r10
            L7d:
                long r5 = r8.getId()
                java.lang.String r8 = r8.getInvolvedChatIds()
                r0.C = r2
                r0.D = r9
                r10 = 0
                r0.E = r10
                r0.G = r3
                java.lang.Object r8 = r2.y0(r5, r8, r0)
                if (r8 != r1) goto L95
            L94:
                return r1
            L95:
                r8 = r2
                goto L58
            L97:
                kotlin.Unit r8 = kotlin.Unit.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.i(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00a5 A[PHI: r2 r9 r10
          0x00a5: PHI (r2v1 Ir.j) = (r2v2 Ir.j), (r2v9 Ir.j) binds: [B:26:0x00a2, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x00a5: PHI (r9v1 Qr.q) = (r9v9 Qr.q), (r9v18 Qr.q) binds: [B:26:0x00a2, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE]
          0x00a5: PHI (r10v3 java.util.Iterator) = (r10v5 java.util.Iterator), (r10v12 java.util.Iterator) binds: [B:26:0x00a2, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00d5  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00cd -> B:34:0x00cf). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d3 -> B:19:0x0069). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object j(Ir.j r9, java.util.List<Qr.UserAddOrUpdateModelFromChatInfo> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.j(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008f -> B:21:0x0091). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object k(Ir.j r18, java.util.List<Qr.UserAddOrUpdateModelFromMember> r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
            /*
                Method dump skipped, instruction units count: 258
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: Ir.j.a.k(Ir.j, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    Object A(List<Long> list, boolean z, Continuation<? super Unit> continuation);

    Long A0(long accountId);

    Object B(long j, Continuation<? super Boolean> continuation);

    Object B0(Continuation<? super List<UserEntity>> continuation);

    Object C(long j, String str, String str2, Continuation<? super Unit> continuation);

    List<UserEntity> C0();

    Object D(List<Long> list, Continuation<? super List<UserEntity>> continuation);

    Object D0(List<Long> list, Continuation<? super List<RelationWithId>> continuation);

    Object E(long j, Continuation<? super Boolean> continuation);

    Object E0(Continuation<? super List<UserEntity>> continuation);

    Object F(List<Long> list, long j, Continuation<? super Unit> continuation);

    Object G(List<UserAddOrUpdateModel.User> list, Continuation<? super Unit> continuation);

    Object H(long j, boolean z, Continuation<? super Unit> continuation);

    Object I(long j, String str, Continuation<? super Integer> continuation);

    Object J(Continuation<? super List<UserEntity>> continuation);

    Object K(UserEntity[] userEntityArr, Continuation<? super Integer> continuation);

    UserEntity L(long id);

    Object M(List<Long> list, Continuation<? super List<Long>> continuation);

    Object N(List<UserAddOrUpdateModelFromChatData> list, Continuation<? super Unit> continuation);

    Object O(long j, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, long j2, boolean z3, boolean z4, Continuation<? super Unit> continuation);

    Object P(List<Long> list, Continuation<? super List<InvolvedChatIdsWithId>> continuation);

    Object Q(long j, long j2, int i, int i2, boolean z, String str, String str2, boolean z2, String str3, Continuation<? super Unit> continuation);

    Object R(List<Long> list, int i, Continuation<? super Unit> continuation);

    String S(long id);

    Object T(UserEntity[] userEntityArr, Continuation<? super Unit> continuation);

    Object U(long j, long j2, boolean z, Continuation<? super Unit> continuation);

    Object V(long j, String str, Continuation<? super Unit> continuation);

    int W(UserEntity... entity);

    void X(long id, String fullProfileImageUrl);

    Object Y(PartialUpdateNewBadgeUpdateAtModel[] partialUpdateNewBadgeUpdateAtModelArr, Continuation<? super Unit> continuation);

    Object Z(List<UserAddOrUpdateModelFromChatData> list, Continuation<? super Unit> continuation);

    uy0.g<UserEntity> a(long id);

    List<UserEntity> a0(List<Long> ids);

    uy0.g<List<Long>> b();

    void b0(UserEntity... entities);

    uy0.g<List<UserEntity>> c();

    Object c0(int i, Continuation<? super List<Long>> continuation);

    uy0.g<List<Long>> d();

    Object d0(long j, String str, boolean z, Continuation<? super Unit> continuation);

    uy0.g<List<UserEntity>> e(List<Long> ids);

    Object e0(List<Long> list, Continuation<? super List<Long>> continuation);

    Object f(long j, Continuation<? super UserEntity> continuation);

    Object f0(long j, String str, Continuation<? super Unit> continuation);

    uy0.g<List<UserEntity>> g(List<Long> ids);

    Object g0(List<Long> list, Continuation<? super List<Long>> continuation);

    uy0.g<List<UserEntity>> h();

    void h0(long id, String countryIso);

    Object i(long j, long j2, Continuation<? super Unit> continuation);

    Object i0(long j, String str, String str2, String str3, String str4, String str5, String str6, boolean z, Continuation<? super Unit> continuation);

    Object j(List<Long> list, Continuation<? super Unit> continuation);

    Object j0(long j, long j2, Continuation<? super Unit> continuation);

    Object k(long j, String str, Continuation<? super Unit> continuation);

    Object k0(PartialUpdateUserModel[] partialUpdateUserModelArr, Continuation<? super Unit> continuation);

    Object l(List<Long> list, long j, Continuation<? super Unit> continuation);

    void l0(long id, String originalProfileImageUrl);

    Object m(List<Long> list, boolean z, Continuation<? super Unit> continuation);

    void m0(long id, String profileImageUrl);

    Object n(List<Long> list, Continuation<? super List<UserEntity>> continuation);

    Object n0(List<Long> list, Continuation<? super Unit> continuation);

    Object o(List<UserAddOrUpdateModelFromMember> list, Continuation<? super Unit> continuation);

    Object o0(Continuation<? super Unit> continuation);

    Object p(long j, String str, String str2, Continuation<? super Unit> continuation);

    Long p0(long accountId);

    Object q(Continuation<? super List<Long>> continuation);

    Object q0(Continuation<? super Unit> continuation);

    Object r(Continuation<? super List<Long>> continuation);

    Object r0(List<Long> list, Continuation<? super Map<Long, Long>> continuation);

    Object s0(long j, boolean z, Continuation<? super Unit> continuation);

    Object t(List<Long> list, long j, Continuation<? super Unit> continuation);

    Object t0(List<UserAddOrUpdateModel.User> list, Continuation<? super Unit> continuation);

    Object u(List<Long> list, Continuation<? super Unit> continuation);

    Object u0(long j, long j2, int i, int i2, boolean z, boolean z2, String str, String str2, long j3, String str3, String str4, String str5, String str6, boolean z3, String str7, boolean z4, boolean z5, boolean z6, boolean z7, Continuation<? super Unit> continuation);

    Object v(List<Long> list, Continuation<? super Unit> continuation);

    UserEntity v0(long id);

    Object w(List<Long> list, Continuation<? super Unit> continuation);

    Object w0(List<UserAddOrUpdateModelFromChatInfo> list, Continuation<? super Unit> continuation);

    Object x(Continuation<? super List<Long>> continuation);

    Object x0(List<UserAddOrUpdateModelFromChatInfo> list, Continuation<? super Unit> continuation);

    Object y(long j, Continuation<? super Unit> continuation);

    Object y0(long j, String str, Continuation<? super Unit> continuation);

    Object z(long j, Continuation<? super UserEntity> continuation);

    Object z0(List<UserAddOrUpdateModelFromMember> list, Continuation<? super Unit> continuation);
}
