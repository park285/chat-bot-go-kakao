package as;

import Tt.DrawerSQLiteErrorLoggingInfo;
import android.database.Cursor;
import android.database.SQLException;
import com.kakao.talk.drawer.error.DrawerNonCrashException;
import cs.C1916c;
import cs.C1917d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1560c;
import ry0.C2774b0;
import ry0.C2804o0;
import ry0.InterfaceC1569i;

/* JADX INFO: renamed from: as.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H%¢\u0006\u0004\b\u0007\u0010\bJ<\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\tH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H%¢\u0006\u0004\b\u0011\u0010\bJ<\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\tH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H¥@¢\u0006\u0004\b\u0019\u0010\u001aJS\u0010\u001e\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u001623\b\u0002\u0010\u000e\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bH\u0097@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H%¢\u0006\u0004\b \u0010!JB\u0010#\u001a\u00020\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\r0\tH\u0017¢\u0006\u0004\b#\u0010$J\u008d\u0001\u00104\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\u00062\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010\u00062\b\u0010.\u001a\u0004\u0018\u00010\u00062\b\u0010/\u001a\u0004\u0018\u00010\u00062\b\u00100\u001a\u0004\u0018\u00010\u00062\b\u00101\u001a\u0004\u0018\u00010'2\b\u00102\u001a\u0004\u0018\u00010*2\b\u00103\u001a\u0004\u0018\u00010*H%¢\u0006\u0004\b4\u00105J<\u00107\u001a\u00020'2\u0006\u0010\u0013\u001a\u00020\u00122#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110'¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\r0\tH\u0017¢\u0006\u0004\b7\u00108J(\u00109\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u00103\u001a\u00020*H§@¢\u0006\u0004\b9\u0010:J'\u0010;\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u00103\u001a\u00020*H'¢\u0006\u0004\b;\u0010<Jj\u0010A\u001a\u00020'2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162K\u0010@\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020?0>H\u0017¢\u0006\u0004\bA\u0010BJG\u0010C\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*2\b\u00102\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010*2\b\u00103\u001a\u0004\u0018\u00010*H'¢\u0006\u0004\bC\u0010DJ-\u0010F\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010.\u001a\u00020\u0006H%¢\u0006\u0004\bF\u0010GJD\u0010H\u001a\u00020'2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u00062#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110'¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\r0\tH\u0017¢\u0006\u0004\bH\u0010IJR\u0010J\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0006\u0010.\u001a\u00020\u00062#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110'¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\r0\tH\u0017¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\rH'¢\u0006\u0004\bL\u0010\u0003J\u001f\u0010N\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0MH\u0017¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u0006H%¢\u0006\u0004\bP\u0010QJ'\u0010R\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0MH\u0017¢\u0006\u0004\bR\u0010SJ&\u0010T\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00062\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\b\u0012\u0004\u0012\u00020'0VH'¢\u0006\u0004\bW\u0010XJ\u0010\u0010Y\u001a\u00020'H§@¢\u0006\u0004\bY\u0010ZJ*\u0010^\u001a\u0004\u0018\u00010\u00062\u0006\u0010[\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H§@¢\u0006\u0004\b^\u0010_J6\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010[\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H§@¢\u0006\u0004\ba\u0010bJ6\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H§@¢\u0006\u0004\bc\u0010bJ.\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H§@¢\u0006\u0004\be\u0010fJJ\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010[\u001a\u00020\u00062\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0006\u0010h\u001a\u00020\u00062\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0004\bj\u0010kJB\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010[\u001a\u00020\u00062\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u00162\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0004\bl\u0010mJ6\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010[\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H§@¢\u0006\u0004\bn\u0010bJ&\u0010o\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u00062\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0004\bo\u0010UJ\u0018\u0010p\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H§@¢\u0006\u0004\bp\u0010qJ\u001a\u0010r\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u0006H§@¢\u0006\u0004\br\u0010qJ(\u0010s\u001a\u0004\u0018\u00010\u00062\u0006\u0010[\u001a\u00020\u00062\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0004\bs\u0010UJ\u001a\u0010t\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u0006H§@¢\u0006\u0004\bt\u0010qJ\u001a\u0010u\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u0006H§@¢\u0006\u0004\bu\u0010qJ6\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010v\u001a\u00020\u0006H§@¢\u0006\u0004\bw\u0010xJR\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010[\u001a\u00020\u00062\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0006\u0010y\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\u00062\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0004\bz\u0010{J\"\u0010|\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H§@¢\u0006\u0004\b|\u0010}J\"\u0010~\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H§@¢\u0006\u0004\b~\u0010}J\"\u0010\u007f\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H§@¢\u0006\u0004\b\u007f\u0010}J(\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H§@¢\u0006\u0005\b\u0080\u0001\u0010}J(\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H§@¢\u0006\u0005\b\u0081\u0001\u0010}JB\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0007\u0010\u0082\u0001\u001a\u00020'2\u0006\u0010`\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H§@¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J;\u0010\u0086\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00160V2\u0007\u0010\u0085\u0001\u001a\u00020'2\b\b\u0002\u0010v\u001a\u00020\u00062\b\b\u0002\u0010`\u001a\u00020'H'¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J@\u0010\u0088\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00160V2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u00162\b\b\u0002\u0010v\u001a\u00020\u00062\b\b\u0002\u0010`\u001a\u00020'H'¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008a\u0001\u001a\u00020'2\u0007\u0010\u0085\u0001\u001a\u00020'H§@¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J!\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010V2\u0006\u0010d\u001a\u00020\u0006H'¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J/\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010%\u001a\u00020\u00062\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0005\b\u0090\u0001\u0010UJ1\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J*\u0010\u0093\u0001\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H§@¢\u0006\u0005\b\u0093\u0001\u0010_J\u001a\u0010\u0094\u0001\u001a\u00020'2\u0006\u0010%\u001a\u00020\u0006H§@¢\u0006\u0005\b\u0094\u0001\u0010qJ1\u0010\u0096\u0001\u001a\u00020'2\r\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H'¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J2\u0010\u0098\u0001\u001a\u00020'2\r\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H§@¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001a\u0010\u009a\u0001\u001a\u00020'2\u0006\u0010[\u001a\u00020\u0006H§@¢\u0006\u0005\b\u009a\u0001\u0010qJ(\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010v\u001a\u00020'H'¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J0\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010`\u001a\u00020'2\u0006\u0010v\u001a\u00020'H'¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J2\u0010 \u0001\u001a\u00030\u009f\u00012\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\u0006\u0010`\u001a\u00020'2\u0006\u0010v\u001a\u00020'H'¢\u0006\u0006\b \u0001\u0010¡\u0001J!\u0010¢\u0001\u001a\u00020'2\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H'¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001a\u0010¤\u0001\u001a\u00020'2\u0006\u0010(\u001a\u00020'H'¢\u0006\u0006\b¤\u0001\u0010¥\u0001J$\u0010¦\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H'¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001d\u0010©\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010¨\u0001\u001a\u00020\u0006H§@¢\u0006\u0005\b©\u0001\u0010qJ\u001b\u0010«\u0001\u001a\u00030ª\u00012\u0006\u0010&\u001a\u00020\u0006H§@¢\u0006\u0005\b«\u0001\u0010qJ$\u0010¬\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H§@¢\u0006\u0005\b¬\u0001\u0010}J$\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u0006H§@¢\u0006\u0005\b\u00ad\u0001\u0010}J\u0012\u0010®\u0001\u001a\u00020\u0006H§@¢\u0006\u0005\b®\u0001\u0010ZJ2\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010¯\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b°\u0001\u0010\u0092\u0001J2\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010¯\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b±\u0001\u0010\u0092\u0001J9\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0007\u0010¯\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0005\b3\u0010³\u0001J2\u0010µ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\bµ\u0001\u0010\u0092\u0001J2\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b¶\u0001\u0010\u0092\u0001J;\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b·\u0001\u0010³\u0001J;\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b¸\u0001\u0010³\u0001J2\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010¹\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\bº\u0001\u0010\u0092\u0001J;\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0007\u0010¹\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b»\u0001\u0010³\u0001J2\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0007\u0010¼\u0001\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H'¢\u0006\u0006\b½\u0001\u0010¾\u0001J)\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b¿\u0001\u0010À\u0001J2\u0010Ã\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010Á\u0001\u001a\u00020\u00062\u0007\u0010Â\u0001\u001a\u00020\u0006H§@¢\u0006\u0005\bÃ\u0001\u0010_J8\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\r\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J1\u0010È\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010Ç\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H'¢\u0006\u0006\bÈ\u0001\u0010¾\u0001J$\u0010É\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H'¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J-\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H'¢\u0006\u0006\bË\u0001\u0010Ì\u0001J$\u0010Í\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010v\u001a\u00020'H'¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J$\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H§@¢\u0006\u0005\bÏ\u0001\u0010}J$\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H'¢\u0006\u0006\bÐ\u0001\u0010§\u0001J$\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H§@¢\u0006\u0005\bÑ\u0001\u0010}J-\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H§@¢\u0006\u0005\bÒ\u0001\u0010_J/\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\r\u0010Ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H'¢\u0006\u0006\bÔ\u0001\u0010Õ\u0001J%\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00012\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H§@¢\u0006\u0005\b×\u0001\u0010}J#\u0010Ù\u0001\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0007\u0010Ø\u0001\u001a\u00020\u0006H'¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u001a\u0010Û\u0001\u001a\u00020'2\u0006\u0010%\u001a\u00020\u0006H'¢\u0006\u0006\bÛ\u0001\u0010Ü\u0001J\u001c\u0010Ý\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u0006H§@¢\u0006\u0005\bÝ\u0001\u0010qJ\u001c\u0010Þ\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u0006H§@¢\u0006\u0005\bÞ\u0001\u0010qJ\u001c\u0010ß\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u0006H'¢\u0006\u0006\bß\u0001\u0010à\u0001J%\u0010á\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u0006H'¢\u0006\u0006\bá\u0001\u0010§\u0001J\u001c\u0010â\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u0006H§@¢\u0006\u0005\bâ\u0001\u0010qJ%\u0010ã\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u0006H§@¢\u0006\u0005\bã\u0001\u0010}J&\u0010å\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010ä\u0001\u001a\u00020'H§@¢\u0006\u0006\bå\u0001\u0010À\u0001J/\u0010æ\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0007\u0010ä\u0001\u001a\u00020'H§@¢\u0006\u0006\bæ\u0001\u0010\u0092\u0001J\u001c\u0010ç\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u0006H'¢\u0006\u0006\bç\u0001\u0010à\u0001J%\u0010è\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u0006H'¢\u0006\u0006\bè\u0001\u0010§\u0001J%\u0010é\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010ä\u0001\u001a\u00020'H'¢\u0006\u0006\bé\u0001\u0010ê\u0001J.\u0010ë\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u00062\u0007\u0010ä\u0001\u001a\u00020'H'¢\u0006\u0006\bë\u0001\u0010ì\u0001J6\u0010ð\u0001\u001a\u00030ï\u00012\u0006\u0010%\u001a\u00020\u00062\u0007\u0010í\u0001\u001a\u00020\u00062\u0007\u0010î\u0001\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\bð\u0001\u0010³\u0001J+\u0010ò\u0001\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0007\u0010ñ\u0001\u001a\u00020\u0006H'¢\u0006\u0006\bò\u0001\u0010ó\u0001J5\u0010ö\u0001\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0007\u0010ô\u0001\u001a\u00020\u00062\u0007\u0010õ\u0001\u001a\u00020\u00062\u0007\u0010ñ\u0001\u001a\u00020\u0006H'¢\u0006\u0006\bö\u0001\u0010÷\u0001J5\u0010ú\u0001\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u00062\u0007\u0010ø\u0001\u001a\u00020\u00062\u0007\u0010ù\u0001\u001a\u00020\u0006H'¢\u0006\u0006\bú\u0001\u0010÷\u0001J8\u0010û\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010`\u001a\u00020'H'¢\u0006\u0006\bû\u0001\u0010ü\u0001JA\u0010þ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0007\u0010ý\u0001\u001a\u00020'2\u0006\u0010`\u001a\u00020'H'¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J2\u0010\u0080\u0002\u001a\t\u0012\u0005\u0012\u00030Ö\u00010\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b\u0080\u0002\u0010\u0092\u0001J\"\u0010\u0083\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\b\u0010\u0082\u0002\u001a\u00030\u0081\u0002H'¢\u0006\u0006\b\u0083\u0002\u0010\u0084\u0002J6\u0010\u0085\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\r\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002JJ\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010\u0087\u0002\u001a\u00020\u00062\u0007\u0010\u0088\u0002\u001a\u00020\u00062\r\u0010\u0089\u0002\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002JJ\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0007\u0010\u0087\u0002\u001a\u00020\u00062\u0007\u0010\u0088\u0002\u001a\u00020\u00062\r\u0010\u0089\u0002\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\b\u008c\u0002\u0010\u008b\u0002J6\u0010\u008d\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\r\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u00162\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u0016H§@¢\u0006\u0006\b\u008d\u0002\u0010\u0086\u0002JG\u0010\u0091\u0002\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0007\u0010\u008e\u0002\u001a\u00020\u00062\u0007\u0010\u008f\u0002\u001a\u00020\u00062\r\u0010\u0090\u0002\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0007\u0010ñ\u0001\u001a\u00020\u0006H§@¢\u0006\u0006\b\u0091\u0002\u0010\u0092\u0002J\u001c\u0010\u0093\u0002\u001a\u00020'2\b\u0010\u0082\u0002\u001a\u00030\u0081\u0002H'¢\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J\"\u0010\u0095\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\b\u0010\u0082\u0002\u001a\u00030\u0081\u0002H'¢\u0006\u0006\b\u0095\u0002\u0010\u0084\u0002J$\u0010\u0097\u0002\u001a\t\u0012\u0005\u0012\u00030\u0096\u00020\u00162\b\u0010\u0082\u0002\u001a\u00030\u0081\u0002H§@¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002JO\u0010\u009b\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010[\u001a\u00020\u00062\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0007\u0010\u0099\u0002\u001a\u00020\u00062\u0007\u0010\u009a\u0002\u001a\u00020\u00062\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J'\u0010\u009e\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\r\u0010\u009d\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0005\b\u009e\u0002\u0010\u001aJ)\u0010\u009f\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010v\u001a\u00020'H§@¢\u0006\u0006\b\u009f\u0002\u0010À\u0001J)\u0010 \u0002\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00062\r\u0010\u009d\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0005\b \u0002\u0010UJ$\u0010¡\u0002\u001a\u0004\u0018\u00010*2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H'¢\u0006\u0006\b¡\u0002\u0010¢\u0002J#\u0010£\u0002\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u0006H'¢\u0006\u0006\b£\u0002\u0010¤\u0002J#\u0010¥\u0002\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0007\u0010²\u0001\u001a\u00020\u0006H§@¢\u0006\u0005\b¥\u0002\u0010}J0\u0010¨\u0002\u001a\t\u0012\u0005\u0012\u00030§\u00020\u00162\u0006\u0010%\u001a\u00020\u00062\r\u0010¦\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H§@¢\u0006\u0005\b¨\u0002\u0010UJA\u0010ª\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0007\u0010¼\u0001\u001a\u00020\u00062\u0007\u0010©\u0002\u001a\u00020'2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0006\u0010`\u001a\u00020'H§@¢\u0006\u0006\bª\u0002\u0010«\u0002J/\u0010\u00ad\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0007\u0010¬\u0002\u001a\u00020\u0006H'¢\u0006\u0006\b\u00ad\u0002\u0010®\u0002J>\u0010°\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010g\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0007\u0010¬\u0002\u001a\u00020\u00062\r\u0010¯\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H'¢\u0006\u0006\b°\u0002\u0010±\u0002J-\u0010²\u0002\u001a\u0004\u0018\u00010\u00042\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0007\u0010¬\u0002\u001a\u00020\u0006H'¢\u0006\u0006\b²\u0002\u0010³\u0002J$\u0010´\u0002\u001a\u0004\u0018\u00010\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H§@¢\u0006\u0005\b´\u0002\u0010}R!\u0010º\u0002\u001a\u00030µ\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0002\u0010·\u0002\u001a\u0006\b¸\u0002\u0010¹\u0002¨\u0006»\u0002"}, d2 = {"Las/k;", "", "<init>", "()V", "Lcs/c;", "chatLogEntity", "", "v1", "(Lcs/c;)J", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "rowId", "", "block", "E1", "(Lcs/c;Lkotlin/jvm/functions/Function1;)J", "C1", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "D1", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/jvm/functions/Function1;)J", "", "chatLogEntities", "", "w1", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "rowIds", "Lkotlin/coroutines/Continuation;", "z1", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x1", "(Ljava/util/List;)[J", "chatLogList", "y1", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)[J", "chatId", "chatLogId", "", "type", "userId", "", "message", "attachment", "createdAt", "deletedAt", "clientMessageId", "prevId", "referer", "supplement", "v", "M1", "(JJLjava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)I", "updatedCount", "Q1", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/jvm/functions/Function1;)I", "O1", "(JJLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P1", "(JJLjava/lang/String;)I", "chatLogs", "Lkotlin/Function3;", "Lhs/o0;", "mergedVFieldSupplier", "L1", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;)I", "N1", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I", "chatLogIds", "I1", "(JLjava/util/List;J)I", "K1", "(Lcom/kakao/talk/db/model/chatlog/c;JLkotlin/jvm/functions/Function1;)I", "J1", "(JLjava/util/List;JLkotlin/jvm/functions/Function1;)I", "f", "Lkotlin/Function0;", "g", "(Lkotlin/jvm/functions/Function0;)V", "k", "(J)V", "l", "(JLkotlin/jvm/functions/Function0;)V", "o", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LKw0/v;", "i0", "()LKw0/v;", "q", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatIdLessThan", "firstId", "lastId", "x0", "(JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "limit", "W", "(IJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d0", "logId", "e0", "(IJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "types", "checkedId", "offChatRoomIds", "X", "(IJLjava/util/List;JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Y", "(IJLjava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "S", "K0", "R0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "I0", "y0", "z0", "L0", "offset", "E", "(IJIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createdAfter", "D", "(IJLjava/util/List;JJLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f1", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m1", "n1", "t1", "u1", "cursorOffset", "B", "(IIJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "msgType", "C", "(IJI)LKw0/v;", "F", "(Ljava/util/List;JI)LKw0/v;", "k0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "H1", "(J)LKw0/v;", "ids", "s0", "a0", "(JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "O", "P", "chatIds", "M", "(Ljava/util/List;JJ)I", "Q", "(Ljava/util/List;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "K", "(II)Ljava/util/List;", "L", "(III)Ljava/util/List;", "Landroid/database/Cursor;", "J", "(Ljava/util/List;II)Landroid/database/Cursor;", "N", "(Ljava/util/List;)I", "r", "(I)I", "w", "(JJ)Lcs/c;", "id", "o1", "LTt/q;", "V0", "I", "Z0", "W0", "lastSeenLogId", "u", "z", "threadId", "(JJJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "from", "x", "s", "y", "t", "findChatLogId", "c1", "g0", "chatRoomId", "b1", "(JJI)Ljava/util/List;", "j1", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startId", "endId", "h1", "mediaTypes", "k1", "(JLjava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "A", "B0", "(JJ)Ljava/lang/Long;", "C0", "(JJJ)Ljava/lang/Long;", "a1", "(JI)Ljava/lang/Long;", "X0", "p", "F0", "G0", "chatLogIdList", "U0", "(JLjava/util/List;)Ljava/util/List;", "Las/n;", "H0", "clientMsgId", "l0", "(JJ)I", "n0", "(J)I", "v0", "D0", "E0", "(J)Lcs/c;", "A0", "S0", "M0", "feedType", "O0", "J0", "T0", "N0", "P0", "(JI)Lcs/c;", "Q0", "(JJI)Lcs/c;", "cur", "max", "Las/c0;", "Y0", "meId", "r1", "(JJJ)I", "oldReadLogId", "newReadLogId", "i1", "(JJJJ)I", "to", "ignoreId", "j0", "d1", "(JJII)Ljava/util/List;", "since", "e1", "(JJIII)Ljava/util/List;", "g1", "Lz5/j;", "query", "l1", "(Lz5/j;)Ljava/util/List;", "Z", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterId", "untilId", "excludeTypes", "c0", "(JJJLjava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f0", "h0", "lastReadLogId", "lastLogId", "notInTypes", "w0", "(JJJLjava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m0", "(Lz5/j;)I", "u0", "Las/w;", "r0", "(Lz5/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startMillis", "endMillis", "t0", "(JLjava/util/List;JJLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logIds", "b0", "p1", "j", "s1", "(JJ)Ljava/lang/String;", "p0", "(JJ)J", "o0", "threadIds", "Las/P0;", "q0", "createAt", "q1", "(JILjava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openChatThreshold", "G", "(Ljava/util/List;J)Ljava/util/List;", "exceptedChatIdList", "H", "(Ljava/util/List;JLjava/util/List;)Ljava/util/List;", "T", "(JJJ)Lcs/c;", "V", "Lhs/b0;", "a", "Lkotlin/Lazy;", "U", "()Lhs/b0;", "chatLogTransaction", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class AbstractC1644k {
    public static final int b = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy chatLogTransaction = LazyKt__LazyJVMKt.b(new Function0() { // from class: as.g
        public final Object invoke() {
            return AbstractC1644k.e();
        }
    });

    /* JADX INFO: renamed from: as.k$a */
    /* JADX INFO: compiled from: ChatLogDao.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.ChatLogDao", f = "ChatLogDao.kt", l = {87, 93, 96}, m = "insertAllWithTransaction$suspendImpl")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public /* synthetic */ Object F;
        public int H;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return AbstractC1644k.B1(AbstractC1644k.this, null, null, this);
        }
    }

    /* JADX INFO: renamed from: as.k$b */
    /* JADX INFO: compiled from: ChatLogDao.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.database.dao.ChatLogDao$insertAllWithTransaction$2", f = "ChatLogDao.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<long[], Continuation<? super Unit>, Object> {
        public int C;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(long[] jArr, Continuation<? super Unit> continuation) {
            return create(jArr, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            return Unit.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object A1(AbstractC1644k abstractC1644k, List list, Function2 function2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertAllWithTransaction");
        }
        if ((i & 2) != 0) {
            function2 = new b(null);
        }
        return abstractC1644k.z1(list, function2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object B1(as.AbstractC1644k r11, java.util.List<cs.C1916c> r12, kotlin.jvm.functions.Function2<? super long[], ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super long[]> r14) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: as.AbstractC1644k.B1(as.k, java.util.List, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ long F1(AbstractC1644k abstractC1644k, C1916c c1916c, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertWithTransaction");
        }
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: as.j
                public final Object invoke(Object obj2) {
                    return AbstractC1644k.G1(((Long) obj2).longValue());
                }
            };
        }
        return abstractC1644k.E1(c1916c, function1);
    }

    public static final Unit G1(long j) {
        return Unit.a;
    }

    public static final C2774b0 e() {
        return new C2774b0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void h(AbstractC1644k abstractC1644k, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteAllWithTransaction");
        }
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: as.h
                public final Object invoke() {
                    return AbstractC1644k.i();
                }
            };
        }
        abstractC1644k.g(function0);
    }

    public static final Unit i() {
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(AbstractC1644k abstractC1644k, long j, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteChatLogsByChatIdWithTransaction");
        }
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: as.i
                public final Object invoke() {
                    return AbstractC1644k.n();
                }
            };
        }
        abstractC1644k.l(j, function0);
    }

    public static final Unit n() {
        return Unit.a;
    }

    public abstract List<C1916c> A(long chatId, long start, int limit);

    public abstract C1916c A0(long chatId, long threadId);

    public abstract Object B(int i, int i2, long j, long j2, long j3, Continuation<? super List<C1916c>> continuation);

    public abstract Long B0(long chatId, long chatLogId);

    public abstract Kw0.v<List<C1916c>> C(int msgType, long offset, int limit);

    public abstract Long C0(long chatId, long threadId, long chatLogId);

    public abstract long C1(C1916c chatLogEntity) throws SQLException;

    public abstract Object D(int i, long j, List<Integer> list, long j2, long j3, List<Long> list2, Continuation<? super List<C1916c>> continuation);

    public abstract Object D0(long j, Continuation<? super C1916c> continuation);

    public long D1(com.kakao.talk.db.model.chatlog.c chatLog, Function1<? super Long, Unit> block) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(block, "block");
        long jC1 = C1(C1917d.c(chatLog));
        if (jC1 != -1) {
            U().B(chatLog);
        }
        block.invoke(Long.valueOf(jC1));
        return jC1;
    }

    public abstract Object E(int i, long j, int i2, long j2, Continuation<? super List<C1916c>> continuation);

    public abstract C1916c E0(long chatId);

    public long E1(C1916c chatLogEntity, Function1<? super Long, Unit> block) {
        Intrinsics.j(chatLogEntity, "chatLogEntity");
        Intrinsics.j(block, "block");
        long jV1 = v1(chatLogEntity);
        com.kakao.talk.db.model.chatlog.c cVarB = C1917d.b(chatLogEntity);
        if (jV1 != -1) {
            U().B(cVarB);
        }
        block.invoke(Long.valueOf(jV1));
        return jV1;
    }

    public abstract Kw0.v<List<C1916c>> F(List<Integer> types, long offset, int limit);

    public abstract Object F0(long j, long j2, Continuation<? super C1916c> continuation);

    public abstract List<C1916c> G(List<Integer> types, long openChatThreshold);

    public abstract Object G0(long j, long j2, long j3, Continuation<? super C1916c> continuation);

    public abstract List<C1916c> H(List<Integer> types, long openChatThreshold, List<Long> exceptedChatIdList);

    public abstract Object H0(long j, long j2, Continuation<? super ChatLogEntityWithDeleted> continuation);

    public abstract Kw0.v<Boolean> H1(long logId);

    public abstract Object I(long j, long j2, Continuation<? super C1916c> continuation);

    public abstract Object I0(long j, Continuation<? super C1916c> continuation);

    public abstract int I1(long chatId, List<Long> chatLogIds, long deletedAt);

    public abstract Cursor J(List<Long> ids, int limit, int offset);

    public abstract Object J0(long j, long j2, int i, Continuation<? super C1916c> continuation);

    public int J1(long chatId, List<? extends com.kakao.talk.db.model.chatlog.c> chatLogList, long deletedAt, Function1<? super Integer, Unit> block) {
        Intrinsics.j(chatLogList, "chatLogList");
        Intrinsics.j(block, "block");
        List<? extends com.kakao.talk.db.model.chatlog.c> list = chatLogList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((com.kakao.talk.db.model.chatlog.c) it.next()).getId()));
        }
        int iI1 = I1(chatId, arrayList, deletedAt);
        try {
            Result.Companion companion = Result.D;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : chatLogList) {
                com.kakao.talk.db.model.chatlog.c cVar = (com.kakao.talk.db.model.chatlog.c) obj;
                if (cVar.v.D() || cVar.v.E()) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC1569i.a.a(C1560c.a, new DrawerNonCrashException("유실 체크된 챗로그 나에게 삭제(" + iI1 + ") / deletedSize : " + chatLogList.size() + " / chatRoomId : " + chatId), null, 2, null);
            }
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
        if (iI1 > 0) {
            U().m(chatLogList, deletedAt);
        }
        block.invoke(Integer.valueOf(iI1));
        return iI1;
    }

    public abstract List<C1916c> K(int limit, int offset);

    public abstract Object K0(long j, List<Long> list, Continuation<? super Long> continuation);

    public int K1(com.kakao.talk.db.model.chatlog.c chatLog, long deletedAt, Function1<? super Integer, Unit> block) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(block, "block");
        int iI1 = I1(chatLog.getChatRoomId(), kotlin.collections.i.listOf(Long.valueOf(chatLog.getId())), deletedAt);
        if (iI1 > 0) {
            U().l(chatLog, deletedAt);
        }
        try {
            Result.Companion companion = Result.D;
            if (chatLog.v.E() || chatLog.v.D()) {
                InterfaceC1569i.a.a(C1560c.a, new DrawerNonCrashException("유실 체크된 챗로그 나에게 삭제(" + iI1 + ") / deletedSize : 1 / chatLogId : " + chatLog.getId() + " / chatRoomId : " + chatLog.getChatRoomId()), null, 2, null);
            }
            Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            Result.b(ResultKt.a(th));
        }
        block.invoke(Integer.valueOf(iI1));
        return iI1;
    }

    public abstract List<C1916c> L(int type, int limit, int offset);

    public abstract Object L0(long j, Continuation<? super Long> continuation);

    public int L1(List<? extends com.kakao.talk.db.model.chatlog.c> chatLogs, Function3<? super Long, ? super Long, ? super com.kakao.talk.db.model.chatlog.c, C2804o0> mergedVFieldSupplier) {
        Intrinsics.j(chatLogs, "chatLogs");
        Intrinsics.j(mergedVFieldSupplier, "mergedVFieldSupplier");
        int iP1 = 0;
        for (com.kakao.talk.db.model.chatlog.c cVar : chatLogs) {
            Pair pairA = TuplesKt.a(Long.valueOf(cVar.getChatRoomId()), Long.valueOf(cVar.getId()));
            long jLongValue = ((Number) pairA.c()).longValue();
            long jLongValue2 = ((Number) pairA.d()).longValue();
            AbstractC1644k abstractC1644k = this;
            iP1 += abstractC1644k.P1(jLongValue, jLongValue2, ((C2804o0) mergedVFieldSupplier.invoke(Long.valueOf(jLongValue), Long.valueOf(jLongValue2), cVar)).toString());
            this = abstractC1644k;
        }
        return iP1;
    }

    public abstract int M(List<Long> chatIds, long firstId, long lastId);

    public abstract Object M0(long j, long j2, Continuation<? super C1916c> continuation);

    public abstract int M1(long chatId, long chatLogId, Integer type, Long userId, String message, String attachment, Long createdAt, Long deletedAt, Long clientMessageId, Long prevId, Integer referer, String supplement, String v);

    public abstract int N(List<Long> ids);

    public abstract C1916c N0(long chatId, long threadId);

    public abstract int N1(long chatId, long chatLogId, String message, String supplement, String attachment, String v);

    public abstract Object O(long j, long j2, long j3, Continuation<? super Integer> continuation);

    public abstract Object O0(long j, int i, Continuation<? super C1916c> continuation);

    public abstract Object O1(long j, long j2, String str, Continuation<? super Integer> continuation);

    public abstract Object P(long j, Continuation<? super Integer> continuation);

    public abstract C1916c P0(long chatId, int feedType);

    public abstract int P1(long chatId, long chatLogId, String v);

    public abstract Object Q(List<Long> list, long j, long j2, Continuation<? super Integer> continuation);

    public abstract C1916c Q0(long chatId, long threadId, int feedType);

    public int Q1(com.kakao.talk.db.model.chatlog.c chatLog, Function1<? super Integer, Unit> block) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(block, "block");
        C1916c c1916cC = C1917d.c(chatLog);
        int iM1 = M1(c1916cC.getChatId(), c1916cC.getChatLogId(), c1916cC.getType(), c1916cC.getUserId(), c1916cC.getMessage(), c1916cC.getAttachment(), c1916cC.getCreatedAt(), c1916cC.getDeletedAt(), c1916cC.getClientMessageId(), c1916cC.getPrevId(), c1916cC.getReferer(), c1916cC.getSupplement(), c1916cC.getV());
        if (iM1 > 0) {
            U().E(chatLog);
        }
        block.invoke(Integer.valueOf(iM1));
        return iM1;
    }

    public abstract Object R(long j, Continuation<? super Integer> continuation);

    public abstract Object R0(long j, Continuation<? super Long> continuation);

    public abstract Object S(int i, long j, long j2, long j3, Continuation<? super List<Long>> continuation);

    public abstract Object S0(long j, Continuation<? super C1916c> continuation);

    public abstract C1916c T(long chatId, long chatLogId, long openChatThreshold);

    public abstract C1916c T0(long chatId);

    public final C2774b0 U() {
        return (C2774b0) this.chatLogTransaction.getValue();
    }

    public abstract List<C1916c> U0(long chatId, List<Long> chatLogIdList);

    public abstract Object V(long j, long j2, Continuation<? super Long> continuation);

    public abstract Object V0(long j, Continuation<? super DrawerSQLiteErrorLoggingInfo> continuation);

    public abstract Object W(int i, long j, long j2, long j3, Continuation<? super List<C1916c>> continuation);

    public abstract Object W0(Continuation<? super Long> continuation);

    public abstract Object X(int i, long j, List<Integer> list, long j2, List<Long> list2, Continuation<? super List<C1916c>> continuation);

    public abstract Object X0(long j, long j2, Continuation<? super C1916c> continuation);

    public abstract Object Y(int i, long j, List<Integer> list, List<Long> list2, Continuation<? super List<C1916c>> continuation);

    public abstract Object Y0(long j, long j2, long j3, int i, Continuation<? super MaxChatLogIdAndCount> continuation);

    public abstract Object Z(List<Long> list, List<Long> list2, Continuation<? super List<C1916c>> continuation);

    public abstract Object Z0(long j, long j2, Continuation<? super C1916c> continuation);

    public abstract Object a0(long j, long j2, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Long a1(long chatId, int offset);

    public abstract Object b0(List<Long> list, Continuation<? super List<C1916c>> continuation);

    public abstract List<C1916c> b1(long chatRoomId, long threadId, int limit);

    public abstract Object c0(long j, long j2, long j3, List<Integer> list, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object c1(long j, long j2, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object d0(int i, long j, long j2, long j3, Continuation<? super List<C1916c>> continuation);

    public abstract List<C1916c> d1(long chatId, long chatLogId, int type, int limit);

    public abstract Object e0(int i, long j, long j2, Continuation<? super List<C1916c>> continuation);

    public abstract List<C1916c> e1(long chatId, long chatLogId, int type, int since, int limit);

    public abstract void f();

    public abstract Object f0(long j, long j2, long j3, List<Integer> list, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object f1(long j, long j2, Continuation<? super Long> continuation);

    public void g(Function0<Unit> block) {
        Intrinsics.j(block, "block");
        f();
        U().j();
        block.invoke();
    }

    public abstract Object g0(long j, long j2, long j3, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object g1(long j, long j2, int i, Continuation<? super List<ChatLogEntityWithDeleted>> continuation);

    public abstract Object h0(List<Long> list, List<Integer> list2, Continuation<? super List<Long>> continuation);

    public abstract Object h1(long j, long j2, long j3, Continuation<? super List<C1916c>> continuation);

    public abstract Kw0.v<Integer> i0();

    public abstract int i1(long chatId, long oldReadLogId, long newReadLogId, long meId);

    public abstract Object j(long j, List<Long> list, Continuation<? super Unit> continuation);

    public abstract int j0(long chatId, long from, long to, long ignoreId);

    public abstract Object j1(long j, int i, Continuation<? super List<C1916c>> continuation);

    public abstract void k(long chatId);

    public abstract Object k0(int i, Continuation<? super Integer> continuation);

    public abstract Object k1(long j, List<Integer> list, int i, Continuation<? super List<C1916c>> continuation);

    public void l(long chatId, Function0<Unit> block) {
        Intrinsics.j(block, "block");
        k(chatId);
        U().n(chatId);
        block.invoke();
    }

    public abstract int l0(long chatId, long clientMsgId);

    public abstract List<C1916c> l1(z5.j query);

    public abstract int m0(z5.j query);

    public abstract Object m1(long j, long j2, Continuation<? super Long> continuation);

    public abstract int n0(long chatId);

    public abstract Object n1(long j, long j2, Continuation<? super Long> continuation);

    public abstract Object o(long j, List<Long> list, Continuation<? super Unit> continuation);

    public abstract Object o0(long j, long j2, Continuation<? super Long> continuation);

    public abstract Object o1(long j, Continuation<? super Long> continuation);

    public abstract C1916c p(long chatId, long chatLogId);

    public abstract long p0(long chatId, long threadId);

    public abstract Object p1(long j, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object q(Continuation<? super Integer> continuation);

    public abstract Object q0(long j, List<Long> list, Continuation<? super List<ThreadCount>> continuation);

    public abstract Object q1(long j, int i, List<Integer> list, int i2, Continuation<? super List<C1916c>> continuation);

    public abstract int r(int type);

    public abstract Object r0(z5.j jVar, Continuation<? super List<DateRange>> continuation);

    public abstract int r1(long chatId, long chatLogId, long meId);

    public abstract Object s(long j, long j2, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object s0(long j, List<Long> list, Continuation<? super List<Long>> continuation);

    public abstract String s1(long chatId, long chatLogId);

    public abstract Object t(long j, long j2, long j3, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object t0(long j, List<Integer> list, long j2, long j3, List<Long> list2, Continuation<? super List<C1916c>> continuation);

    public abstract Object t1(long j, long j2, Continuation<? super List<C1916c>> continuation);

    public abstract Object u(long j, long j2, int i, Continuation<? super List<C1916c>> continuation);

    public abstract List<C1916c> u0(z5.j query);

    public abstract Object u1(long j, long j2, Continuation<? super List<C1916c>> continuation);

    public abstract Object v(long j, long j2, long j3, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object v0(long j, Continuation<? super C1916c> continuation);

    public abstract long v1(C1916c chatLogEntity);

    public abstract C1916c w(long chatId, long logId);

    public abstract Object w0(long j, long j2, long j3, List<Integer> list, long j4, Continuation<? super C1916c> continuation);

    public abstract Object w1(List<C1916c> list, Continuation<? super long[]> continuation);

    public abstract Object x(long j, long j2, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object x0(long j, long j2, long j3, Continuation<? super Long> continuation);

    public abstract long[] x1(List<C1916c> chatLogEntities);

    public abstract Object y(long j, long j2, long j3, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object y0(long j, List<Long> list, Continuation<? super Long> continuation);

    public long[] y1(List<? extends com.kakao.talk.db.model.chatlog.c> chatLogList, Function1<? super long[], Unit> block) {
        Intrinsics.j(chatLogList, "chatLogList");
        Intrinsics.j(block, "block");
        List<? extends com.kakao.talk.db.model.chatlog.c> list = chatLogList;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C1917d.c((com.kakao.talk.db.model.chatlog.c) it.next()));
        }
        long[] jArrX1 = x1(arrayList);
        List listZip = CollectionsKt.zip(arrayList, ArraysKt___ArraysKt.c0(jArrX1));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listZip) {
            if (((Number) ((Pair) obj).d()).longValue() != -1) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add((C1916c) ((Pair) it2.next()).c());
        }
        U().w(C1917d.d(arrayList3));
        block.invoke(jArrX1);
        return jArrX1;
    }

    public abstract Object z(long j, long j2, int i, Continuation<? super List<C1916c>> continuation);

    public abstract Object z0(long j, Continuation<? super Long> continuation);

    public Object z1(List<C1916c> list, Function2<? super long[], ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super long[]> continuation) {
        return B1(this, list, function2, continuation);
    }
}
