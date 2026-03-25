package Or;

import Qr.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.g;
import uy0.h;

/* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0014\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00130\rH\u0096@¢\u0006\u0004\b\u0014\u0010\u0012J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\b \u0010!J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\b\"\u0010!J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\rH\u0096@¢\u0006\u0004\b$\u0010!J\u001b\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\r0%H\u0016¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\r0%H\u0016¢\u0006\u0004\b(\u0010'J\u001b\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\r0%H\u0016¢\u0006\u0004\b)\u0010'J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\b*\u0010!J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\rH\u0096@¢\u0006\u0004\b,\u0010!J\u001b\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0%H\u0016¢\u0006\u0004\b-\u0010'J\u001b\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0%H\u0016¢\u0006\u0004\b.\u0010'J\u001a\u0010/\u001a\u0004\u0018\u00010#2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b/\u0010\u001fJ$\u00101\u001a\b\u0012\u0004\u0012\u00020#0\r2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\b1\u0010\u0012J)\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\r0%2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0016¢\u0006\u0004\b2\u00103J>\u00107\u001a\"\u0012\u0004\u0012\u00020\u001b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001b\u0018\u000105j\n\u0012\u0004\u0012\u00020\u001b\u0018\u0001`6042\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\b7\u0010\u0012J\u001e\u00109\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002080\rH\u0096@¢\u0006\u0004\b9\u0010\u0012J\u001e\u0010;\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020:0\rH\u0096@¢\u0006\u0004\b;\u0010\u0012J\u0018\u0010>\u001a\u00020\u00182\u0006\u0010=\u001a\u00020<H\u0096@¢\u0006\u0004\b>\u0010?J\u0018\u0010B\u001a\u00020\u00182\u0006\u0010A\u001a\u00020@H\u0096@¢\u0006\u0004\bB\u0010CJ\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\bD\u0010!J4\u0010H\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001b\u0012\b\u0012\u00060Fj\u0002`G0E0\r2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\bH\u0010\u0012J\u001a\u0010I\u001a\u0004\u0018\u00010+2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\bI\u0010\u001fJ\u001f\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0%2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\bJ\u0010KJ$\u0010L\u001a\b\u0012\u0004\u0012\u00020+0\r2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\bL\u0010\u0012J)\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\r0%2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0016¢\u0006\u0004\bM\u00103J\u0018\u0010N\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\bN\u0010\u001fJ\u001a\u0010O\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\bO\u0010\u001fJ\u001a\u0010P\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\bP\u0010\u001fJ\u0010\u0010Q\u001a\u00020\u0010H\u0096@¢\u0006\u0004\bQ\u0010!J\u0010\u0010R\u001a\u00020\u0010H\u0096@¢\u0006\u0004\bR\u0010!J\u001e\u0010S\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\bS\u0010\u0012J*\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\r0\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\bT\u0010\u0012J>\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0\u00172\u0006\u0010U\u001a\u00020\u001d2\u0006\u0010V\u001a\u00020\u001d2\u0006\u0010W\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020\u001d2\u0006\u0010Y\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b[\u0010\\J\u001e\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b]\u0010\u001fJ\u001e\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010^\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b_\u0010\u001fJL\u0010e\u001a\b\u0012\u0004\u0012\u00020d0\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010`\u001a\u00020\u001d2\u0006\u0010Y\u001a\u00020\u001d2\b\u0010a\u001a\u0004\u0018\u00010\u001d2\b\u0010b\u001a\u0004\u0018\u00010\u001b2\b\u0010c\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0004\be\u0010fJ$\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0gH\u0096@¢\u0006\u0004\bh\u0010iJ\u001e\u0010m\u001a\b\u0012\u0004\u0012\u00020l0\u00172\u0006\u0010k\u001a\u00020jH\u0096@¢\u0006\u0004\bm\u0010nJ$\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\bp\u0010\u0012J$\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\bq\u0010\u0012J$\u0010s\u001a\b\u0012\u0004\u0012\u00020r0\u00172\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\bs\u0010\u0012J\u001e\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\bt\u0010\u001fJ(\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010u\u001a\u0004\u0018\u00010\u001d2\u0006\u0010w\u001a\u00020vH\u0096@¢\u0006\u0004\bx\u0010yJ(\u0010|\u001a\b\u0012\u0004\u0012\u00020{0\u00172\b\u0010u\u001a\u0004\u0018\u00010\u001d2\u0006\u0010z\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b|\u0010}J\u001e\u0010~\u001a\u00020\u00102\f\u0010o\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0004\b~\u0010\u0012J\u001a\u0010\u0080\u0001\u001a\u00020\u00102\u0006\u0010\u007f\u001a\u00020\u001bH\u0096@¢\u0006\u0005\b\u0080\u0001\u0010\u001fJ%\u0010\u0081\u0001\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010a\u001a\u0004\u0018\u00010\u001dH\u0096@¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J \u0010\u0083\u0001\u001a\u00020\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0005\b\u0083\u0001\u0010\u0012J*\u0010\u0085\u0001\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0007\u0010\u0084\u0001\u001a\u00020\u0010H\u0096@¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J1\u0010\u0089\u0001\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u001d2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001dH\u0096@¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J*\u0010\u008c\u0001\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0007\u0010\u008b\u0001\u001a\u00020\u001bH\u0096@¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J$\u0010\u008f\u0001\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0007\u0010\u008e\u0001\u001a\u00020\u0010H\u0096@¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J&\u0010\u0092\u0001\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001dH\u0096@¢\u0006\u0006\b\u0092\u0001\u0010\u0082\u0001J*\u0010\u0094\u0001\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0007\u0010\u0093\u0001\u001a\u00020\u0010H\u0096@¢\u0006\u0006\b\u0094\u0001\u0010\u0086\u0001J)\u0010\u0095\u0001\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0006\u0010\u007f\u001a\u00020\u001bH\u0096@¢\u0006\u0006\b\u0095\u0001\u0010\u008d\u0001J)\u0010\u0096\u0001\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\r2\u0006\u0010\u007f\u001a\u00020\u001bH\u0096@¢\u0006\u0006\b\u0096\u0001\u0010\u008d\u0001J0\u0010\u0098\u0001\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010X\u001a\u0004\u0018\u00010\u001d2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001dH\u0096@¢\u0006\u0006\b\u0098\u0001\u0010\u008a\u0001J$\u0010\u009a\u0001\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0007\u0010\u0099\u0001\u001a\u00020\u001bH\u0096@¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J$\u0010\u009d\u0001\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0007\u0010\u009c\u0001\u001a\u00020\u0010H\u0096@¢\u0006\u0006\b\u009d\u0001\u0010\u0090\u0001J \u0010\u009e\u0001\u001a\u00020\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0005\b\u009e\u0001\u0010\u0012J \u0010\u009f\u0001\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b0\rH\u0096@¢\u0006\u0005\b\u009f\u0001\u0010\u0012J!\u0010¡\u0001\u001a\u00020\u00182\r\u0010\u000f\u001a\t\u0012\u0005\u0012\u00030 \u00010\rH\u0096@¢\u0006\u0005\b¡\u0001\u0010\u0012J!\u0010£\u0001\u001a\u00020\u00182\r\u0010\u000f\u001a\t\u0012\u0005\u0012\u00030¢\u00010\rH\u0096@¢\u0006\u0005\b£\u0001\u0010\u0012R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bJ\u0010¤\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010¥\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010¦\u0001R\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b-\u0010§\u0001¨\u0006¨\u0001"}, d2 = {"LOr/e;", "LRr/c;", "LJr/e;", "userLocalDataSource", "LLr/a;", "userRemoteDataSource", "LRr/b;", "feedHiddenUserRepository", "LPr/f;", "LPr/a;", "userSyncEventPublisher", "<init>", "(LJr/e;LLr/a;LRr/b;LPr/f;)V", "", "LQr/o;", "models", "", "G", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/r;", "o", "LQr/n;", "model", "Lkotlin/Result;", "", "j", "(LQr/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "", "n0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "LQr/m$a;", "J", "Luy0/g;", "c", "()Luy0/g;", "e0", "h", "q", "LQr/m;", "R", "d", "b", "f", "ids", "n", "g", "(Ljava/util/List;)Luy0/g;", "", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "i0", "LQr/p;", "P", "LQr/q;", "Y", "LQr/j;", "profileFetchedUserUpdateModel", "b0", "(LQr/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQr/l;", "profileSeenUserUpdateModel", "k0", "(LQr/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "Lkotlin/Pair;", "LQr/w;", "Lcom/kakao/talk/core/user/domain/local/model/Relation;", "M", "z", "a", "(J)Luy0/g;", "D", "e", "l0", "E", "B", "Z", "X", "V", "s", "friendName", "iso", "countryCode", "phoneNumber", "referrer", "Lcom/kakao/talk/core/user/data/remote/model/FriendByPhoneNumberResponse;", "T", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O", "userId", "f0", "pa", "accessPermit", "chatId", "isRiskAware", "Lcom/kakao/talk/core/user/data/remote/model/FriendResponse;", "c0", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "K", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LMr/a;", "diffParams", "Lcom/kakao/talk/core/user/data/remote/model/DiffResponse;", "S", "(LMr/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userIds", "N", "a0", "Lcom/kakao/talk/core/user/data/remote/model/PurgeFriendResponse;", "L", "U", "priorityLevel", "Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;", "param", "Q", "(Ljava/lang/String;Lcom/kakao/talk/core/user/data/remote/model/UploadContactsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "since", "Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;", "d0", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "timeStamp", "y", "I", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "isBrandNew", "m", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contactName", "phoneticName", "C", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createdAt", "l", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isFavorite", "H", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "friendNickname", "k", "isHidden", "A", "t", "F", "rawPhoneNumber", "p", "screenToken", "i", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSuspectedImposter", "j0", "m0", "w", "LQr/i;", "g0", "LQr/h;", "h0", "LJr/e;", "LLr/a;", "LRr/b;", "LPr/f;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e implements Rr.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Jr.e userLocalDataSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lr.a userRemoteDataSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Rr.b feedHiddenUserRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Pr.f<Pr.a> userSyncEventPublisher;

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {311}, m = "isMemorial")
    public static final class A extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public A(Continuation<? super A> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.B(0L, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {761, 763}, m = "partialUpdateNewBadgeUpdatedAt")
    public static final class B extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public B(Continuation<? super B> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.h0(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {751, 753}, m = "partialUpdateUsers")
    public static final class C extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public C(Continuation<? super C> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.g0(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {335, 336}, m = "removeAllContactNames")
    public static final class D extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public D(Continuation<? super D> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return e.this.Z(this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {342, 343}, m = "removeAllUsers")
    public static final class E extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public E(Continuation<? super E> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return e.this.X(this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {349, 350}, m = "removeContactNames")
    public static final class F extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public F(Continuation<? super F> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.V(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {380, 383}, m = "removeUsersIfNotInvolvedChat-gIAlu-s")
    public static final class G extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public G(Continuation<? super G> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            Object objS = e.this.s(null, this);
            return objS == rx0.a.f() ? objS : Result.a(objS);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {397}, m = "requestAddByPhoneNumber-hUnOzRk")
    public static final class H extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public H(Continuation<? super H> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objT = e.this.T(null, null, null, null, null, this);
            return objT == rx0.a.f() ? objT : Result.a(objT);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {409}, m = "requestAddFavorite-gIAlu-s")
    public static final class I extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public I(Continuation<? super I> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objO = e.this.O(0L, this);
            return objO == rx0.a.f() ? objO : Result.a(objO);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {428}, m = "requestAddFriend-bMdYcbs")
    public static final class J extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public J(Continuation<? super J> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objC0 = e.this.c0(0L, null, null, null, null, null, this);
            return objC0 == rx0.a.f() ? objC0 : Result.a(objC0);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {441}, m = "requestDeleteFriends-gIAlu-s")
    public static final class K extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public K(Continuation<? super K> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objK = e.this.K(null, this);
            return objK == rx0.a.f() ? objK : Result.a(objK);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {447}, m = "requestDiffFriends-gIAlu-s")
    public static final class L extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public L(Continuation<? super L> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objS = e.this.S(null, this);
            return objS == rx0.a.f() ? objS : Result.a(objS);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {453}, m = "requestHide-gIAlu-s")
    public static final class M extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public M(Continuation<? super M> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objN = e.this.N(null, this);
            return objN == rx0.a.f() ? objN : Result.a(objN);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {459}, m = "requestHideFeed-gIAlu-s")
    public static final class N extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public N(Continuation<? super N> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objA0 = e.this.a0(null, this);
            return objA0 == rx0.a.f() ? objA0 : Result.a(objA0);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {465}, m = "requestPurge-gIAlu-s")
    public static final class O extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public O(Continuation<? super O> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objL = e.this.L(null, this);
            return objL == rx0.a.f() ? objL : Result.a(objL);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {415}, m = "requestRemoveFavorite-gIAlu-s")
    public static final class P extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public P(Continuation<? super P> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objF0 = e.this.f0(0L, this);
            return objF0 == rx0.a.f() ? objF0 : Result.a(objF0);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {504}, m = "requestSyncFriends-0E7RQCE")
    public static final class Q extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public Q(Continuation<? super Q> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objD0 = e.this.d0(null, 0L, this);
            return objD0 == rx0.a.f() ? objD0 : Result.a(objD0);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {477}, m = "requestUnhide-gIAlu-s")
    public static final class R extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public R(Continuation<? super R> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objU = e.this.U(0L, this);
            return objU == rx0.a.f() ? objU : Result.a(objU);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {495}, m = "requestUploadContacts-0E7RQCE")
    public static final class S extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public S(Continuation<? super S> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objQ = e.this.Q(null, null, this);
            return objQ == rx0.a.f() ? objQ : Result.a(objQ);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {509, 511}, m = "setHiddenAndResetFavorite")
    public static final class T extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public T(Continuation<? super T> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.v(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {522, 524}, m = "setOffBrandNewBeforeTime")
    public static final class U extends ContinuationImpl {
        public Object C;
        public long D;
        public /* synthetic */ Object E;
        public int G;

        public U(Continuation<? super U> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.y(0L, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {535, 537}, m = "updateAccessPermit")
    public static final class V extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public V(Continuation<? super V> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.I(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {549, 554, 555}, m = "updateBlock")
    public static final class W extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public W(Continuation<? super W> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.u(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {562, 564}, m = "updateBrandNew")
    public static final class X extends ContinuationImpl {
        public Object C;
        public Object D;
        public boolean E;
        public /* synthetic */ Object F;
        public int H;

        public X(Continuation<? super X> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.m(null, false, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {580, 582}, m = "updateContactNameAndPhoneticName")
    public static final class Y extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public long F;
        public /* synthetic */ Object G;
        public int I;

        public Y(Continuation<? super Y> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return e.this.C(0L, null, null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {597, 599}, m = "updateCreatedAt")
    public static final class Z extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public Z(Continuation<? super Z> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.l(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {72, 74}, m = "addExpertUser-gIAlu-s")
    public static final class C0851a extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public C0851a(Continuation<? super C0851a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            Object objJ = e.this.j(null, this);
            return objJ == rx0.a.f() ? objJ : Result.a(objJ);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {611, 613}, m = "updateFavorite")
    public static final class a0 extends ContinuationImpl {
        public Object C;
        public long D;
        public boolean E;
        public /* synthetic */ Object F;
        public int H;

        public a0(Continuation<? super a0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.H(0L, false, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {49, 54, 56}, m = "addOrUpdateUsers")
    public static final class C0852b extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public C0852b(Continuation<? super C0852b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.G(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {625, 627}, m = "updateFriendNickname")
    public static final class b0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public b0(Continuation<? super b0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.k(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {186, 188}, m = "addOrUpdateUsersFromChatData")
    public static final class C0853c extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public C0853c(Continuation<? super C0853c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.P(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {639, 640}, m = "updateHidden")
    public static final class c0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public boolean E;
        public /* synthetic */ Object F;
        public int H;

        public c0(Continuation<? super c0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.A(null, false, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {196, 198}, m = "addOrUpdateUsersFromChatInfo")
    public static final class C0854d extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public C0854d(Continuation<? super C0854d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.Y(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {660, 662}, m = "updateNewBadgeSeenAt")
    public static final class d0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public d0(Continuation<? super d0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.t(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {63, 65}, m = "addOrUpdateUsersFromMember")
    public static final class C0107e extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public C0107e(Continuation<? super C0107e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.o(null, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {674, 676}, m = "updateNewBadgeUpdatedAt")
    public static final class e0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public e0(Continuation<? super e0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.F(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {79}, m = "getAccessPermit")
    public static final class C0855f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0855f(Continuation<? super C0855f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.n0(0L, this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {692, 694}, m = "updatePhoneNumber")
    public static final class f0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public f0(Continuation<? super f0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.p(0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {85}, m = "getAllDeactivateIds")
    public static final class C0856g extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0856g(Continuation<? super C0856g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.W(this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {706, 708}, m = "updateScreenToken")
    public static final class g0 extends ContinuationImpl {
        public Object C;
        public long D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public g0(Continuation<? super g0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.i(0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {91}, m = "getAllFriendIds")
    public static final class C0857h extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0857h(Continuation<? super C0857h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.x(this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {720, 722}, m = "updateSuspectedImposter")
    public static final class h0 extends ContinuationImpl {
        public Object C;
        public long D;
        public boolean E;
        public /* synthetic */ Object F;
        public int H;

        public h0(Continuation<? super h0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return e.this.j0(0L, false, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {97}, m = "getAllFriends")
    public static final class C0858i extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0858i(Continuation<? super C0858i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.J(this);
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {734, 735}, m = "updateUnblock")
    public static final class i0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public i0(Continuation<? super i0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.m0(null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0859j implements g<List<? extends m.Friend>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.e$j$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.e$j$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl$getAllFriendsFlow$$inlined$map$1$2", f = "UserRepositoryV2Impl.kt", l = {50}, m = "emit")
            public static final class C0108a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0108a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof Or.e.C0859j.a.C0108a
                    if (r0 == 0) goto L13
                    r0 = r7
                    Or.e$j$a$a r0 = (Or.e.C0859j.a.C0108a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.e$j$a$a r0 = new Or.e$j$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r7)
                    goto L6a
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.b(r7)
                    uy0.h r5 = r5.C
                    java.util.List r6 = (java.util.List) r6
                    java.lang.Iterable r6 = (java.lang.Iterable) r6
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                    java.util.Iterator r6 = r6.iterator()
                L43:
                    boolean r2 = r6.hasNext()
                    if (r2 == 0) goto L61
                    java.lang.Object r2 = r6.next()
                    Kr.d r2 = (Kr.UserEntity) r2
                    Qr.m r2 = Qr.v.c(r2)
                    boolean r4 = r2 instanceof Qr.m.Friend
                    if (r4 == 0) goto L5a
                    Qr.m$a r2 = (Qr.m.Friend) r2
                    goto L5b
                L5a:
                    r2 = 0
                L5b:
                    if (r2 == 0) goto L43
                    r7.add(r2)
                    goto L43
                L61:
                    r0.D = r3
                    java.lang.Object r5 = r5.emit(r7, r0)
                    if (r5 != r1) goto L6a
                    return r1
                L6a:
                    kotlin.Unit r5 = kotlin.Unit.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.e.C0859j.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0859j(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {740, 743, 744}, m = "updateUnknown")
    public static final class j0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public j0(Continuation<? super j0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.w(null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0860k implements g<List<? extends m.Friend>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.e$k$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.e$k$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl$getAllHiddenFriendsFlow$$inlined$map$1$2", f = "UserRepositoryV2Impl.kt", l = {50}, m = "emit")
            public static final class C0109a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0109a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof Or.e.C0860k.a.C0109a
                    if (r0 == 0) goto L13
                    r0 = r7
                    Or.e$k$a$a r0 = (Or.e.C0860k.a.C0109a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.e$k$a$a r0 = new Or.e$k$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r7)
                    goto L6a
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.b(r7)
                    uy0.h r5 = r5.C
                    java.util.List r6 = (java.util.List) r6
                    java.lang.Iterable r6 = (java.lang.Iterable) r6
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                    java.util.Iterator r6 = r6.iterator()
                L43:
                    boolean r2 = r6.hasNext()
                    if (r2 == 0) goto L61
                    java.lang.Object r2 = r6.next()
                    Kr.d r2 = (Kr.UserEntity) r2
                    Qr.m r2 = Qr.v.c(r2)
                    boolean r4 = r2 instanceof Qr.m.Friend
                    if (r4 == 0) goto L5a
                    Qr.m$a r2 = (Qr.m.Friend) r2
                    goto L5b
                L5a:
                    r2 = 0
                L5b:
                    if (r2 == 0) goto L43
                    r7.add(r2)
                    goto L43
                L61:
                    r0.D = r3
                    java.lang.Object r5 = r5.emit(r7, r0)
                    if (r5 != r1) goto L6a
                    return r1
                L6a:
                    kotlin.Unit r5 = kotlin.Unit.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.e.C0860k.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0860k(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {207, 208}, m = "updateUserByProfileFetch")
    public static final class k0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public k0(Continuation<? super k0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.b0(null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0861l implements g<List<? extends m.Friend>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.e$l$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.e$l$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl$getAllNormalFriendsFlow$$inlined$map$1$2", f = "UserRepositoryV2Impl.kt", l = {50}, m = "emit")
            public static final class C0110a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0110a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof Or.e.C0861l.a.C0110a
                    if (r0 == 0) goto L13
                    r0 = r8
                    Or.e$l$a$a r0 = (Or.e.C0861l.a.C0110a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.e$l$a$a r0 = new Or.e$l$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r8)
                    goto L90
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.b(r8)
                    uy0.h r6 = r6.C
                    java.util.List r7 = (java.util.List) r7
                    java.lang.Iterable r7 = (java.lang.Iterable) r7
                    java.util.ArrayList r8 = new java.util.ArrayList
                    r8.<init>()
                    java.util.Iterator r7 = r7.iterator()
                L43:
                    boolean r2 = r7.hasNext()
                    if (r2 == 0) goto L60
                    java.lang.Object r2 = r7.next()
                    r4 = r2
                    Kr.d r4 = (Kr.UserEntity) r4
                    int r4 = r4.getUserType()
                    Lp.d r5 = Lp.d.NORMAL
                    int r5 = r5.getValue()
                    if (r4 != r5) goto L43
                    r8.add(r2)
                    goto L43
                L60:
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                    java.util.Iterator r8 = r8.iterator()
                L69:
                    boolean r2 = r8.hasNext()
                    if (r2 == 0) goto L87
                    java.lang.Object r2 = r8.next()
                    Kr.d r2 = (Kr.UserEntity) r2
                    Qr.m r2 = Qr.v.c(r2)
                    boolean r4 = r2 instanceof Qr.m.Friend
                    if (r4 == 0) goto L80
                    Qr.m$a r2 = (Qr.m.Friend) r2
                    goto L81
                L80:
                    r2 = 0
                L81:
                    if (r2 == 0) goto L69
                    r7.add(r2)
                    goto L69
                L87:
                    r0.D = r3
                    java.lang.Object r6 = r6.emit(r7, r0)
                    if (r6 != r1) goto L90
                    return r1
                L90:
                    kotlin.Unit r6 = kotlin.Unit.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.e.C0861l.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0861l(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {219, 220}, m = "updateUserByProfileSeen")
    public static final class l0 extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public l0(Continuation<? super l0> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return e.this.k0(null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {129}, m = "getAllSuspendedIds")
    public static final class C0862m extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0862m(Continuation<? super C0862m> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.q(this);
        }
    }

    /* JADX INFO: renamed from: Or.e$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {135}, m = "getAllUsers")
    public static final class C0863n extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0863n(Continuation<? super C0863n> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.R(this);
        }
    }

    /* JADX INFO: renamed from: Or.e$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {151}, m = "getFriend")
    public static final class C0864o extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0864o(Continuation<? super C0864o> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.f(0L, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {159}, m = "getFriends")
    public static final class C0865p extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0865p(Continuation<? super C0865p> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.n(null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0866q implements g<List<? extends m.Friend>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.e$q$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.e$q$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl$getFriendsFlow$$inlined$map$1$2", f = "UserRepositoryV2Impl.kt", l = {50}, m = "emit")
            public static final class C0111a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0111a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof Or.e.C0866q.a.C0111a
                    if (r0 == 0) goto L13
                    r0 = r7
                    Or.e$q$a$a r0 = (Or.e.C0866q.a.C0111a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.e$q$a$a r0 = new Or.e$q$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r7)
                    goto L6a
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.b(r7)
                    uy0.h r5 = r5.C
                    java.util.List r6 = (java.util.List) r6
                    java.lang.Iterable r6 = (java.lang.Iterable) r6
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                    java.util.Iterator r6 = r6.iterator()
                L43:
                    boolean r2 = r6.hasNext()
                    if (r2 == 0) goto L61
                    java.lang.Object r2 = r6.next()
                    Kr.d r2 = (Kr.UserEntity) r2
                    Qr.m r2 = Qr.v.c(r2)
                    boolean r4 = r2 instanceof Qr.m.Friend
                    if (r4 == 0) goto L5a
                    Qr.m$a r2 = (Qr.m.Friend) r2
                    goto L5b
                L5a:
                    r2 = 0
                L5b:
                    if (r2 == 0) goto L43
                    r7.add(r2)
                    goto L43
                L61:
                    r0.D = r3
                    java.lang.Object r5 = r5.emit(r7, r0)
                    if (r5 != r1) goto L6a
                    return r1
                L6a:
                    kotlin.Unit r5 = kotlin.Unit.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.e.C0866q.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0866q(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: Or.e$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {179}, m = "getInvolvedChatIdsWithIds")
    public static final class C0867r extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0867r(Continuation<? super C0867r> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.i0(null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {231}, m = "getNonFriendIdsIfNotInvolvedChat")
    public static final class C0868s extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0868s(Continuation<? super C0868s> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.r(this);
        }
    }

    /* JADX INFO: renamed from: Or.e$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {237}, m = "getRelationWithIds")
    public static final class C0869t extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0869t(Continuation<? super C0869t> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.M(null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {243}, m = "getUser")
    public static final class C0870u extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0870u(Continuation<? super C0870u> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.z(0L, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0871v implements g<m> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.e$v$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.e$v$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl$getUserFlow$$inlined$map$1$2", f = "UserRepositoryV2Impl.kt", l = {50}, m = "emit")
            public static final class C0112a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0112a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof Or.e.C0871v.a.C0112a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Or.e$v$a$a r0 = (Or.e.C0871v.a.C0112a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.e$v$a$a r0 = new Or.e$v$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L49
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    Kr.d r5 = (Kr.UserEntity) r5
                    if (r5 == 0) goto L3f
                    Qr.m r5 = Qr.v.c(r5)
                    goto L40
                L3f:
                    r5 = 0
                L40:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L49
                    return r1
                L49:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.e.C0871v.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0871v(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: Or.e$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {263}, m = "getUsers")
    public static final class C0872w extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0872w(Continuation<? super C0872w> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.D(null, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0873x implements g<List<? extends m>> {
        public final /* synthetic */ g C;

        /* JADX INFO: renamed from: Or.e$x$a */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a<T> implements h {
            public final /* synthetic */ h C;

            /* JADX INFO: renamed from: Or.e$x$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl$getUsersFlow$$inlined$map$1$2", f = "UserRepositoryV2Impl.kt", l = {50}, m = "emit")
            public static final class C0113a extends ContinuationImpl {
                public /* synthetic */ Object C;
                public int D;

                public C0113a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.C = obj;
                    this.D |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(h hVar) {
                this.C = hVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof Or.e.C0873x.a.C0113a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Or.e$x$a$a r0 = (Or.e.C0873x.a.C0113a) r0
                    int r1 = r0.D
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.D = r1
                    goto L18
                L13:
                    Or.e$x$a$a r0 = new Or.e$x$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.C
                    java.lang.Object r1 = rx0.a.f()
                    int r2 = r0.D
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.b(r6)
                    goto L66
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.b(r6)
                    uy0.h r4 = r4.C
                    java.util.List r5 = (java.util.List) r5
                    java.lang.Iterable r5 = (java.lang.Iterable) r5
                    java.util.ArrayList r6 = new java.util.ArrayList
                    r2 = 10
                    int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r5, r2)
                    r6.<init>(r2)
                    java.util.Iterator r5 = r5.iterator()
                L49:
                    boolean r2 = r5.hasNext()
                    if (r2 == 0) goto L5d
                    java.lang.Object r2 = r5.next()
                    Kr.d r2 = (Kr.UserEntity) r2
                    Qr.m r2 = Qr.v.c(r2)
                    r6.add(r2)
                    goto L49
                L5d:
                    r0.D = r3
                    java.lang.Object r4 = r4.emit(r6, r0)
                    if (r4 != r1) goto L66
                    return r1
                L66:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: Or.e.C0873x.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public C0873x(g gVar) {
            this.C = gVar;
        }

        public Object collect(h hVar, Continuation continuation) {
            Object objCollect = this.C.collect(new a(hVar), continuation);
            return objCollect == rx0.a.f() ? objCollect : Unit.a;
        }
    }

    /* JADX INFO: renamed from: Or.e$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {295}, m = "isFriend")
    public static final class C0874y extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0874y(Continuation<? super C0874y> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.l0(0L, this);
        }
    }

    /* JADX INFO: renamed from: Or.e$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: UserRepositoryV2Impl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.user.data.repository.UserRepositoryV2Impl", f = "UserRepositoryV2Impl.kt", l = {305}, m = "isHidden")
    public static final class C0875z extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0875z(Continuation<? super C0875z> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return e.this.E(0L, this);
        }
    }

    public e(Jr.e eVar, Lr.a aVar, Rr.b bVar, Pr.f<Pr.a> fVar) {
        Intrinsics.j(eVar, "userLocalDataSource");
        Intrinsics.j(aVar, "userRemoteDataSource");
        Intrinsics.j(bVar, "feedHiddenUserRepository");
        Intrinsics.j(fVar, "userSyncEventPublisher");
        this.userLocalDataSource = eVar;
        this.userRemoteDataSource = aVar;
        this.feedHiddenUserRepository = bVar;
        this.userSyncEventPublisher = fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object A(java.util.List<java.lang.Long> r7, boolean r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof Or.e.c0
            if (r0 == 0) goto L13
            r0 = r9
            Or.e$c0 r0 = (Or.e.c0) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$c0 r0 = new Or.e$c0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r9)
            goto L82
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            boolean r8 = r0.E
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r9 = r9.j()
        L4a:
            r5 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r5
            goto L64
        L50:
            kotlin.ResultKt.b(r9)
            Jr.e r9 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.E = r8
            r0.H = r4
            java.lang.Object r9 = r9.E(r7, r8, r0)
            if (r9 != r1) goto L4a
            goto L81
        L64:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L82
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$x r2 = new Pr.d$x
            r2.<init>(r8, r9)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.H = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L8b
            r7.getMessage()
        L8b:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.A(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object B(long r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.A
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$A r0 = (Or.e.A) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$A r0 = new Or.e$A
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r7)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.F(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L4e
            r5.getMessage()
        L4e:
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            boolean r6 = kotlin.Result.g(r4)
            if (r6 == 0) goto L5a
            return r5
        L5a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.B(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0096, code lost:
    
        if (r9.a(r10, r6) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object C(long r9, java.lang.String r11, java.lang.String r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof Or.e.Y
            if (r0 == 0) goto L14
            r0 = r13
            Or.e$Y r0 = (Or.e.Y) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.I = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            Or.e$Y r0 = new Or.e$Y
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.G
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.I
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L56
            if (r1 == r2) goto L39
            if (r1 != r7) goto L31
            java.lang.Object r8 = r6.C
            kotlin.ResultKt.b(r13)
            goto L99
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            long r9 = r6.F
            java.lang.Object r8 = r6.E
            r12 = r8
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r8 = r6.D
            r11 = r8
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r8 = r6.C
            Or.e r8 = (Or.e) r8
            kotlin.ResultKt.b(r13)
            kotlin.Result r13 = (kotlin.Result) r13
            java.lang.Object r13 = r13.j()
            r2 = r9
            r9 = r8
            r8 = r13
            goto L74
        L56:
            kotlin.ResultKt.b(r13)
            Jr.e r1 = r8.userLocalDataSource
            r6.C = r8
            r6.D = r11
            r6.E = r12
            r6.F = r9
            r6.I = r2
            r2 = r9
            r4 = r11
            r5 = r12
            java.lang.Object r9 = r1.y(r2, r4, r5, r6)
            if (r9 != r0) goto L6f
            goto L98
        L6f:
            r11 = r9
            r9 = r8
            r8 = r11
            r11 = r4
            r12 = r5
        L74:
            boolean r10 = kotlin.Result.h(r8)
            if (r10 == 0) goto L99
            r10 = r8
            kotlin.Unit r10 = (kotlin.Unit) r10
            Pr.f<Pr.a> r9 = r9.userSyncEventPublisher
            Pr.d$t r10 = new Pr.d$t
            Pr.b r13 = new Pr.b
            r13.<init>(r2, r11, r12)
            r10.<init>(r13)
            r6.C = r8
            r11 = 0
            r6.D = r11
            r6.E = r11
            r6.I = r7
            java.lang.Object r9 = r9.a(r10, r6)
            if (r9 != r0) goto L99
        L98:
            return r0
        L99:
            java.lang.Throwable r9 = kotlin.Result.e(r8)
            if (r9 == 0) goto La2
            r9.getMessage()
        La2:
            boolean r8 = kotlin.Result.h(r8)
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.C(long, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object D(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super java.util.List<? extends Qr.m>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.C0872w
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$w r0 = (Or.e.C0872w) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$w r0 = new Or.e$w
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r6)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.d0(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            boolean r5 = kotlin.Result.h(r4)
            if (r5 == 0) goto L77
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, r6)
            r5.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L5e:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L72
            java.lang.Object r6 = r4.next()
            Kr.d r6 = (Kr.UserEntity) r6
            Qr.m r6 = Qr.v.c(r6)
            r5.add(r6)
            goto L5e
        L72:
            java.lang.Object r4 = kotlin.Result.b(r5)
            goto L7b
        L77:
            java.lang.Object r4 = kotlin.Result.b(r4)
        L7b:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L84
            r5.getMessage()
        L84:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r6 = kotlin.Result.g(r4)
            if (r6 == 0) goto L8f
            return r5
        L8f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.D(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object E(long r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.C0875z
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$z r0 = (Or.e.C0875z) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$z r0 = new Or.e$z
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r7)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.S(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L4e
            r5.getMessage()
        L4e:
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            boolean r6 = kotlin.Result.g(r4)
            if (r6 == 0) goto L5a
            return r5
        L5a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.E(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object F(java.util.List<java.lang.Long> r7, long r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof Or.e.e0
            if (r0 == 0) goto L13
            r0 = r10
            Or.e$e0 r0 = (Or.e.e0) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$e0 r0 = new Or.e$e0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r10)
            goto L82
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            long r8 = r0.E
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r10 = r10.j()
        L4a:
            r5 = r7
            r7 = r6
            r6 = r10
            r9 = r8
            r8 = r5
            goto L64
        L50:
            kotlin.ResultKt.b(r10)
            Jr.e r10 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.E = r8
            r0.H = r4
            java.lang.Object r10 = r10.O(r7, r8, r0)
            if (r10 != r1) goto L4a
            goto L81
        L64:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L82
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$z r2 = new Pr.d$z
            r2.<init>(r8, r9)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.H = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L8b
            r7.getMessage()
        L8b:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.F(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
    
        if (r9.a(r2, r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object G(java.util.List<Qr.UserAddOrUpdateModel> r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.G(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r8.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object H(long r8, boolean r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof Or.e.a0
            if (r0 == 0) goto L13
            r0 = r11
            Or.e$a0 r0 = (Or.e.a0) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$a0 r0 = new Or.e$a0
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.C
            kotlin.ResultKt.b(r11)
            goto L7c
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            boolean r10 = r0.E
            long r8 = r0.D
            java.lang.Object r7 = r0.C
            Or.e r7 = (Or.e) r7
            kotlin.ResultKt.b(r11)
            kotlin.Result r11 = (kotlin.Result) r11
            java.lang.Object r11 = r11.j()
        L47:
            r5 = r8
            r8 = r7
            r7 = r11
            r11 = r10
            r9 = r5
            goto L61
        L4d:
            kotlin.ResultKt.b(r11)
            Jr.e r11 = r7.userLocalDataSource
            r0.C = r7
            r0.D = r8
            r0.E = r10
            r0.H = r4
            java.lang.Object r11 = r11.G(r8, r10, r0)
            if (r11 != r1) goto L47
            goto L7b
        L61:
            boolean r2 = kotlin.Result.h(r7)
            if (r2 == 0) goto L7c
            r2 = r7
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r8 = r8.userSyncEventPublisher
            Pr.d$v r2 = new Pr.d$v
            r2.<init>(r9, r11)
            r0.C = r7
            r0.H = r3
            java.lang.Object r8 = r8.a(r2, r0)
            if (r8 != r1) goto L7c
        L7b:
            return r1
        L7c:
            java.lang.Throwable r8 = kotlin.Result.e(r7)
            if (r8 == 0) goto L85
            r8.getMessage()
        L85:
            boolean r7 = kotlin.Result.h(r7)
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.H(long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r8.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object I(long r8, java.lang.String r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof Or.e.V
            if (r0 == 0) goto L13
            r0 = r11
            Or.e$V r0 = (Or.e.V) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$V r0 = new Or.e$V
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.C
            kotlin.ResultKt.b(r11)
            goto L82
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            long r8 = r0.E
            java.lang.Object r7 = r0.D
            r10 = r7
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r7 = r0.C
            Or.e r7 = (Or.e) r7
            kotlin.ResultKt.b(r11)
            kotlin.Result r11 = (kotlin.Result) r11
            java.lang.Object r11 = r11.j()
        L4a:
            r5 = r8
            r8 = r7
            r7 = r11
            r11 = r10
            r9 = r5
            goto L64
        L50:
            kotlin.ResultKt.b(r11)
            Jr.e r11 = r7.userLocalDataSource
            r0.C = r7
            r0.D = r10
            r0.E = r8
            r0.H = r4
            java.lang.Object r11 = r11.X(r8, r10, r0)
            if (r11 != r1) goto L4a
            goto L81
        L64:
            boolean r2 = kotlin.Result.h(r7)
            if (r2 == 0) goto L82
            r2 = r7
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r8 = r8.userSyncEventPublisher
            Pr.d$q r2 = new Pr.d$q
            r2.<init>(r9, r11)
            r0.C = r7
            r9 = 0
            r0.D = r9
            r0.H = r3
            java.lang.Object r8 = r8.a(r2, r0)
            if (r8 != r1) goto L82
        L81:
            return r1
        L82:
            java.lang.Throwable r8 = kotlin.Result.e(r7)
            if (r8 == 0) goto L8b
            r8.getMessage()
        L8b:
            boolean r7 = kotlin.Result.h(r7)
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.I(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object J(kotlin.coroutines.Continuation<? super java.util.List<Qr.m.Friend>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Or.e.C0858i
            if (r0 == 0) goto L13
            r0 = r5
            Or.e$i r0 = (Or.e.C0858i) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$i r0 = new Or.e$i
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r5)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.h0(r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            boolean r5 = kotlin.Result.h(r4)
            if (r5 == 0) goto L77
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, r0)
            r5.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L5e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r4.next()
            Kr.d r0 = (Kr.UserEntity) r0
            Qr.m r0 = Qr.v.c(r0)
            r5.add(r0)
            goto L5e
        L72:
            java.lang.Object r4 = kotlin.Result.b(r5)
            goto L7b
        L77:
            java.lang.Object r4 = kotlin.Result.b(r4)
        L7b:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L84
            r5.getMessage()
        L84:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.g(r4)
            if (r0 == 0) goto L8f
            r4 = r5
        L8f:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L9a:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r4.next()
            boolean r1 = r0 instanceof Qr.m.Friend
            if (r1 == 0) goto L9a
            r5.add(r0)
            goto L9a
        Lac:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.J(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object K(java.util.Set<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.K
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$K r0 = (Or.e.K) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$K r0 = new Or.e$K
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.d(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.K(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object L(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<com.kakao.talk.core.user.data.remote.model.PurgeFriendResponse>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.O
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$O r0 = (Or.e.O) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$O r0 = new Or.e$O
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r6 = r4.h(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r6 != r1) goto L41
            return r1
        L41:
            com.kakao.talk.core.user.data.remote.model.PurgeFriendResponse r6 = (com.kakao.talk.core.user.data.remote.model.PurgeFriendResponse) r6     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.L(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object M(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super java.util.List<? extends kotlin.Pair<java.lang.Long, ? extends Qr.w>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.C0869t
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$t r0 = (Or.e.C0869t) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$t r0 = new Or.e$t
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r6)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.L(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L4e
            r5.getMessage()
        L4e:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r6 = kotlin.Result.g(r4)
            if (r6 == 0) goto L59
            return r5
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.M(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object N(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.M
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$M r0 = (Or.e.M) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$M r0 = new Or.e$M
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.g(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.N(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object O(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.I
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$I r0 = (Or.e.I) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$I r0 = new Or.e$I
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.b(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.O(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object P(java.util.List<Qr.UserAddOrUpdateModelFromChatData> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.C0853c
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$c r0 = (Or.e.C0853c) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$c r0 = new Or.e$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L7d
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
        L48:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L5f
        L4d:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r8.U(r7, r0)
            if (r8 != r1) goto L48
            goto L7c
        L5f:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L7d
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$d r2 = new Pr.d$d
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L86
            r7.getMessage()
        L86:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.P(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object Q(java.lang.String r5, com.kakao.talk.core.user.data.remote.model.UploadContactsRequest r6, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.S
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$S r0 = (Or.e.S) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$S r0 = new Or.e$S
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.l(r5, r6, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.Q(java.lang.String, com.kakao.talk.core.user.data.remote.model.UploadContactsRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object R(kotlin.coroutines.Continuation<? super java.util.List<? extends Qr.m>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Or.e.C0863n
            if (r0 == 0) goto L13
            r0 = r5
            Or.e$n r0 = (Or.e.C0863n) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$n r0 = new Or.e$n
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r5)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.c0(r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            boolean r5 = kotlin.Result.h(r4)
            if (r5 == 0) goto L77
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, r0)
            r5.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L5e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r4.next()
            Kr.d r0 = (Kr.UserEntity) r0
            Qr.m r0 = Qr.v.c(r0)
            r5.add(r0)
            goto L5e
        L72:
            java.lang.Object r4 = kotlin.Result.b(r5)
            goto L7b
        L77:
            java.lang.Object r4 = kotlin.Result.b(r4)
        L7b:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L84
            r5.getMessage()
        L84:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.g(r4)
            if (r0 == 0) goto L8f
            return r5
        L8f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.R(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object S(Mr.a r5, kotlin.coroutines.Continuation<? super kotlin.Result<com.kakao.talk.core.user.data.remote.model.DiffResponse>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.L
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$L r0 = (Or.e.L) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$L r0 = new Or.e$L
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r6 = r4.e(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r6 != r1) goto L41
            return r1
        L41:
            com.kakao.talk.core.user.data.remote.model.DiffResponse r6 = (com.kakao.talk.core.user.data.remote.model.DiffResponse) r6     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.S(Mr.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object T(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation<? super kotlin.Result<com.kakao.talk.core.user.data.remote.model.FriendByPhoneNumberResponse>> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof Or.e.H
            if (r0 == 0) goto L14
            r0 = r10
            Or.e$H r0 = (Or.e.H) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            Or.e$H r0 = new Or.e$H
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r0 = r10.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r10.E
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L4a
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r0)
            kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L4a
            r10.E = r3     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r0 = r4.a(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L4a
            if (r0 != r1) goto L43
            return r1
        L43:
            com.kakao.talk.core.user.data.remote.model.FriendByPhoneNumberResponse r0 = (com.kakao.talk.core.user.data.remote.model.FriendByPhoneNumberResponse) r0     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = kotlin.Result.b(r0)     // Catch: java.lang.Throwable -> L4a
            return r4
        L4a:
            r0 = move-exception
            r4 = r0
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.T(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object U(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.R
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$R r0 = (Or.e.R) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$R r0 = new Or.e$R
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.k(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.U(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object V(java.util.List<java.lang.Long> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.F
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$F r0 = (Or.e.F) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$F r0 = new Or.e$F
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L7d
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
        L48:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L5f
        L4d:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r8.P(r7, r0)
            if (r8 != r1) goto L48
            goto L7c
        L5f:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L7d
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$l r2 = new Pr.d$l
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L86
            r7.getMessage()
        L86:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.V(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object W(kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Or.e.C0856g
            if (r0 == 0) goto L13
            r0 = r5
            Or.e$g r0 = (Or.e.C0856g) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$g r0 = new Or.e$g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r5)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.Y(r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L4e
            r5.getMessage()
        L4e:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.g(r4)
            if (r0 == 0) goto L59
            return r5
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.W(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object X(kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof Or.e.E
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$E r0 = (Or.e.E) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Or.e$E r0 = new Or.e$E
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r7)
            goto L6f
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.j()
        L43:
            r5 = r7
            r7 = r6
            r6 = r5
            goto L57
        L47:
            kotlin.ResultKt.b(r7)
            Jr.e r7 = r6.userLocalDataSource
            r0.C = r6
            r0.F = r4
            java.lang.Object r7 = r7.I(r0)
            if (r7 != r1) goto L43
            goto L6e
        L57:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L6f
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$k r2 = Pr.d.k.a
            r0.C = r6
            r0.F = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L6f
        L6e:
            return r1
        L6f:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L78
            r7.getMessage()
        L78:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.X(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object Y(java.util.List<Qr.UserAddOrUpdateModelFromChatInfo> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.C0854d
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$d r0 = (Or.e.C0854d) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$d r0 = new Or.e$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L7d
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
        L48:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L5f
        L4d:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r8.A(r7, r0)
            if (r8 != r1) goto L48
            goto L7c
        L5f:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L7d
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$e r2 = new Pr.d$e
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L86
            r7.getMessage()
        L86:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.Y(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object Z(kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof Or.e.D
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$D r0 = (Or.e.D) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Or.e$D r0 = new Or.e$D
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r7)
            goto L6f
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.j()
        L43:
            r5 = r7
            r7 = r6
            r6 = r5
            goto L57
        L47:
            kotlin.ResultKt.b(r7)
            Jr.e r7 = r6.userLocalDataSource
            r0.C = r6
            r0.F = r4
            java.lang.Object r7 = r7.B(r0)
            if (r7 != r1) goto L43
            goto L6e
        L57:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L6f
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$j r2 = Pr.d.C0905j.a
            r0.C = r6
            r0.F = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L6f
        L6e:
            return r1
        L6f:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L78
            r7.getMessage()
        L78:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.Z(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.c
    public g<m> a(long id) {
        return new C0871v(this.userLocalDataSource.a(id));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a0(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.N
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$N r0 = (Or.e.N) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$N r0 = new Or.e$N
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.f(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.a0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.c
    public g<List<Long>> b() {
        return this.userLocalDataSource.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b0(Qr.ProfileFetchedUserUpdateModel r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.k0
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$k0 r0 = (Or.e.k0) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$k0 r0 = new Or.e$k0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L7d
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.D
            r7 = r6
            Qr.j r7 = (Qr.ProfileFetchedUserUpdateModel) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
        L48:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L5f
        L4d:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r8.K(r7, r0)
            if (r8 != r1) goto L48
            goto L7c
        L5f:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L7d
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$I r2 = new Pr.d$I
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L86
            r7.getMessage()
        L86:
            kotlin.Result.h(r6)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.b0(Qr.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.c
    public g<List<m.Friend>> c() {
        return new C0859j(this.userLocalDataSource.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c0(long r5, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Long r10, java.lang.Boolean r11, kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.kakao.talk.core.user.data.remote.model.FriendResponse>> r12) {
        /*
            r4 = this;
            boolean r0 = r12 instanceof Or.e.J
            if (r0 == 0) goto L14
            r0 = r12
            Or.e$J r0 = (Or.e.J) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            Or.e$J r0 = new Or.e$J
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r12.E
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.b(r0)     // Catch: java.lang.Throwable -> L4a
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r0)
            kotlin.Result$Companion r0 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L4a
            r12.E = r3     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r0 = r4.c(r5, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L4a
            if (r0 != r1) goto L43
            return r1
        L43:
            com.kakao.talk.core.user.data.remote.model.FriendResponse r0 = (com.kakao.talk.core.user.data.remote.model.FriendResponse) r0     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r4 = kotlin.Result.b(r0)     // Catch: java.lang.Throwable -> L4a
            return r4
        L4a:
            r0 = move-exception
            r4 = r0
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.c0(long, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.c
    public g<List<Long>> d() {
        return this.userLocalDataSource.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d0(java.lang.String r5, long r6, kotlin.coroutines.Continuation<? super kotlin.Result<com.kakao.talk.core.user.data.remote.model.SyncResponse>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof Or.e.Q
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$Q r0 = (Or.e.Q) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$Q r0 = new Or.e$Q
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r8 = r4.j(r5, r6, r0)     // Catch: java.lang.Throwable -> L48
            if (r8 != r1) goto L41
            return r1
        L41:
            com.kakao.talk.core.user.data.remote.model.SyncResponse r8 = (com.kakao.talk.core.user.data.remote.model.SyncResponse) r8     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r8)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.d0(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.c
    public g<List<m>> e(List<Long> ids) {
        Intrinsics.j(ids, "ids");
        return new C0873x(this.userLocalDataSource.e(ids));
    }

    @Override // Rr.c
    public g<List<m.Friend>> e0() {
        return new C0861l(this.userLocalDataSource.c());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(long r5, kotlin.coroutines.Continuation<? super Qr.m.Friend> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.C0864o
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$o r0 = (Or.e.C0864o) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$o r0 = new Or.e$o
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r7)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.b0(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            boolean r5 = kotlin.Result.h(r4)
            r6 = 0
            if (r5 == 0) goto L5e
            Kr.d r4 = (Kr.UserEntity) r4
            if (r4 == 0) goto L55
            Qr.m r4 = Qr.v.c(r4)
            goto L56
        L55:
            r4 = r6
        L56:
            boolean r5 = r4 instanceof Qr.m.Friend
            if (r5 == 0) goto L5d
            Qr.m$a r4 = (Qr.m.Friend) r4
            goto L5e
        L5d:
            r4 = r6
        L5e:
            java.lang.Object r4 = kotlin.Result.b(r4)
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L6b
            r5.getMessage()
        L6b:
            boolean r5 = kotlin.Result.g(r4)
            if (r5 == 0) goto L72
            return r6
        L72:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.f(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f0(long r5, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.P
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$P r0 = (Or.e.P) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$P r0 = new Or.e$P
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)     // Catch: java.lang.Throwable -> L48
            goto L41
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> L48
            Lr.a r4 = r4.userRemoteDataSource     // Catch: java.lang.Throwable -> L48
            r0.E = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = r4.i(r5, r0)     // Catch: java.lang.Throwable -> L48
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L48
            java.lang.Object r4 = kotlin.Result.b(r4)     // Catch: java.lang.Throwable -> L48
            return r4
        L48:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.D
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.f0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.c
    public g<List<m.Friend>> g(List<Long> ids) {
        Intrinsics.j(ids, "ids");
        return new C0866q(this.userLocalDataSource.g(ids));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        if (r7.a(r2, r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g0(java.util.List<Qr.PartialUpdateUserModel> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.C
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$C r0 = (Or.e.C) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$C r0 = new Or.e$C
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L99
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L4a
            kotlin.Result r8 = (kotlin.Result) r8     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r8 = r8.j()     // Catch: java.lang.Throwable -> L4a
            goto L60
        L4a:
            r8 = move-exception
            goto L6d
        L4c:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            Jr.e r8 = r6.userLocalDataSource     // Catch: java.lang.Throwable -> L4a
            r0.C = r6     // Catch: java.lang.Throwable -> L4a
            r0.D = r7     // Catch: java.lang.Throwable -> L4a
            r0.G = r4     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r8 = r8.V(r7, r0)     // Catch: java.lang.Throwable -> L4a
            if (r8 != r1) goto L60
            goto L98
        L60:
            kotlin.Result r8 = kotlin.Result.a(r8)     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r8 = kotlin.Result.b(r8)     // Catch: java.lang.Throwable -> L4a
        L68:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L78
        L6d:
            kotlin.Result$Companion r2 = kotlin.Result.D
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.b(r8)
            goto L68
        L78:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L99
            r2 = r6
            kotlin.Result r2 = (kotlin.Result) r2
            r2.j()
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$i r2 = new Pr.d$i
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L99
        L98:
            return r1
        L99:
            java.lang.Throwable r6 = kotlin.Result.e(r6)
            if (r6 == 0) goto La2
            r6.getMessage()
        La2:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.g0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // Rr.c
    public g<List<m.Friend>> h() {
        return new C0860k(this.userLocalDataSource.h());
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        if (r7.a(r2, r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h0(java.util.List<Qr.PartialUpdateNewBadgeUpdateAtModel> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.B
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$B r0 = (Or.e.B) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$B r0 = new Or.e$B
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L99
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Throwable -> L4a
            kotlin.Result r8 = (kotlin.Result) r8     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r8 = r8.j()     // Catch: java.lang.Throwable -> L4a
            goto L60
        L4a:
            r8 = move-exception
            goto L6d
        L4c:
            kotlin.ResultKt.b(r8)
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L4a
            Jr.e r8 = r6.userLocalDataSource     // Catch: java.lang.Throwable -> L4a
            r0.C = r6     // Catch: java.lang.Throwable -> L4a
            r0.D = r7     // Catch: java.lang.Throwable -> L4a
            r0.G = r4     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r8 = r8.J(r7, r0)     // Catch: java.lang.Throwable -> L4a
            if (r8 != r1) goto L60
            goto L98
        L60:
            kotlin.Result r8 = kotlin.Result.a(r8)     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r8 = kotlin.Result.b(r8)     // Catch: java.lang.Throwable -> L4a
        L68:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L78
        L6d:
            kotlin.Result$Companion r2 = kotlin.Result.D
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.b(r8)
            goto L68
        L78:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L99
            r2 = r6
            kotlin.Result r2 = (kotlin.Result) r2
            r2.j()
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$h r2 = new Pr.d$h
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L99
        L98:
            return r1
        L99:
            java.lang.Throwable r6 = kotlin.Result.e(r6)
            if (r6 == 0) goto La2
            r6.getMessage()
        La2:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.h0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r9.a(r10, r6) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(long r9, long r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof Or.e.g0
            if (r0 == 0) goto L14
            r0 = r13
            Or.e$g0 r0 = (Or.e.g0) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.H = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            Or.e$g0 r0 = new Or.e$g0
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.F
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.H
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L4d
            if (r1 == r2) goto L38
            if (r1 != r7) goto L30
            java.lang.Object r8 = r6.C
            kotlin.ResultKt.b(r13)
            goto L82
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            long r11 = r6.E
            long r9 = r6.D
            java.lang.Object r8 = r6.C
            Or.e r8 = (Or.e) r8
            kotlin.ResultKt.b(r13)
            kotlin.Result r13 = (kotlin.Result) r13
            java.lang.Object r13 = r13.j()
            r2 = r9
            r9 = r8
            r8 = r13
            goto L67
        L4d:
            kotlin.ResultKt.b(r13)
            Jr.e r1 = r8.userLocalDataSource
            r6.C = r8
            r6.D = r9
            r6.E = r11
            r6.H = r2
            r2 = r9
            r4 = r11
            java.lang.Object r9 = r1.Q(r2, r4, r6)
            if (r9 != r0) goto L63
            goto L81
        L63:
            r11 = r9
            r9 = r8
            r8 = r11
            r11 = r4
        L67:
            boolean r10 = kotlin.Result.h(r8)
            if (r10 == 0) goto L82
            r10 = r8
            kotlin.Unit r10 = (kotlin.Unit) r10
            Pr.f<Pr.a> r9 = r9.userSyncEventPublisher
            Pr.d$D r10 = new Pr.d$D
            r10.<init>(r2, r11)
            r6.C = r8
            r6.H = r7
            java.lang.Object r9 = r9.a(r10, r6)
            if (r9 != r0) goto L82
        L81:
            return r0
        L82:
            java.lang.Throwable r9 = kotlin.Result.e(r8)
            if (r9 == 0) goto L8b
            r9.getMessage()
        L8b:
            boolean r8 = kotlin.Result.h(r8)
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.i(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i0(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.Long, ? extends java.util.HashSet<java.lang.Long>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.C0867r
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$r r0 = (Or.e.C0867r) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$r r0 = new Or.e$r
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r6)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.v(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r6 = kotlin.Result.g(r4)
            if (r6 == 0) goto L50
            r4 = r5
        L50:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, r5)
            int r5 = kotlin.collections.v.e(r5)
            r6 = 16
            int r5 = kotlin.ranges.b.h(r5, r6)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>(r5)
            java.util.Iterator r4 = r4.iterator()
        L6b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L8f
            java.lang.Object r5 = r4.next()
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r0 = r5.g()
            java.lang.Object r5 = r5.h()
            kotlin.Pair r5 = kotlin.TuplesKt.a(r0, r5)
            java.lang.Object r0 = r5.g()
            java.lang.Object r5 = r5.h()
            r6.put(r0, r5)
            goto L6b
        L8f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.i0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(Qr.UserAddModelFromExpertProfile r6, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Unit>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof Or.e.C0851a
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$a r0 = (Or.e.C0851a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$a r0 = new Or.e$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.C
            kotlin.ResultKt.b(r7)
            return r5
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.Object r5 = r0.D
            r6 = r5
            Qr.n r6 = (Qr.UserAddModelFromExpertProfile) r6
            java.lang.Object r5 = r0.C
            Or.e r5 = (Or.e) r5
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.j()
            goto L5b
        L49:
            kotlin.ResultKt.b(r7)
            Jr.e r7 = r5.userLocalDataSource
            r0.C = r5
            r0.D = r6
            r0.G = r4
            java.lang.Object r7 = r7.j(r6, r0)
            if (r7 != r1) goto L5b
            goto L78
        L5b:
            boolean r2 = kotlin.Result.h(r7)
            if (r2 == 0) goto L79
            r2 = r7
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r5 = r5.userSyncEventPublisher
            Pr.d$a r2 = new Pr.d$a
            r2.<init>(r6)
            r0.C = r7
            r6 = 0
            r0.D = r6
            r0.G = r3
            java.lang.Object r5 = r5.a(r2, r0)
            if (r5 != r1) goto L79
        L78:
            return r1
        L79:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.j(Qr.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r8.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j0(long r8, boolean r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof Or.e.h0
            if (r0 == 0) goto L13
            r0 = r11
            Or.e$h0 r0 = (Or.e.h0) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$h0 r0 = new Or.e$h0
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.C
            kotlin.ResultKt.b(r11)
            goto L7c
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            boolean r10 = r0.E
            long r8 = r0.D
            java.lang.Object r7 = r0.C
            Or.e r7 = (Or.e) r7
            kotlin.ResultKt.b(r11)
            kotlin.Result r11 = (kotlin.Result) r11
            java.lang.Object r11 = r11.j()
        L47:
            r5 = r8
            r8 = r7
            r7 = r11
            r11 = r10
            r9 = r5
            goto L61
        L4d:
            kotlin.ResultKt.b(r11)
            Jr.e r11 = r7.userLocalDataSource
            r0.C = r7
            r0.D = r8
            r0.E = r10
            r0.H = r4
            java.lang.Object r11 = r11.f0(r8, r10, r0)
            if (r11 != r1) goto L47
            goto L7b
        L61:
            boolean r2 = kotlin.Result.h(r7)
            if (r2 == 0) goto L7c
            r2 = r7
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r8 = r8.userSyncEventPublisher
            Pr.d$E r2 = new Pr.d$E
            r2.<init>(r9, r11)
            r0.C = r7
            r0.H = r3
            java.lang.Object r8 = r8.a(r2, r0)
            if (r8 != r1) goto L7c
        L7b:
            return r1
        L7c:
            java.lang.Throwable r8 = kotlin.Result.e(r7)
            if (r8 == 0) goto L85
            r8.getMessage()
        L85:
            boolean r7 = kotlin.Result.h(r7)
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.j0(long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r8.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(long r8, java.lang.String r10, kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof Or.e.b0
            if (r0 == 0) goto L13
            r0 = r11
            Or.e$b0 r0 = (Or.e.b0) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$b0 r0 = new Or.e$b0
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.C
            kotlin.ResultKt.b(r11)
            goto L82
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            long r8 = r0.E
            java.lang.Object r7 = r0.D
            r10 = r7
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r7 = r0.C
            Or.e r7 = (Or.e) r7
            kotlin.ResultKt.b(r11)
            kotlin.Result r11 = (kotlin.Result) r11
            java.lang.Object r11 = r11.j()
        L4a:
            r5 = r8
            r8 = r7
            r7 = r11
            r11 = r10
            r9 = r5
            goto L64
        L50:
            kotlin.ResultKt.b(r11)
            Jr.e r11 = r7.userLocalDataSource
            r0.C = r7
            r0.D = r10
            r0.E = r8
            r0.H = r4
            java.lang.Object r11 = r11.C(r8, r10, r0)
            if (r11 != r1) goto L4a
            goto L81
        L64:
            boolean r2 = kotlin.Result.h(r7)
            if (r2 == 0) goto L82
            r2 = r7
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r8 = r8.userSyncEventPublisher
            Pr.d$w r2 = new Pr.d$w
            r2.<init>(r9, r11)
            r0.C = r7
            r9 = 0
            r0.D = r9
            r0.H = r3
            java.lang.Object r8 = r8.a(r2, r0)
            if (r8 != r1) goto L82
        L81:
            return r1
        L82:
            java.lang.Throwable r8 = kotlin.Result.e(r7)
            if (r8 == 0) goto L8b
            r8.getMessage()
        L8b:
            boolean r7 = kotlin.Result.h(r7)
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.k(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k0(Qr.ProfileSeenUserUpdateModel r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.l0
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$l0 r0 = (Or.e.l0) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$l0 r0 = new Or.e$l0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L7d
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.D
            r7 = r6
            Qr.l r7 = (Qr.ProfileSeenUserUpdateModel) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
        L48:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L5f
        L4d:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r8.z(r7, r0)
            if (r8 != r1) goto L48
            goto L7c
        L5f:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L7d
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$J r2 = new Pr.d$J
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L86
            r7.getMessage()
        L86:
            kotlin.Result.h(r6)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.k0(Qr.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(java.util.List<java.lang.Long> r7, long r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof Or.e.Z
            if (r0 == 0) goto L13
            r0 = r10
            Or.e$Z r0 = (Or.e.Z) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$Z r0 = new Or.e$Z
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r10)
            goto L82
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            long r8 = r0.E
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r10 = r10.j()
        L4a:
            r5 = r7
            r7 = r6
            r6 = r10
            r9 = r8
            r8 = r5
            goto L64
        L50:
            kotlin.ResultKt.b(r10)
            Jr.e r10 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.E = r8
            r0.H = r4
            java.lang.Object r10 = r10.f(r7, r8, r0)
            if (r10 != r1) goto L4a
            goto L81
        L64:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L82
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$u r2 = new Pr.d$u
            r2.<init>(r8, r9)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.H = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L8b
            r7.getMessage()
        L8b:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.l(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l0(long r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.C0874y
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$y r0 = (Or.e.C0874y) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$y r0 = new Or.e$y
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)
            goto L45
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.e(r5)
            java.util.List r5 = kotlin.collections.i.listOf(r5)
            r0.E = r3
            java.lang.Object r7 = r4.M(r5, r0)
            if (r7 != r1) goto L45
            return r1
        L45:
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            kotlin.Pair r4 = (kotlin.Pair) r4
            r5 = 0
            if (r4 == 0) goto L61
            java.lang.Object r4 = r4.h()
            Qr.w r4 = (Qr.w) r4
            if (r4 == 0) goto L61
            Qr.w$a r6 = Qr.w.INSTANCE
            boolean r4 = r6.b(r4)
            if (r4 != r3) goto L61
            goto L62
        L61:
            r3 = r5
        L62:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.l0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(java.util.List<java.lang.Long> r7, boolean r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof Or.e.X
            if (r0 == 0) goto L13
            r0 = r9
            Or.e$X r0 = (Or.e.X) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$X r0 = new Or.e$X
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r9)
            goto L82
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            boolean r8 = r0.E
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r9 = r9.j()
        L4a:
            r5 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r5
            goto L64
        L50:
            kotlin.ResultKt.b(r9)
            Jr.e r9 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.E = r8
            r0.H = r4
            java.lang.Object r9 = r9.t(r7, r8, r0)
            if (r9 != r1) goto L4a
            goto L81
        L64:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L82
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$s r2 = new Pr.d$s
            r2.<init>(r8, r9)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.H = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L8b
            r7.getMessage()
        L8b:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.m(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m0(java.util.List<java.lang.Long> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.i0
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$i0 r0 = (Or.e.i0) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$i0 r0 = new Or.e$i0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L83
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
        L48:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L65
        L4d:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            Qr.w r2 = Qr.w.Unknown
            int r2 = r2.getValue()
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r8.W(r7, r2, r0)
            if (r8 != r1) goto L48
            goto L82
        L65:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L83
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$G r2 = new Pr.d$G
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L83
        L82:
            return r1
        L83:
            java.lang.Throwable r6 = kotlin.Result.e(r6)
            if (r6 == 0) goto L8c
            r6.getMessage()
        L8c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.m0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object n(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super java.util.List<Qr.m.Friend>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof Or.e.C0865p
            if (r0 == 0) goto L13
            r0 = r6
            Or.e$p r0 = (Or.e.C0865p) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$p r0 = new Or.e$p
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r6)
            kotlin.Result r6 = (kotlin.Result) r6
            java.lang.Object r4 = r6.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r6)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.a0(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            boolean r5 = kotlin.Result.h(r4)
            if (r5 == 0) goto L7b
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r4.iterator()
        L58:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L76
            java.lang.Object r6 = r4.next()
            Kr.d r6 = (Kr.UserEntity) r6
            Qr.m r6 = Qr.v.c(r6)
            boolean r0 = r6 instanceof Qr.m.Friend
            if (r0 == 0) goto L6f
            Qr.m$a r6 = (Qr.m.Friend) r6
            goto L70
        L6f:
            r6 = 0
        L70:
            if (r6 == 0) goto L58
            r5.add(r6)
            goto L58
        L76:
            java.lang.Object r4 = kotlin.Result.b(r5)
            goto L7f
        L7b:
            java.lang.Object r4 = kotlin.Result.b(r4)
        L7f:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L88
            r5.getMessage()
        L88:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r6 = kotlin.Result.g(r4)
            if (r6 == 0) goto L93
            return r5
        L93:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.n(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object n0(long r5, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.C0855f
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$f r0 = (Or.e.C0855f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$f r0 = new Or.e$f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r7)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.D(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L4e
            r5.getMessage()
        L4e:
            boolean r5 = kotlin.Result.g(r4)
            if (r5 == 0) goto L55
            r4 = 0
        L55:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.n0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(java.util.List<Qr.UserAddOrUpdateModelFromMember> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.C0107e
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$e r0 = (Or.e.C0107e) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$e r0 = new Or.e$e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L7d
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
        L48:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L5f
        L4d:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r8.x(r7, r0)
            if (r8 != r1) goto L48
            goto L7c
        L5f:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L7d
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$f r2 = new Pr.d$f
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L86
            r7.getMessage()
        L86:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.o(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0086, code lost:
    
        if (r9.a(r10, r6) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object p(long r9, java.lang.String r11, java.lang.String r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof Or.e.f0
            if (r0 == 0) goto L14
            r0 = r13
            Or.e$f0 r0 = (Or.e.f0) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.H = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            Or.e$f0 r0 = new Or.e$f0
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.F
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.H
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L50
            if (r1 == r2) goto L38
            if (r1 != r7) goto L30
            java.lang.Object r8 = r6.C
            kotlin.ResultKt.b(r13)
            goto L89
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            long r9 = r6.E
            java.lang.Object r8 = r6.D
            r11 = r8
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r8 = r6.C
            Or.e r8 = (Or.e) r8
            kotlin.ResultKt.b(r13)
            kotlin.Result r13 = (kotlin.Result) r13
            java.lang.Object r12 = r13.j()
            r2 = r9
            r9 = r8
            r8 = r12
            goto L6b
        L50:
            kotlin.ResultKt.b(r13)
            Jr.e r1 = r8.userLocalDataSource
            r6.C = r8
            r6.D = r11
            r6.E = r9
            r6.H = r2
            r2 = r9
            r4 = r11
            r5 = r12
            java.lang.Object r9 = r1.Z(r2, r4, r5, r6)
            if (r9 != r0) goto L67
            goto L88
        L67:
            r11 = r9
            r9 = r8
            r8 = r11
            r11 = r4
        L6b:
            boolean r10 = kotlin.Result.h(r8)
            if (r10 == 0) goto L89
            r10 = r8
            kotlin.Unit r10 = (kotlin.Unit) r10
            Pr.f<Pr.a> r9 = r9.userSyncEventPublisher
            Pr.d$A r10 = new Pr.d$A
            r10.<init>(r2, r11)
            r6.C = r8
            r11 = 0
            r6.D = r11
            r6.H = r7
            java.lang.Object r9 = r9.a(r10, r6)
            if (r9 != r0) goto L89
        L88:
            return r0
        L89:
            java.lang.Throwable r9 = kotlin.Result.e(r8)
            if (r9 == 0) goto L92
            r9.getMessage()
        L92:
            boolean r8 = kotlin.Result.h(r8)
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.p(long, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Or.e.C0862m
            if (r0 == 0) goto L13
            r0 = r5
            Or.e$m r0 = (Or.e.C0862m) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$m r0 = new Or.e$m
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r5)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.T(r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L4e
            r5.getMessage()
        L4e:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.g(r4)
            if (r0 == 0) goto L59
            return r5
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.q(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object r(kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Or.e.C0868s
            if (r0 == 0) goto L13
            r0 = r5
            Or.e$s r0 = (Or.e.C0868s) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$s r0 = new Or.e$s
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r5)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.e0(r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L4e
            r5.getMessage()
        L4e:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.g(r4)
            if (r0 == 0) goto L59
            return r5
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r7.a(r2, r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object s(java.util.List<java.lang.Long> r7, kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<java.lang.Long>>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.G
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$G r0 = (Or.e.G) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Or.e$G r0 = new Or.e$G
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L7b
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r7 = r8.j()
        L43:
            r5 = r7
            r7 = r6
            r6 = r5
            goto L57
        L47:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            r0.C = r6
            r0.F = r4
            java.lang.Object r7 = r8.s(r7, r0)
            if (r7 != r1) goto L43
            goto L7a
        L57:
            boolean r8 = kotlin.Result.h(r6)
            if (r8 == 0) goto L7b
            r8 = r6
            java.util.List r8 = (java.util.List) r8
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L7b
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$n r2 = new Pr.d$n
            r2.<init>(r8)
            r0.C = r6
            r0.F = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L7b
        L7a:
            return r1
        L7b:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L84
            r7.getMessage()
        L84:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.s(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object t(java.util.List<java.lang.Long> r7, long r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof Or.e.d0
            if (r0 == 0) goto L13
            r0 = r10
            Or.e$d0 r0 = (Or.e.d0) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            Or.e$d0 r0 = new Or.e$d0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L50
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r10)
            goto L82
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            long r8 = r0.E
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r10 = r10.j()
        L4a:
            r5 = r7
            r7 = r6
            r6 = r10
            r9 = r8
            r8 = r5
            goto L64
        L50:
            kotlin.ResultKt.b(r10)
            Jr.e r10 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.E = r8
            r0.H = r4
            java.lang.Object r10 = r10.u(r7, r8, r0)
            if (r10 != r1) goto L4a
            goto L81
        L64:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L82
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$y r2 = new Pr.d$y
            r2.<init>(r8, r9)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.H = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L8b
            r7.getMessage()
        L8b:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.t(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
    
        if (r9.a(r2, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object u(java.util.List<java.lang.Long> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof Or.e.W
            if (r0 == 0) goto L13
            r0 = r9
            Or.e$W r0 = (Or.e.W) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$W r0 = new Or.e$W
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L63
            if (r2 == r5) goto L50
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.C
            kotlin.ResultKt.b(r9)
            goto Lae
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r7 = r0.D
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r0.C
            Or.e r8 = (Or.e) r8
            kotlin.ResultKt.b(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r9 = r9.j()
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
            goto L90
        L50:
            java.lang.Object r7 = r0.D
            r8 = r7
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r7 = r0.C
            Or.e r7 = (Or.e) r7
            kotlin.ResultKt.b(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r9 = r9.j()
            goto L75
        L63:
            kotlin.ResultKt.b(r9)
            Rr.b r9 = r7.feedHiddenUserRepository
            r0.C = r7
            r0.D = r8
            r0.G = r5
            java.lang.Object r9 = r9.b(r8, r0)
            if (r9 != r1) goto L75
            goto Lad
        L75:
            java.lang.Throwable r9 = kotlin.Result.e(r9)
            if (r9 == 0) goto L7e
            r9.getMessage()
        L7e:
            Jr.e r9 = r7.userLocalDataSource
            r0.C = r7
            r0.D = r8
            r0.G = r4
            java.lang.Object r9 = r9.N(r8, r0)
            if (r9 != r1) goto L8d
            goto Lad
        L8d:
            r6 = r9
            r9 = r7
            r7 = r6
        L90:
            boolean r2 = kotlin.Result.h(r7)
            if (r2 == 0) goto Lae
            r2 = r7
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r9 = r9.userSyncEventPublisher
            Pr.d$r r2 = new Pr.d$r
            r2.<init>(r8)
            r0.C = r7
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r8 = r9.a(r2, r0)
            if (r8 != r1) goto Lae
        Lad:
            return r1
        Lae:
            java.lang.Throwable r7 = kotlin.Result.e(r7)
            if (r7 == 0) goto Lb7
            r7.getMessage()
        Lb7:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.u(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object v(java.util.List<java.lang.Long> r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof Or.e.T
            if (r0 == 0) goto L13
            r0 = r8
            Or.e$T r0 = (Or.e.T) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$T r0 = new Or.e$T
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L7d
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.D
            r7 = r6
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r6 = r0.C
            Or.e r6 = (Or.e) r6
            kotlin.ResultKt.b(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r8 = r8.j()
        L48:
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L5f
        L4d:
            kotlin.ResultKt.b(r8)
            Jr.e r8 = r6.userLocalDataSource
            r0.C = r6
            r0.D = r7
            r0.G = r4
            java.lang.Object r8 = r8.g0(r7, r0)
            if (r8 != r1) goto L48
            goto L7c
        L5f:
            boolean r2 = kotlin.Result.h(r6)
            if (r2 == 0) goto L7d
            r2 = r6
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r7 = r7.userSyncEventPublisher
            Pr.d$o r2 = new Pr.d$o
            r2.<init>(r8)
            r0.C = r6
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Throwable r7 = kotlin.Result.e(r6)
            if (r7 == 0) goto L86
            r7.getMessage()
        L86:
            boolean r6 = kotlin.Result.h(r6)
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.v(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
    
        if (r9.a(r2, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object w(java.util.List<java.lang.Long> r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof Or.e.j0
            if (r0 == 0) goto L13
            r0 = r9
            Or.e$j0 r0 = (Or.e.j0) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$j0 r0 = new Or.e$j0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L63
            if (r2 == r5) goto L50
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.C
            kotlin.ResultKt.b(r9)
            goto Lae
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r7 = r0.D
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r0.C
            Or.e r8 = (Or.e) r8
            kotlin.ResultKt.b(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r9 = r9.j()
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
            goto L90
        L50:
            java.lang.Object r7 = r0.D
            r8 = r7
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r7 = r0.C
            Or.e r7 = (Or.e) r7
            kotlin.ResultKt.b(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r9 = r9.j()
            goto L75
        L63:
            kotlin.ResultKt.b(r9)
            Rr.b r9 = r7.feedHiddenUserRepository
            r0.C = r7
            r0.D = r8
            r0.G = r5
            java.lang.Object r9 = r9.b(r8, r0)
            if (r9 != r1) goto L75
            goto Lad
        L75:
            java.lang.Throwable r9 = kotlin.Result.e(r9)
            if (r9 == 0) goto L7e
            r9.getMessage()
        L7e:
            Jr.e r9 = r7.userLocalDataSource
            r0.C = r7
            r0.D = r8
            r0.G = r4
            java.lang.Object r9 = r9.w(r8, r0)
            if (r9 != r1) goto L8d
            goto Lad
        L8d:
            r6 = r9
            r9 = r7
            r7 = r6
        L90:
            boolean r2 = kotlin.Result.h(r7)
            if (r2 == 0) goto Lae
            r2 = r7
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r9 = r9.userSyncEventPublisher
            Pr.d$H r2 = new Pr.d$H
            r2.<init>(r8)
            r0.C = r7
            r8 = 0
            r0.D = r8
            r0.G = r3
            java.lang.Object r8 = r9.a(r2, r0)
            if (r8 != r1) goto Lae
        Lad:
            return r1
        Lae:
            java.lang.Throwable r8 = kotlin.Result.e(r7)
            if (r8 == 0) goto Lb7
            r8.getMessage()
        Lb7:
            boolean r7 = kotlin.Result.h(r7)
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.w(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Or.e.C0857h
            if (r0 == 0) goto L13
            r0 = r5
            Or.e$h r0 = (Or.e.C0857h) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$h r0 = new Or.e$h
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r4 = r5.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r5)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.M(r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L4e
            r5.getMessage()
        L4e:
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            boolean r0 = kotlin.Result.g(r4)
            if (r0 == 0) goto L59
            return r5
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.x(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (r8.a(r2, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object y(long r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof Or.e.U
            if (r0 == 0) goto L13
            r0 = r10
            Or.e$U r0 = (Or.e.U) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Or.e$U r0 = new Or.e$U
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.C
            kotlin.ResultKt.b(r10)
            goto L77
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            long r8 = r0.D
            java.lang.Object r7 = r0.C
            Or.e r7 = (Or.e) r7
            kotlin.ResultKt.b(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r10 = r10.j()
        L45:
            r5 = r8
            r8 = r7
            r7 = r10
            r9 = r5
            goto L5c
        L4a:
            kotlin.ResultKt.b(r10)
            Jr.e r10 = r7.userLocalDataSource
            r0.C = r7
            r0.D = r8
            r0.G = r4
            java.lang.Object r10 = r10.i(r8, r0)
            if (r10 != r1) goto L45
            goto L76
        L5c:
            boolean r2 = kotlin.Result.h(r7)
            if (r2 == 0) goto L77
            r2 = r7
            kotlin.Unit r2 = (kotlin.Unit) r2
            Pr.f<Pr.a> r8 = r8.userSyncEventPublisher
            Pr.d$p r2 = new Pr.d$p
            r2.<init>(r9)
            r0.C = r7
            r0.G = r3
            java.lang.Object r8 = r8.a(r2, r0)
            if (r8 != r1) goto L77
        L76:
            return r1
        L77:
            java.lang.Throwable r8 = kotlin.Result.e(r7)
            if (r8 == 0) goto L80
            r8.getMessage()
        L80:
            boolean r7 = kotlin.Result.h(r7)
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.y(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Rr.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object z(long r5, kotlin.coroutines.Continuation<? super Qr.m> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof Or.e.C0870u
            if (r0 == 0) goto L13
            r0 = r7
            Or.e$u r0 = (Or.e.C0870u) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Or.e$u r0 = new Or.e$u
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r4 = r7.j()
            goto L45
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r7)
            Jr.e r4 = r4.userLocalDataSource
            r0.E = r3
            java.lang.Object r4 = r4.H(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            boolean r5 = kotlin.Result.h(r4)
            r6 = 0
            if (r5 == 0) goto L56
            Kr.d r4 = (Kr.UserEntity) r4
            if (r4 == 0) goto L55
            Qr.m r4 = Qr.v.c(r4)
            goto L56
        L55:
            r4 = r6
        L56:
            java.lang.Object r4 = kotlin.Result.b(r4)
            java.lang.Throwable r5 = kotlin.Result.e(r4)
            if (r5 == 0) goto L63
            r5.getMessage()
        L63:
            boolean r5 = kotlin.Result.g(r4)
            if (r5 == 0) goto L6a
            return r6
        L6a:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Or.e.z(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
