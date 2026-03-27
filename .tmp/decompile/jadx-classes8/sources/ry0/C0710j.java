package ry0;

import Kp.d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import rx0.a;
import uy0.C1062d;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: Gq.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: HostConfig.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b¬\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t\"\u0014\u0010\u000e\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\t\"\u0014\u0010\u0010\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\t\"\u0014\u0010\u0012\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\t\"\u0014\u0010\u0014\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\t\"\u0014\u0010\u0016\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\t\"\u0014\u0010\u0018\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\t\"\u0014\u0010\u001a\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\t\"\u0014\u0010\u001c\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\t\"\u0014\u0010\u001e\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\t\"\u0014\u0010 \u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\t\"\u0014\u0010!\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\t\"\u0014\u0010\"\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t\"\u0014\u0010$\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\t\"\u0014\u0010&\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\t\"\u0014\u0010(\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\t\"\u0014\u0010*\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\t\"\u0014\u0010,\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\t\"\u0014\u0010.\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010\t\"\u0014\u00100\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\t\"\u0014\u00102\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\t\"\u0014\u00104\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010\t\"\u0014\u00106\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010\t\"\u0014\u00108\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010\t\"\u0014\u0010:\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010\t\"\u0014\u0010<\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010\t\"\u0014\u0010>\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010\t\"\u0014\u0010@\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\t\"\u0014\u0010B\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\t\"\u0014\u0010D\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010\t\"\u0014\u0010F\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010\t\"\u0014\u0010H\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\t\"\u0014\u0010J\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\t\"\u0014\u0010L\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010\t\"\u0014\u0010N\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bM\u0010\t\"\u0014\u0010P\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010\t\"\u0014\u0010R\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010\t\"\u0014\u0010T\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010\t\"\u0014\u0010V\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\t\"\u0014\u0010X\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\t\"\u0014\u0010Z\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\t\"\u0014\u0010\\\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\t\"\u0014\u0010^\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010\t\"\u0014\u0010`\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010\t\"\u0014\u0010b\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u0010\t\"\u0014\u0010d\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010\t\"\u0014\u0010f\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010\t\"\u0014\u0010h\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010\t\"\u0014\u0010j\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010\t\"\u0014\u0010l\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010\t\"\u0014\u0010n\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bm\u0010\t\"\u0014\u0010p\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010\t\"\u0014\u0010r\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010\t\"\u0014\u0010t\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010\t\"\u0014\u0010v\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010\t\"\u0014\u0010x\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bw\u0010\t\"\u0014\u0010z\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010\t\"\u0014\u0010|\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010\t\"\u0014\u0010~\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b}\u0010\t\"\u0015\u0010\u0080\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\t\"\u0016\u0010\u0082\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\t\"\u0016\u0010\u0084\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\t\"\u0016\u0010\u0086\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\t\"\u0016\u0010\u0088\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\t\"\u0016\u0010\u008a\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\t\"\u0016\u0010\u008c\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\t\"\u0016\u0010\u008e\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\t\"\u0016\u0010\u0090\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\t\"\u0016\u0010\u0092\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\t\"\u0016\u0010\u0094\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010\t\"\u0016\u0010\u0096\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010\t\"\u0016\u0010\u0098\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010\t\"\u0016\u0010\u009a\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010\t\"\u0016\u0010\u009c\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010\t\"\u0018\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010\t\"\u0016\u0010 \u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009f\u0001\u0010\t\"\u0016\u0010¢\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010\t\"\u0016\u0010¤\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b£\u0001\u0010\t\"\u0016\u0010¦\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¥\u0001\u0010\t\"\u0016\u0010¨\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b§\u0001\u0010\t\"\u0016\u0010ª\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b©\u0001\u0010\t\"\u0016\u0010¬\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b«\u0001\u0010\t\"\u001a\u0010¯\u0001\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b\u00ad\u0001\u0010\t\u001a\u0005\b\u001f\u0010®\u0001\"\u0016\u0010±\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b°\u0001\u0010\t\"\u0016\u0010³\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b²\u0001\u0010\t\"\u0016\u0010µ\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b´\u0001\u0010\t\"\u0016\u0010·\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¶\u0001\u0010\t\"\u0016\u0010¹\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¸\u0001\u0010\t\"\u0016\u0010»\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bº\u0001\u0010\t\"\u0016\u0010½\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¼\u0001\u0010\t\"\u0016\u0010¿\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¾\u0001\u0010\t\"\u0016\u0010Á\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÀ\u0001\u0010\t\"\u0016\u0010Ã\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÂ\u0001\u0010\t\"\u0016\u0010Å\u0001\u001a\u00020\u00008\u0006X\u0087D¢\u0006\u0007\n\u0005\bÄ\u0001\u0010\t\"\u0016\u0010Ç\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÆ\u0001\u0010\t\"\u0016\u0010É\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÈ\u0001\u0010\t\"\u0016\u0010Ë\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÊ\u0001\u0010\t\"\u0016\u0010Í\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÌ\u0001\u0010\t\"\u0016\u0010Ï\u0001\u001a\u00020\u00008\u0006X\u0087D¢\u0006\u0007\n\u0005\bÎ\u0001\u0010\t\"\u0016\u0010Ñ\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÐ\u0001\u0010\t\"\u0016\u0010Ó\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÒ\u0001\u0010\t\"\u0016\u0010Õ\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÔ\u0001\u0010\t\"\u0016\u0010×\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÖ\u0001\u0010\t\"\u0016\u0010Ù\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bØ\u0001\u0010\t\"\u0016\u0010Û\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÚ\u0001\u0010\t\"\u0016\u0010Ý\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÜ\u0001\u0010\t\"\u0016\u0010ß\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bÞ\u0001\u0010\t\"\u0016\u0010á\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bà\u0001\u0010\t\"\u0016\u0010ã\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bâ\u0001\u0010\t\"\u0016\u0010å\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bä\u0001\u0010\t\"\u0016\u0010ç\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bæ\u0001\u0010\t\"\u0016\u0010é\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bè\u0001\u0010\t\"\u0016\u0010ë\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bê\u0001\u0010\t\"\u0016\u0010í\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bì\u0001\u0010\t\"\u0016\u0010ï\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bî\u0001\u0010\t\"\u0016\u0010ñ\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bð\u0001\u0010\t\"\u0016\u0010ó\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bò\u0001\u0010\t\"\u0016\u0010õ\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bô\u0001\u0010\t\"\u0016\u0010÷\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bö\u0001\u0010\t\"\u0016\u0010ù\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bø\u0001\u0010\t\"\u0016\u0010û\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bú\u0001\u0010\t\"\u0016\u0010ý\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bü\u0001\u0010\t\"\u0016\u0010ÿ\u0001\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\bþ\u0001\u0010\t\"\u0016\u0010\u0081\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0080\u0002\u0010\t\"\u0016\u0010\u0083\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0082\u0002\u0010\t\"\u0016\u0010\u0085\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0084\u0002\u0010\t\"\u0016\u0010\u0087\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0002\u0010\t\"\u0016\u0010\u0089\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0088\u0002\u0010\t\"\u0016\u0010\u008b\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008a\u0002\u0010\t\"\u0016\u0010\u008d\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008c\u0002\u0010\t\"\u0016\u0010\u008f\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008e\u0002\u0010\t\"\u0016\u0010\u0091\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0090\u0002\u0010\t\"\u0016\u0010\u0093\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0092\u0002\u0010\t\"\u001a\u0010\u0095\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b\u0094\u0002\u0010\t\u001a\u0005\b\r\u0010®\u0001\"\u001a\u0010\u0097\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b\u0096\u0002\u0010\t\u001a\u0005\b\u000f\u0010®\u0001\"\u0016\u0010\u0099\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0098\u0002\u0010\t\"\u0016\u0010\u009b\u0002\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009a\u0002\u0010\t\"\u001a\u0010\u009d\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b\u009c\u0002\u0010\t\u001a\u0005\b\u0015\u0010®\u0001\"\u001a\u0010\u009f\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b\u009e\u0002\u0010\t\u001a\u0005\b\u0017\u0010®\u0001\"\u001a\u0010¡\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b \u0002\u0010\t\u001a\u0005\b\u001d\u0010®\u0001\"\u001a\u0010£\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b¢\u0002\u0010\t\u001a\u0005\b\u001b\u0010®\u0001\"\u001a\u0010¥\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b¤\u0002\u0010\t\u001a\u0005\b\u0011\u0010®\u0001\"\u001a\u0010§\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b¦\u0002\u0010\t\u001a\u0005\b\b\u0010®\u0001\"\u001a\u0010©\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b¨\u0002\u0010\t\u001a\u0005\b\u000b\u0010®\u0001\"\u001a\u0010«\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\bª\u0002\u0010\t\u001a\u0005\b\u0019\u0010®\u0001\"\u001a\u0010\u00ad\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b¬\u0002\u0010\t\u001a\u0005\b\u0005\u0010®\u0001\"\u001a\u0010¯\u0002\u001a\u00020\u00008\u0006¢\u0006\u000e\n\u0005\b®\u0002\u0010\t\u001a\u0005\b\u0013\u0010®\u0001¨\u0006°\u0002"}, d2 = {"", "n", "(Ljava/lang/String;)Ljava/lang/String;", "o", "LKp/d;", "a", "LKp/d;", "flavor", "b", "Ljava/lang/String;", "BREWERY_TALK_HOST", "c", "DEFAULT_DIGITAL_ITEM_DISK_HOST", "d", "PLUS_FRIEND_ROCKET_API_SERVICE_HOST", "e", "PLUS_FRIEND_ROCKET_MANAGING_API_SERVICE_HOST", "f", "PLUS_FRIEND_ROCKET_WEB_CENTER_SERVICE_HOST", "g", "PLUS_FRIEND_ROCKET_PERMALINK_HOST", "h", "BZM_RECEIPT_SERVICE_HOST", "i", "GAMEPLAY_INTERNAL_HOST", "j", "GAMEPLAY_GAMES_HOST", "k", "QR_CODE_SERVICE_HOST", "l", "BIZCHAT_API_SERVICE_HOST", "m", "M_UPLOAD_SERVICE_HOST", "SSL_ONLY_UPLOAD_SERVICE_HOST", "A_UPLOAD_SERVICE_HOST", "p", "P_UPLOAD_SERVICE_HOST", "q", "V_UPLOAD_SERVICE_HOST", "r", "O_DOWNLOAD_SERVICE_HOST", "s", "GP_UPLOAD_SERVICE_HOST", "t", "DIGITAL_ITEM_API_HOST", "u", "EMOTICON_HOST", "v", "EMOTICON_SHORT_HOST", "w", "BILLING_SERVICE_HOST", "x", "BILLING_WEB_HOST", "y", "BILLING_TAHITI_WEB_HOST", "z", "MAKERS_WEB_HOST", "A", "HAIRSHOP_WEB_HOST", "B", "HAIRSHOP_WEB_HOST_2", "C", "KAKAO_KAUTH_HOST", "D", "CORDER_WEB_HOST", "E", "KAKAO_KAPI_HOST", "F", "KAKAO_OAUTH_HOST", "G", "KAKAO_ACCOUNTS_HOST", "H", "ACCOUNT_APPS_HOST", "I", "KAKAO_FASHION_WEB_HOST", "J", "KAKAO_POSTY_WEB_HOST", "K", "GAME_CENTER_HOST", "L", "GAME_STORE_BRIDGE_HOST", "M", "KAKAOGAME_GAME_STORE_BRIDGE_HOST", "N", "KKO_GAME_STORE_BRIDGE_HOST", "O", "PLAYGAME_HOST", "P", "KAKAO_PLUS_WEB_HOST", "Q", "KAKAO_PAGE_SERVICE_HOST", "R", "KAKAO_BUY_WEB_HOST", "S", "KAKAO_TALK_STORE_WEB_HOST", "T", "KAKAO_TALK_STORE_ORDER_WEB_HOST", "U", "KAKAO_TALK_STORE_SEARCH_WEB_HOST", "V", "KAKAO_TV_SERVICE_HOST", "W", "EVENT_SERVICE_HOST", "X", "GIFT_TALK_WEB_SERVICE_HOST", "Y", "GIFT_WEB_SERVICE_HOST", "Z", "GIFT_EVENT_WEB_SERVICE_HOST", "a0", "GIFT_LINK_WEB_SERVICE_HOST", "b0", "KAKAO_OPENLINK_HOST", "c0", "KAKAO_ACCOUNT_TEMP_TOKEN_HOST", "d0", "MOIM_SERVICE_HOST", "e0", "MOIM_UPLOAD_HOST", "f0", "BIZ_MESSAGE_SERVICE_HOST", "g0", "BOOKING_HOST", "h0", "SURVEY_DOMAIN_HOST", "i0", "HELP_DOMAIN_HOST", "j0", "CS_CENTER_HOST", "k0", "BOOKING_DOMAIN_HOST", "l0", "MINI_BOOKING_DOMAIN_HOST", "m0", "PARTNER_BOOKING_DOMAIN_HOST", "n0", "CHATGPT_DOMAIN_HOST", "o0", "GOV_AI_DOMAIN_HOST", "p0", "TALKTIPS_DOMAIN_HOST", "q0", "OFFERWALL_DOMAIN_HOST", "r0", "PICKER_DOMAIN_HOST", "s0", "PILSNER_HOST", "t0", "PLUSFREIND_ADVERTISE_INFO_HOST", "u0", "PLUSFREIND_NOTICE_URL", "v0", "PLUSFRIEND_AUTHENTICATED_POST_AGE_GUIDE", "w0", "BOT_API_HOST", "x0", "BIZ_PLUGIN_API_HOST", "y0", "BIZ_PLUGIN_UPLOAD_API_HOST", "z0", "BOT_IMAGE_UPLOAD_HOST", "A0", "MELON_SERVICE_HOST", "B0", "MELON_COMMERCE_HOST", "C0", "FRIENDS_SHOP_OLD_HOST", "D0", "FRIENDS_SHOP_HOST", "E0", "DRAWER_EXPORT_CHAT_KAGE_HOST", "F0", "DRAWER_MEDIA_UPLOAD_HOST", "G0", "()Ljava/lang/String;", "TENTH_SECURE_CDN", "H0", "DRAWER_PHOTO_URL_HOST", "I0", "DRAWER_VIDEO_URL_HOST", "J0", "DRAWER_FILE_URL_HOST", "K0", "DRAWER_AUDIO_URL_HOST", "L0", "DRAWER_DOWN_DEFAULT_KAGE_HOST", "M0", "DRAWER_WEB_HOST", "N0", "KAKAOSYNC_WEB_HOST", "O0", "KAKAOMAIL_HOST", "P0", "KAKAOMAIL_INTERNAL_HOST", "Q0", "KAKAOMAIL_ACCOUNT_HOST", "R0", "KAKAOMAIL_EVENT_HOST", "S0", "PF_LINK_HOST", "T0", "KAKAOMAIL_DOCVIEWER_HOST", "U0", "VOIP_REPORT_HOST", "V0", "OPENCHAT_BOT_SETTING_HOST", "W0", "TIMECHAT_SAFEBOT_INFO", "X0", "MELONTICKET_HOST", "Y0", "MEMBERSHIP_HOST", "Z0", "CHECKOUT_HOST", "a1", "KAKAO_COMMERCE_AUTH_HOST", "b1", "KAKAO_COMMERCE_SHOPPER_HOST", "c1", "KAKAO_COMMERCE_SHOPPING_HOW_HOST", "d1", "KAKAO_COMMERCE_PCMS_HOST", "e1", "KAKAO_COMMERCE_LIVE_HOST", "f1", "KAKAO_COMMERCE_STORE_BOARD_HOST", "g1", "KAKAO_COMMERCE_MINI_LOTTIE_JSON_URL", "h1", "KAKAO_WALLET_HOST", "i1", "KAKAO_SUBSCRIPTION_HOST", "j1", "KAKAO_VACCINE_QR_HOST", "k1", "TALKSAFETY_HOST", "l1", "DIGITAL_DOCUMENT_HOST", "m1", "PLUSFRIEND_BUSINESS_INFO_REGISTER_HOST", "n1", "PLUSFRIEND_MYSTORE_HOST", "o1", "PLUSFRIEND_MYSTORE_INTRO_QNA", "p1", "DAPI_HOST", "q1", "HELLOPASS_TERM_DETAIL_HOST", "r1", "FINDER_WEB_HOST", "s1", "DIGITAL_CARD_HOST", "t1", "DIGITAL_CARD_STUDENT_HOST", "u1", "DIGITAL_CARD_EMPLOYEE_HOST", "v1", "DIGITAL_CARD_HRDK_HOST", "w1", "OPEN_CHAT_LITE_HOST", "x1", "STORY_HOME_HOST", "y1", "KAKAO_COMMERCE_LINK_HOST", "z1", "TENTH2_WEB_INTERFACE_HOST", "A1", "KAKAOTOGETHER_DOMAIN_HOST", "B1", "CALENDAR_WEB_HOST", "C1", "OPEN_LINK_ABUSE_REPORT_TENTH_HOST", "D1", "PROFILE_LEVEL_UP_ANIMATION_HOST", "E1", "WAREHOUSE_INVITE_HOST", "F1", "HELP_LOCAL_LITE_HOST", "G1", "KAKAO_LINKIFY_HOST", "H1", "PARTNERSHIP_INQUIRY_HOST", "I1", "MINI_GAME_HOST", "J1", "OPEN_CHAT_MARKET_HOST", "K1", "OPEN_VOTE_HOST", "L1", "TALK_BOT_HOST", "M1", "SHORT_FORM_WEB_HOST", "N1", "KAMP_HOST", "O1", "FRIENDS_LOCATION_SHARE_TARGET_WEB_HOST", "P1", "FRIENDS_LOCATION_TERMS_WEB_HOST", "Q1", "SHORT_FORM_STUDIO_HOST", "R1", "DRAWER_HOME_HOST", "S1", "KANANA_HOST", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class C0710j {

    @JvmField
    public static final String A;

    @JvmField
    public static final String A0;

    @JvmField
    public static final String A1;

    @JvmField
    public static final String B;

    @JvmField
    public static final String B0;

    @JvmField
    public static final String B1;

    @JvmField
    public static final String C;

    @JvmField
    public static final String C0;

    @JvmField
    public static final String C1;

    @JvmField
    public static final String D;

    @JvmField
    public static final String D0;

    @JvmField
    public static final String D1;

    @JvmField
    public static final String E;

    @JvmField
    public static final String E0;

    @JvmField
    public static final String E1;

    @JvmField
    public static final String F;

    @JvmField
    public static final String F0;
    public static final String F1;

    @JvmField
    public static final String G;
    public static final String G0;
    public static final String G1;

    @JvmField
    public static final String H;

    @JvmField
    public static final String H0;

    @JvmField
    public static final String H1;

    @JvmField
    public static final String I;

    @JvmField
    public static final String I0;

    @JvmField
    public static final String I1;

    @JvmField
    public static final String J;

    @JvmField
    public static final String J0;
    public static final String J1;

    @JvmField
    public static final String K;

    @JvmField
    public static final String K0;
    public static final String K1;

    @JvmField
    public static final String L;

    @JvmField
    public static final String L0;
    public static final String L1;

    @JvmField
    public static final String M;

    @JvmField
    public static final String M0;
    public static final String M1;

    @JvmField
    public static final String N;

    @JvmField
    public static final String N0;
    public static final String N1;

    @JvmField
    public static final String O;

    @JvmField
    public static final String O0;
    public static final String O1;

    @JvmField
    public static final String P;

    @JvmField
    public static final String P0;
    public static final String P1;

    @JvmField
    public static final String Q;

    @JvmField
    public static final String Q0;
    public static final String Q1;

    @JvmField
    public static final String R;

    @JvmField
    public static final String R0;
    public static final String R1;

    @JvmField
    public static final String S;

    @JvmField
    public static final String S0;
    public static final String S1;

    @JvmField
    public static final String T;

    @JvmField
    public static final String T0;

    @JvmField
    public static final String U;

    @JvmField
    public static final String U0;

    @JvmField
    public static final String V;

    @JvmField
    public static final String V0;

    @JvmField
    public static final String W;

    @JvmField
    public static final String W0;

    @JvmField
    public static final String X;

    @JvmField
    public static final String X0;

    @JvmField
    public static final String Y;

    @JvmField
    public static final String Y0;

    @JvmField
    public static final String Z;

    @JvmField
    public static final String Z0;
    public static final d a;

    @JvmField
    public static final String a0;

    @JvmField
    public static final String a1;

    @JvmField
    public static final String b;

    @JvmField
    public static final String b0;

    @JvmField
    public static final String b1;

    @JvmField
    public static final String c;

    @JvmField
    public static final String c0;

    @JvmField
    public static final String c1;

    @JvmField
    public static final String d;

    @JvmField
    public static final String d0;

    @JvmField
    public static final String d1;

    @JvmField
    public static final String e;

    @JvmField
    public static final String e0;

    @JvmField
    public static final String e1;

    @JvmField
    public static final String f;

    @JvmField
    public static final String f0;

    @JvmField
    public static final String f1;

    @JvmField
    public static final String g;

    @JvmField
    public static final String g0;

    @JvmField
    public static final String g1;

    @JvmField
    public static final String h;

    @JvmField
    public static final String h0;

    @JvmField
    public static final String h1;

    @JvmField
    public static final String i;

    @JvmField
    public static final String i0;

    @JvmField
    public static final String i1;

    @JvmField
    public static final String j;

    @JvmField
    public static final String j0;

    @JvmField
    public static final String j1;

    @JvmField
    public static final String k;

    @JvmField
    public static final String k0;

    @JvmField
    public static final String k1;

    @JvmField
    public static final String l;

    @JvmField
    public static final String l0;

    @JvmField
    public static final String l1;

    @JvmField
    public static final String m;

    @JvmField
    public static final String m0;

    @JvmField
    public static final String m1;

    @JvmField
    public static final String n;

    @JvmField
    public static final String n0;

    @JvmField
    public static final String n1;

    @JvmField
    public static final String o;

    @JvmField
    public static final String o0;

    @JvmField
    public static final String o1;

    @JvmField
    public static final String p;

    @JvmField
    public static final String p0;

    @JvmField
    public static final String p1;

    @JvmField
    public static final String q;

    @JvmField
    public static final String q0;

    @JvmField
    public static final String q1;

    @JvmField
    public static final String r;

    @JvmField
    public static final String r0;

    @JvmField
    public static final String r1;

    @JvmField
    public static final String s;

    @JvmField
    public static final String s0;

    @JvmField
    public static final String s1;

    @JvmField
    public static final String t;

    @JvmField
    public static final String t0;

    @JvmField
    public static final String t1;

    @JvmField
    public static final String u;

    @JvmField
    public static final String u0;

    @JvmField
    public static final String u1;

    @JvmField
    public static final String v;

    @JvmField
    public static final String v0;

    @JvmField
    public static final String v1;

    @JvmField
    public static final String w;

    @JvmField
    public static final String w0;

    @JvmField
    public static final String w1;

    @JvmField
    public static final String x;

    @JvmField
    public static final String x0;

    @JvmField
    public static final String x1;

    @JvmField
    public static final String y;

    @JvmField
    public static final String y0;

    @JvmField
    public static final String y1;

    @JvmField
    public static final String z;

    @JvmField
    public static final String z0;

    @JvmField
    public static final String z1;

    /* JADX INFO: renamed from: Gq.j$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: HostConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.net.HostConfig$BOOKING_DOMAIN_HOST$1", f = "HostConfig.kt", l = {562}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = C1062d.a.d().invoke();
            this.C = 1;
            Object objG = i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Gq.j$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: HostConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.net.HostConfig$BREWERY_TALK_HOST$katalkServerHost$1", f = "HostConfig.kt", l = {20}, m = "invokeSuspend")
    public static final class C0711b extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public C0711b(Continuation<? super C0711b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0711b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = C1062d.a.x().invoke();
            this.C = 1;
            Object objG = i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Gq.j$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: HostConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.net.HostConfig$BREWERY_TALK_HOST$katalkServerHost$2", f = "HostConfig.kt", l = {27}, m = "invokeSuspend")
    public static final class C0712c extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public C0712c(Continuation<? super C0712c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0712c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = C1062d.a.x().invoke();
            this.C = 1;
            Object objG = i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Gq.j$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: HostConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.net.HostConfig$PILSNER_HOST$1", f = "HostConfig.kt", l = {638}, m = "invokeSuspend")
    public static final class C0713d extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public C0713d(Continuation<? super C0713d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0713d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarInvoke = C1062d.a.B().invoke();
                this.C = 1;
                obj = i.G(gVarInvoke, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return "sandbox" + obj + "-talk-pilsner.kakao.com";
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Gq.j$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: HostConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.net.HostConfig$PILSNER_HOST$2", f = "HostConfig.kt", l = {642}, m = "invokeSuspend")
    public static final class C0714e extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public C0714e(Continuation<? super C0714e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0714e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                g gVarInvoke = C1062d.a.B().invoke();
                this.C = 1;
                obj = i.G(gVarInvoke, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return "alpha" + obj + "-talk-pilsner.kakao.com";
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Gq.j$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: HostConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.net.HostConfig$PLUS_FRIEND_ROCKET_API_SERVICE_HOST$channelServerHostRocket$1", f = "HostConfig.kt", l = {53}, m = "invokeSuspend")
    public static final class C0715f extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public C0715f(Continuation<? super C0715f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0715f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = C1062d.a.f().invoke();
            this.C = 1;
            Object objG = i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Gq.j$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: HostConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.net.HostConfig$TALKTIPS_DOMAIN_HOST$1", f = "HostConfig.kt", l = {610}, m = "invokeSuspend")
    public static final class C0716g extends SuspendLambda implements Function2<ry0.M, Continuation<? super String>, Object> {
        public int C;

        public C0716g(Continuation<? super C0716g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0716g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = C1062d.a.N().invoke();
            this.C = 1;
            Object objG = i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super String> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Gq.j$h */
    /* JADX INFO: compiled from: HostConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class h {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.Sandbox.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.Alpha.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.Beta.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.Cbt.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.Real.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        String str39;
        String str40;
        String str41;
        String str42;
        String str43;
        String str44;
        String str45;
        String str46;
        String str47;
        String str48;
        String str49;
        String str50;
        String str51;
        String str52;
        String str53;
        String str54;
        String str55;
        String str56;
        String str57;
        String str58;
        String str59;
        String str60;
        String str61;
        String str62;
        String str63;
        String str64;
        String str65;
        String str66;
        String str67;
        String str68;
        String str69;
        String str70;
        String str71;
        String str72;
        String str73;
        String str74;
        String str75;
        String str76;
        String str77;
        String str78;
        String str79;
        String str80;
        String str81;
        String str82;
        String str83;
        String str84;
        String str85;
        String str86;
        String str87;
        String str88;
        String str89;
        String str90;
        String str91;
        String str92;
        String str93;
        String str94;
        String str95;
        String str96;
        String str97;
        String str98;
        String str99;
        String str100;
        d dVarA = d.INSTANCE.a();
        a = dVarA;
        int[] iArr = h.a;
        int i2 = iArr[dVarA.ordinal()];
        String str101 = null;
        if (i2 == 1) {
            str = "sandbox" + ((String) i.f((CoroutineContext) null, new C0711b(null), 1, (Object) null)) + "-katalk.kakao.com";
        } else if (i2 == 2) {
            str = "alpha" + ((String) i.f((CoroutineContext) null, new C0712c(null), 1, (Object) null)) + "-katalk.kakao.com";
        } else if (i2 == 3) {
            str = "beta-katalk.kakao.com";
        } else if (i2 == 4) {
            str = "cbt-katalk.kakao.com";
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "katalk.kakao.com";
        }
        b = str;
        int i3 = iArr[dVarA.ordinal()];
        if (i3 == 1) {
            str2 = "sandbox-item.kakaocdn.net";
        } else if (i3 == 2) {
            str2 = "alpha-item.kakaocdn.net";
        } else if (i3 == 3) {
            str2 = "beta-item.kakaocdn.net";
        } else {
            if (i3 != 4 && i3 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "item.kakaocdn.net";
        }
        c = str2;
        int i4 = iArr[dVarA.ordinal()];
        String str102 = "alpha-rocket-api.devel.kakao.com";
        if (i4 == 1) {
            String str103 = (String) i.f((CoroutineContext) null, new C0715f(null), 1, (Object) null);
            if (StringsKt__StringsKt.z0(str103)) {
                str103 = "sandbox-pf-api";
            }
            str3 = ((Object) str103) + ".kakao.com";
        } else if (i4 == 2) {
            str3 = "alpha-rocket-api.devel.kakao.com";
        } else if (i4 == 3) {
            str3 = "beta-pf-api.kakao.com";
        } else if (i4 == 4) {
            str3 = "cbt-pf-api.kakao.com";
        } else {
            if (i4 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = "pf-api.kakao.com";
        }
        d = str3;
        int i5 = iArr[dVarA.ordinal()];
        if (i5 == 1) {
            str102 = "rocket-api.devel.kakao.com";
        } else if (i5 != 2) {
            if (i5 == 3 || i5 == 4) {
                str102 = "beta-pf-mapi.kakao.com";
            } else {
                if (i5 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                str102 = "pf-mapi.kakao.com";
            }
        }
        e = str102;
        int i6 = iArr[dVarA.ordinal()];
        String str104 = "beta-center-pf.kakao.com";
        if (i6 == 1 || i6 == 2) {
            str4 = "rocket.devel.kakao.com";
        } else if (i6 == 3) {
            str4 = "beta-center-pf.kakao.com";
        } else {
            if (i6 != 4 && i6 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str4 = "center-pf.kakao.com";
        }
        f = str4;
        int i7 = iArr[dVarA.ordinal()];
        if (i7 == 1) {
            str5 = "sandbox-pf.kakao.com";
        } else if (i7 == 2) {
            str5 = "alpha-pf.kakao.com";
        } else if (i7 == 3) {
            str5 = "beta-pf.kakao.com";
        } else {
            if (i7 != 4 && i7 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str5 = "pf.kakao.com";
        }
        g = str5;
        int i8 = iArr[dVarA.ordinal()];
        if (i8 == 1 || i8 == 2) {
            str6 = "bzm-moa.devel.kakao.com";
        } else {
            if (i8 != 3 && i8 != 4 && i8 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str6 = "bzm-moa.kakao.com";
        }
        h = str6;
        int i9 = iArr[dVarA.ordinal()];
        if (i9 == 1 || i9 == 2) {
            str7 = "sandbox-gameplay.kakao.com";
        } else if (i9 == 3 || i9 == 4) {
            str7 = "cbt-gameplay.kakao.com";
        } else {
            if (i9 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str7 = "gameplay.kakao.com";
        }
        i = str7;
        int i10 = iArr[dVarA.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            str8 = "qa-gameplay.game.kakao.com";
        } else {
            if (i10 != 4 && i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str8 = "gameplay.game.kakao.com";
        }
        j = str8;
        int i11 = iArr[dVarA.ordinal()];
        if (i11 == 1) {
            str9 = "sandbox-qr.kakao.com";
        } else if (i11 == 2) {
            str9 = "alpha-qr.kakao.com";
        } else if (i11 == 3) {
            str9 = "beta-qr.kakao.com";
        } else {
            if (i11 != 4 && i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str9 = "qr.kakao.com";
        }
        k = str9;
        int i12 = iArr[dVarA.ordinal()];
        String str105 = "bzc-api.devel.kakao.com";
        if (i12 != 1 && i12 != 2) {
            if (i12 == 3) {
                str105 = "beta-bzc-api.devel.kakao.com";
            } else if (i12 == 4) {
                str105 = "cbt-bzc-api.kakao.com";
            } else {
                if (i12 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                str105 = "bzc-api.kakao.com";
            }
        }
        l = str105;
        int i13 = iArr[dVarA.ordinal()];
        if (i13 == 1) {
            str10 = "sandbox-up-m.talk.kakao.com";
        } else if (i13 == 2) {
            str10 = "alpha-up-m.talk.kakao.com";
        } else if (i13 == 3) {
            str10 = "beta-up-m.talk.kakao.com";
        } else {
            if (i13 != 4 && i13 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str10 = "up-m.talk.kakao.com";
        }
        m = str10;
        int i14 = iArr[dVarA.ordinal()];
        String str106 = "beta-api1-kage.kakao.com";
        String str107 = "kage.talk.kakao.com";
        if (i14 == 1) {
            str11 = "sandbox-api1-kage.kakao.com";
        } else if (i14 == 2) {
            str11 = "alpha-api1-kage.kakao.com";
        } else if (i14 == 3) {
            str11 = "beta-api1-kage.kakao.com";
        } else {
            if (i14 != 4 && i14 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str11 = "kage.talk.kakao.com";
        }
        n = str11;
        int i15 = iArr[dVarA.ordinal()];
        if (i15 == 1) {
            str12 = "sandbox-up-a.talk.kakao.com";
        } else if (i15 == 2) {
            str12 = "alpha-up-a.talk.kakao.com";
        } else if (i15 == 3) {
            str12 = "beta-up-a.talk.kakao.com";
        } else {
            if (i15 != 4 && i15 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str12 = "up-a.talk.kakao.com";
        }
        o = str12;
        int i16 = iArr[dVarA.ordinal()];
        if (i16 == 1) {
            str13 = "sandbox-up-p.talk.kakao.com";
        } else if (i16 == 2) {
            str13 = "alpha-up-p.talk.kakao.com";
        } else if (i16 == 3) {
            str13 = "beta-up-p.talk.kakao.com";
        } else {
            if (i16 != 4 && i16 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str13 = "up-p.talk.kakao.com";
        }
        p = str13;
        int i17 = iArr[dVarA.ordinal()];
        if (i17 == 1) {
            str14 = "sandbox-up-v.talk.kakao.com";
        } else if (i17 == 2) {
            str14 = "alpha-up-v.talk.kakao.com";
        } else if (i17 == 3) {
            str14 = "beta-up-v.talk.kakao.com";
        } else {
            if (i17 != 4 && i17 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str14 = "up-v.talk.kakao.com";
        }
        q = str14;
        int i18 = iArr[dVarA.ordinal()];
        if (i18 == 1) {
            str106 = "sandbox-api1-kage.kakao.com";
        } else if (i18 == 2) {
            str106 = "alpha-api1-kage.kakao.com";
        } else if (i18 != 3) {
            if (i18 != 4 && i18 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str106 = "dn-api1-kage.kakao.com";
        }
        r = str106;
        int i19 = iArr[dVarA.ordinal()];
        if (i19 == 1) {
            str15 = "sandbox-up-gp.talk.kakao.com";
        } else if (i19 == 2) {
            str15 = "alpha-up-gp.talk.kakao.com";
        } else if (i19 == 3) {
            str15 = "beta-up-gp.talk.kakao.com";
        } else {
            if (i19 != 4 && i19 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str15 = "up-gp.talk.kakao.com";
        }
        s = str15;
        int i20 = iArr[dVarA.ordinal()];
        if (i20 == 1) {
            str16 = "sandbox-item.kakao.com";
        } else if (i20 == 2) {
            str16 = "alpha-item.kakao.com";
        } else if (i20 == 3) {
            str16 = "beta-item.kakao.com";
        } else if (i20 == 4) {
            str16 = "cbt-item.kakao.com";
        } else {
            if (i20 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str16 = "item.kakao.com";
        }
        t = str16;
        int i21 = iArr[dVarA.ordinal()];
        if (i21 == 1) {
            str17 = "sandbox-emoticon.kakao.com";
        } else if (i21 == 2) {
            str17 = "alpha-emoticon.kakao.com";
        } else if (i21 != 3) {
            str17 = "emoticon.kakao.com";
            if (i21 != 4 && i21 != 5) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str17 = "beta-emoticon.kakao.com";
        }
        u = str17;
        int i22 = iArr[dVarA.ordinal()];
        if (i22 == 1) {
            str18 = "sandbox-e.kakao.com";
        } else if (i22 != 2) {
            str18 = "beta-e.kakao.com";
            if (i22 != 3 && i22 != 4) {
                if (i22 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                str18 = "e.kakao.com";
            }
        } else {
            str18 = "alpha-e.kakao.com";
        }
        v = str18;
        int i23 = iArr[dVarA.ordinal()];
        if (i23 == 1) {
            str19 = "sandbox-billing-service.kakao.com";
        } else if (i23 == 2) {
            str19 = "alpha-billing-service.kakao.com";
        } else if (i23 == 3) {
            str19 = "beta-billing-service.kakao.com";
        } else {
            if (i23 != 4 && i23 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str19 = "billing-service.kakao.com";
        }
        w = str19;
        int i24 = iArr[dVarA.ordinal()];
        if (i24 == 1) {
            str20 = "sandbox-billing-web.kakao.com";
        } else if (i24 == 2) {
            str20 = "alpha-billing-web.kakao.com";
        } else if (i24 == 3) {
            str20 = "beta-billing-web.kakao.com";
        } else {
            if (i24 != 4 && i24 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str20 = "billing-web.kakao.com";
        }
        x = str20;
        int i25 = iArr[dVarA.ordinal()];
        if (i25 == 1 || i25 == 2) {
            str21 = "sandbox-tahiti-web.payments.kakao.com";
        } else if (i25 == 3) {
            str21 = "beta-tahiti-web.payments.kakao.com";
        } else {
            if (i25 != 4 && i25 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str21 = "tahiti-web.payments.kakao.com";
        }
        y = str21;
        int i26 = iArr[dVarA.ordinal()];
        if (i26 == 1) {
            str22 = "sandbox-makers.kakao.com";
        } else if (i26 == 2) {
            str22 = "alpha-makers.kakao.com";
        } else if (i26 == 3) {
            str22 = "beta-makers.kakao.com";
        } else {
            if (i26 != 4 && i26 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str22 = "makers.kakao.com";
        }
        z = str22;
        int i27 = iArr[dVarA.ordinal()];
        if (i27 == 1) {
            str23 = "sandbox-hair.beauty.kakao.com";
        } else if (i27 == 2) {
            str23 = "alpha-hair.beauty.devel.kakao.com";
        } else {
            if (i27 != 3 && i27 != 4 && i27 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str23 = "hair.beauty.kakao.com";
        }
        A = str23;
        int i28 = iArr[dVarA.ordinal()];
        if (i28 == 1) {
            str24 = "sandbox-hairshop.devel.kakao.com";
        } else if (i28 == 2) {
            str24 = "alpha-hairshop.devel.kakao.com";
        } else if (i28 == 3) {
            str24 = "beta-hairshop.devel.kakao.com";
        } else {
            if (i28 != 4 && i28 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str24 = "hairshop.kakao.com";
        }
        B = str24;
        int i29 = iArr[dVarA.ordinal()];
        C = i29 != 1 ? i29 != 2 ? i29 != 3 ? "kauth.kakao.com" : "beta-kauth.kakao.com" : "alpha-kauth.kakao.com" : "sandbox-kauth.kakao.com";
        int i30 = iArr[dVarA.ordinal()];
        String str108 = "sandbox-webapp-order.devel.kakao.com";
        if (i30 != 1 && i30 != 2) {
            if (i30 == 3) {
                str108 = "external-order.kakao.com";
            } else {
                if (i30 != 4 && i30 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                str108 = "order.kakao.com";
            }
        }
        D = str108;
        int i31 = iArr[dVarA.ordinal()];
        E = i31 != 1 ? i31 != 2 ? i31 != 3 ? "kapi.kakao.com" : "beta-kapi.kakao.com" : "alpha-kapi.kakao.com" : "sandbox-kapi.kakao.com";
        int i32 = iArr[dVarA.ordinal()];
        F = i32 != 1 ? i32 != 2 ? i32 != 3 ? (i32 == 4 || i32 != 5) ? "auth.kakao.com" : "auth.kakao.com" : "beta-auth.kakao.com" : "alpha-auth.kakao.com" : "sandbox-auth.kakao.com";
        int i33 = iArr[dVarA.ordinal()];
        if (i33 == 1) {
            str25 = "sandbox-accounts.kakao.com";
        } else if (i33 == 2) {
            str25 = "alpha-accounts.kakao.com";
        } else if (i33 == 3) {
            str25 = "beta-accounts.kakao.com";
        } else {
            if (i33 != 4 && i33 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str25 = "accounts.kakao.com";
        }
        G = str25;
        int i34 = iArr[dVarA.ordinal()];
        if (i34 == 1) {
            str26 = "sandbox-apps.kakao.com";
        } else if (i34 == 2) {
            str26 = "alpha-apps.kakao.com";
        } else if (i34 == 3) {
            str26 = "beta-apps.kakao.com";
        } else {
            if (i34 != 4 && i34 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str26 = "apps.kakao.com";
        }
        H = str26;
        int i35 = iArr[dVarA.ordinal()];
        if (i35 == 1 || i35 == 2) {
            str27 = "alpha.fashionbykakao.com";
        } else {
            if (i35 != 3 && i35 != 4 && i35 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str27 = "fashionbykakao.com";
        }
        I = str27;
        int i36 = iArr[dVarA.ordinal()];
        if (i36 == 1 || i36 == 2) {
            str28 = "alpha.posty.kr";
        } else if (i36 == 3) {
            str28 = "beta.posty.kr";
        } else {
            if (i36 != 4 && i36 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str28 = "posty.kr";
        }
        J = str28;
        int i37 = iArr[dVarA.ordinal()];
        K = i37 != 1 ? i37 != 2 ? i37 != 3 ? (i37 == 4 || i37 != 5) ? "gcenter.kakao.com" : "gcenter.kakao.com" : "beta-gcenter.kakao.com" : "alpha-gcenter.kakao.com" : "sandbox-gcenter.kakao.com";
        int i38 = iArr[dVarA.ordinal()];
        L = i38 != 1 ? i38 != 2 ? i38 != 3 ? "to.kakao.com" : "beta-to.kakao.com" : "alpha-to.kakao.com" : "sandbox-to.kakao.com";
        int i39 = iArr[dVarA.ordinal()];
        M = i39 != 1 ? i39 != 2 ? i39 != 3 ? "to.kakaogame.com" : "beta-to.kakaogame.com" : "alpha-to.kakaogame.com" : "sandbox-to.kakaogame.com";
        int i40 = iArr[dVarA.ordinal()];
        N = i40 != 1 ? i40 != 2 ? i40 != 3 ? "kko.ai" : "beta.kko.ai" : "alpha.kko.ai" : "sandbox.kko.ai";
        int i41 = iArr[dVarA.ordinal()];
        O = i41 != 1 ? i41 != 2 ? i41 != 3 ? "game.kakao.com" : "beta-game.kakao.com" : "alpha-game.kakao.com" : "sandbox-game.kakao.com";
        int i42 = iArr[dVarA.ordinal()];
        if (i42 == 1) {
            str29 = "sandbox-plus.kakao.com";
        } else if (i42 == 2) {
            str29 = "alpha-plus.kakao.com";
        } else if (i42 == 3) {
            str29 = "beta-plus.kakao.com";
        } else {
            if (i42 != 4 && i42 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str29 = "plus.kakao.com";
        }
        P = str29;
        int i43 = iArr[dVarA.ordinal()];
        if (i43 == 1) {
            str30 = "sandbox-page.kakao.com";
        } else if (i43 == 2) {
            str30 = "dev-page.kakao.com";
        } else if (i43 == 3) {
            str30 = "beta-page.kakao.com";
        } else {
            if (i43 != 4 && i43 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str30 = "page.kakao.com";
        }
        Q = str30;
        int i44 = iArr[dVarA.ordinal()];
        if (i44 == 1) {
            str31 = "sandbox-buy.kakao.com";
        } else if (i44 == 2) {
            str31 = "alpha-buy.kakao.com";
        } else if (i44 == 3) {
            str31 = "beta-buy.kakao.com";
        } else {
            if (i44 != 4 && i44 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str31 = "buy.kakao.com";
        }
        R = str31;
        int i45 = iArr[dVarA.ordinal()];
        if (i45 == 1) {
            str32 = "sandbox-store.kakao.com";
        } else if (i45 == 2) {
            str32 = "alpha-store.kakao.com";
        } else if (i45 == 3) {
            str32 = "beta-store.kakao.com";
        } else {
            if (i45 != 4 && i45 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str32 = "store.kakao.com";
        }
        S = str32;
        int i46 = iArr[dVarA.ordinal()];
        if (i46 == 1) {
            str33 = "sandbox-shopping-order.kakao.com";
        } else if (i46 == 2) {
            str33 = "alpha-shopping-order.kakao.com";
        } else if (i46 == 3) {
            str33 = "beta-shopping-order.kakao.com";
        } else {
            if (i46 != 4 && i46 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str33 = "shopping-order.kakao.com";
        }
        T = str33;
        int i47 = iArr[dVarA.ordinal()];
        U = i47 != 1 ? i47 != 3 ? (i47 == 4 || i47 == 5) ? "shopping-search.kakao.com" : "sandbox-shopping-search.devel.kakao.com" : "beta-shopping-search.devel.kakao.com" : "sandbox-shopping-search.devel.kakao.com";
        int i48 = iArr[dVarA.ordinal()];
        if (i48 == 1) {
            str34 = "sandbox-tv.kakao.com";
        } else if (i48 == 2) {
            str34 = "alpha-tv.kakao.com";
        } else if (i48 == 3) {
            str34 = "beta-tv.kakao.com";
        } else if (i48 == 4) {
            str34 = "cbt-tv.kakao.com";
        } else {
            if (i48 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str34 = "tv.kakao.com";
        }
        V = str34;
        int i49 = iArr[dVarA.ordinal()];
        if (i49 == 1) {
            str35 = "sandbox-pc.kakao.com";
        } else if (i49 == 2) {
            str35 = "alpha-pc.kakao.com";
        } else if (i49 == 3) {
            str35 = "beta-pc.kakao.com";
        } else {
            if (i49 != 4 && i49 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str35 = "pc.kakao.com";
        }
        W = str35;
        d dVar = a;
        int[] iArr2 = h.a;
        int i50 = iArr2[dVar.ordinal()];
        if (i50 == 1) {
            str36 = "sandbox-gift-talk.kakao.com";
        } else if (i50 == 2) {
            str36 = "alpha-gift-talk.kakao.com";
        } else if (i50 == 3) {
            str36 = "beta-gift-talk.kakao.com";
        } else {
            if (i50 != 4 && i50 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str36 = "gift-talk.kakao.com";
        }
        X = str36;
        int i51 = iArr2[dVar.ordinal()];
        if (i51 == 1) {
            str37 = "sandbox-gift.kakao.com";
        } else if (i51 == 2) {
            str37 = "alpha-gift.kakao.com";
        } else if (i51 == 3) {
            str37 = "beta-gift.kakao.com";
        } else {
            if (i51 != 4 && i51 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str37 = "gift.kakao.com";
        }
        Y = str37;
        int i52 = iArr2[dVar.ordinal()];
        if (i52 == 1) {
            str38 = "sandbox-event-gift.kakao.com";
        } else if (i52 == 2) {
            str38 = "alpha-event-gift.kakao.com";
        } else if (i52 == 3) {
            str38 = "beta-event-gift.kakao.com";
        } else {
            if (i52 != 4 && i52 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str38 = "event-gift.kakao.com";
        }
        Z = str38;
        int i53 = iArr2[dVar.ordinal()];
        if (i53 == 1 || i53 == 2) {
            str39 = "gift-link.sandbox.onkakao.net";
        } else if (i53 == 3) {
            str39 = "beta-gift-link.kakao.com";
        } else {
            if (i53 != 4 && i53 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str39 = "gift-link.kakao.com";
        }
        a0 = str39;
        int i54 = iArr2[dVar.ordinal()];
        if (i54 == 1) {
            str40 = "sandbox-open.kakao.com";
        } else if (i54 == 2) {
            str40 = "alpha-open.kakao.com";
        } else if (i54 == 3) {
            str40 = "beta-open.kakao.com";
        } else if (i54 == 4) {
            str40 = "cbt-open.kakao.com";
        } else {
            if (i54 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str40 = "open.kakao.com";
        }
        b0 = str40;
        int i55 = iArr2[dVar.ordinal()];
        if (i55 == 1) {
            str41 = "sandbox-api-account.kakao.com";
        } else if (i55 == 2) {
            str41 = "alpha-api-account.kakao.com";
        } else if (i55 == 3) {
            str41 = "beta-api-account.kakao.com";
        } else {
            if (i55 != 4 && i55 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str41 = "api-account.kakao.com";
        }
        c0 = str41;
        int i56 = iArr2[dVar.ordinal()];
        if (i56 == 1) {
            str42 = "sandbox-talkmoim-api.kakao.com";
        } else if (i56 == 2) {
            str42 = "alpha-talkmoim-api.kakao.com";
        } else if (i56 == 3) {
            str42 = "beta-talkmoim-api.kakao.com";
        } else if (i56 == 4) {
            str42 = "cbt-talkmoim-api.kakao.com";
        } else {
            if (i56 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str42 = "talkmoim-api.kakao.com";
        }
        d0 = str42;
        int i57 = iArr2[dVar.ordinal()];
        if (i57 == 1) {
            str43 = "sandbox-api1-kage.kakao.com";
        } else if (i57 == 2) {
            str43 = "alpha-api1-kage.kakao.com";
        } else {
            if (i57 != 3 && i57 != 4 && i57 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str43 = "up-api-kage-moim.kakao.com";
        }
        e0 = str43;
        int i58 = iArr2[dVar.ordinal()];
        if (i58 == 1) {
            str44 = "bzm-capi.devel.kakao.com";
        } else if (i58 == 2) {
            str44 = "bzm-api.devel.kakao.com";
        } else {
            if (i58 != 3 && i58 != 4 && i58 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str44 = "bzm-capi.kakao.com";
        }
        f0 = str44;
        int i59 = iArr2[dVar.ordinal()];
        if (i59 == 1) {
            str45 = "booking-sandbox.kakao.com";
        } else if (i59 == 2) {
            str45 = "booking-alpha.kakao.com";
        } else if (i59 == 3) {
            str45 = "booking-beta.kakao.com";
        } else if (i59 == 4) {
            str45 = "booking-cbt.kakao.com";
        } else {
            if (i59 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str45 = "booking-loco.kakao.com";
        }
        g0 = str45;
        int i60 = iArr2[dVar.ordinal()];
        if (i60 == 1) {
            str46 = "sandbox-survey-ad.kakao.com";
        } else if (i60 == 2) {
            str46 = "alpha-survey-ad.kakao.com";
        } else if (i60 == 3) {
            str46 = "beta-survey-ad.kakao.com";
        } else {
            if (i60 != 4 && i60 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str46 = "survey-ad.kakao.com";
        }
        h0 = str46;
        int i61 = iArr2[dVar.ordinal()];
        if (i61 == 1 || i61 == 2) {
            str47 = "cs.devel.kakao.com";
        } else if (i61 == 3 || i61 == 4) {
            str47 = "cs-cbt.devel.kakao.com";
        } else {
            if (i61 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str47 = "cs.kakao.com";
        }
        i0 = str47;
        int i62 = iArr2[dVar.ordinal()];
        if (i62 == 1 || i62 == 2) {
            str48 = "cs-center.devel.kakao.com";
        } else if (i62 == 3 || i62 == 4) {
            str48 = "cs-center-cbt.devel.kakao.com";
        } else {
            if (i62 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str48 = "cs-center.kakao.com";
        }
        j0 = str48;
        int i63 = iArr2[dVar.ordinal()];
        if (i63 == 1) {
            str49 = (String) i.f((CoroutineContext) null, new M(null), 1, (Object) null);
            if (str49 == null) {
                str49 = "sandbox-booking.kakao.com";
            }
        } else if (i63 == 2) {
            str49 = "dev-booking.kakao.com";
        } else if (i63 == 3 || i63 == 4) {
            str49 = "cbt-booking.kakao.com";
        } else {
            if (i63 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str49 = "booking.kakao.com";
        }
        k0 = str49;
        int i64 = iArr2[dVar.ordinal()];
        if (i64 == 1 || i64 == 2) {
            str50 = "sandbox-mini-booking.kakao.com";
        } else if (i64 == 3 || i64 == 4) {
            str50 = "cbt-mini-booking.kakao.com";
        } else {
            if (i64 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str50 = "mini-booking.kakao.com";
        }
        l0 = str50;
        int i65 = iArr2[dVar.ordinal()];
        if (i65 == 1) {
            str51 = "sandbox-partner-booking.kakao.com";
        } else if (i65 == 2) {
            str51 = "dev-partner-booking.kakao.com";
        } else if (i65 == 3 || i65 == 4) {
            str51 = "cbt-partner-booking.kakao.com";
        } else {
            if (i65 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str51 = "partner-booking.kakao.com";
        }
        m0 = str51;
        int i66 = iArr2[dVar.ordinal()];
        if (i66 == 1 || i66 == 2) {
            str52 = "sandbox-chatgpt.kakao.com";
        } else if (i66 == 3 || i66 == 4) {
            str52 = "cbt-chatgpt.kakao.com";
        } else {
            if (i66 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str52 = "chatgpt.kakao.com";
        }
        n0 = str52;
        int i67 = iArr2[dVar.ordinal()];
        if (i67 == 1 || i67 == 2) {
            str53 = "sandbox-govai.kakao.com";
        } else {
            if (i67 != 3 && i67 != 4 && i67 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str53 = "govai.kakao.com";
        }
        o0 = str53;
        int i68 = iArr2[dVar.ordinal()];
        if (i68 == 1) {
            str54 = "sandbox-talktips.devel.kakao.com";
        } else if (i68 == 2) {
            str54 = "cbt-talktips.devel.kakao.com";
        } else if (i68 == 3 || i68 == 4) {
            str54 = (String) i.f((CoroutineContext) null, new C0716g(null), 1, (Object) null);
            if (str54 == null) {
                str54 = "cbt-talktips.devel.kakao.com";
            }
        } else {
            if (i68 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str54 = "talktips.kakao.com";
        }
        p0 = str54;
        int i69 = iArr2[dVar.ordinal()];
        if (i69 == 1 || i69 == 2) {
            str55 = "benefit-sandbox.kakao.com";
        } else if (i69 == 3 || i69 == 4) {
            str55 = "benefit-cbt.kakao.com";
        } else {
            if (i69 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str55 = "benefit.kakao.com";
        }
        q0 = str55;
        int i70 = iArr2[dVar.ordinal()];
        if (i70 == 1) {
            str56 = "sandbox-friend-picker.devel.kakao.com";
        } else if (i70 == 2) {
            str56 = "alpha-friend-picker.devel.kakao.com";
        } else if (i70 == 3) {
            str56 = "beta-friend-picker.devel.kakao.com";
        } else {
            if (i70 != 4 && i70 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str56 = "friend-picker.kakao.com";
        }
        r0 = str56;
        int i71 = iArr2[dVar.ordinal()];
        if (i71 == 1) {
            str57 = (String) i.f((CoroutineContext) null, new C0713d(null), 1, (Object) null);
        } else if (i71 == 2) {
            str57 = (String) i.f((CoroutineContext) null, new C0714e(null), 1, (Object) null);
        } else if (i71 == 3) {
            str57 = "beta-talk-pilsner.kakao.com";
        } else if (i71 == 4) {
            str57 = "cbt-talk-pilsner.kakao.com";
        } else {
            if (i71 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str57 = "talk-pilsner.kakao.com";
        }
        s0 = str57;
        int i72 = iArr2[dVar.ordinal()];
        if (i72 == 1) {
            str58 = "wat.dev.ad.daum.net";
        } else if (i72 == 2 || i72 == 3) {
            str58 = "test.wat.ad.daum.net";
        } else {
            if (i72 != 4 && i72 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str58 = "wat.ad.daum.net";
        }
        t0 = str58;
        int i73 = iArr2[dVar.ordinal()];
        if (i73 == 1 || i73 == 2) {
            str59 = "https://lounge-board.devel.kakao.com/bulletin/list?serviceType=KAKAOBUSINESS&header=NONE";
        } else {
            if (i73 != 3 && i73 != 4 && i73 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str59 = "https://lounge-board.kakao.com/bulletin/list?serviceType=KAKAOBUSINESS&header=NONE";
        }
        u0 = str59;
        int i74 = iArr2[dVar.ordinal()];
        if (i74 == 1 || i74 == 2) {
            str60 = "http://rocket.devel.kakao.com/m/posts/age_guide";
        } else if (i74 == 3) {
            str60 = "https://beta-center-pf.kakao.com/m/posts/age_guide";
        } else {
            if (i74 != 4 && i74 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str60 = "https://center-pf.kakao.com/m/posts/age_guide";
        }
        v0 = str60;
        int i75 = iArr2[dVar.ordinal()];
        if (i75 == 1 || i75 == 2) {
            str61 = "https://chatbubble-sandbox.kakao.com";
        } else if (i75 == 3 || i75 == 4) {
            str61 = "https://chatbubble-cbt.kakao.com";
        } else {
            if (i75 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str61 = "https://chatbubble.kakao.com";
        }
        w0 = str61;
        int i76 = iArr2[dVar.ordinal()];
        if (i76 == 1) {
            str62 = "https://sandbox-talk-plugin.kakao.com";
        } else if (i76 == 2) {
            str62 = "https://alpha-talk-plugin.kakao.com";
        } else if (i76 == 3) {
            str62 = "https://beta-talk-plugin.kakao.com";
        } else if (i76 == 4) {
            str62 = "https://cbt-talk-plugin.kakao.com";
        } else {
            if (i76 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str62 = "https://talk-plugin.kakao.com";
        }
        x0 = str62;
        int i77 = iArr2[dVar.ordinal()];
        if (i77 == 1) {
            str101 = "https://sandbox-api1-kage.kakao.com";
        } else if (i77 == 2) {
            str101 = "https://alpha-api1-kage.kakao.com";
        } else if (i77 == 3) {
            str101 = "https://beta-api1-kage.kakao.com";
        } else if (i77 == 4 || i77 == 5) {
            str101 = "https://kage.talk.kakao.com";
        }
        y0 = str101;
        int i78 = iArr2[dVar.ordinal()];
        if (i78 == 1) {
            str63 = "https://sandbox-api1-kage.kakao.com";
        } else if (i78 == 2) {
            str63 = "https://alpha-api1-kage.kakao.com";
        } else if (i78 == 3) {
            str63 = "https://beta-api1-kage.kakao.com";
        } else {
            if (i78 != 4 && i78 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str63 = "https://kage.talk.kakao.com";
        }
        z0 = str63;
        int i79 = iArr2[dVar.ordinal()];
        if (i79 == 1 || i79 == 2) {
            str64 = "sandbox-kkosvc.melon.com";
        } else if (i79 == 3) {
            str64 = "cbt-kkosvc.melon.com";
        } else {
            if (i79 != 4 && i79 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str64 = "kkosvc.melon.com";
        }
        A0 = str64;
        int i80 = iArr2[dVar.ordinal()];
        if (i80 == 1 || i80 == 2) {
            str65 = "test-kkocommerce.melon.com";
        } else if (i80 == 3) {
            str65 = "stg-kkocommerce.melon.com";
        } else {
            if (i80 != 4 && i80 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str65 = "kkocommerce.melon.com";
        }
        B0 = str65;
        int i81 = iArr2[dVar.ordinal()];
        if (i81 == 1) {
            str66 = "sandbox-store.kakaofriends.com";
        } else if (i81 == 2) {
            str66 = "alpha-store.kakaofriends.com";
        } else if (i81 == 3) {
            str66 = "beta-store.kakaofriends.com";
        } else {
            if (i81 != 4 && i81 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str66 = "store.kakaofriends.com";
        }
        C0 = str66;
        int i82 = iArr2[dVar.ordinal()];
        if (i82 == 1) {
            str67 = "sandbox-friends.kakao.com";
        } else if (i82 == 2 || i82 == 3) {
            str67 = "beta-friends.kakao.com";
        } else {
            if (i82 != 4 && i82 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str67 = "friends.kakao.com";
        }
        D0 = str67;
        int i83 = iArr2[dVar.ordinal()];
        String str109 = i83 != 1 ? (i83 == 2 || i83 == 3) ? "alpha-mk.kakao.com" : (i83 == 4 || i83 == 5) ? "kage-drawer-mkapi.kakao.com" : "" : "sandbox-mk.kakao.com";
        E0 = str109;
        int i84 = iArr2[dVar.ordinal()];
        F0 = i84 != 1 ? (i84 == 2 || i84 == 3) ? "alpha-api1-kage.kakao.com" : (i84 == 4 || i84 == 5) ? "kage.talk.kakao.com" : "" : "sandbox-api1-kage.kakao.com";
        int i85 = iArr2[dVar.ordinal()];
        if (i85 == 1) {
            str68 = "stwg-sandbox.kakaocdn.net";
        } else if (i85 == 2 || i85 == 3) {
            str68 = "stwg-beta.kakaocdn.net";
        } else {
            if (i85 != 4 && i85 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str68 = "stwg.kakaocdn.net";
        }
        G0 = str68;
        int i86 = iArr2[dVar.ordinal()];
        if (i86 == 1) {
            str69 = "sandbox-dn-m.talk.kakao.com";
        } else if (i86 == 2) {
            str69 = "alpha-dn-m.talk.kakao.com";
        } else if (i86 == 3) {
            str69 = "beta-dn-m.talk.kakao.com";
        } else {
            if (i86 != 4 && i86 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str69 = "dn-m.talk.kakao.com";
        }
        H0 = str69;
        int i87 = iArr2[dVar.ordinal()];
        if (i87 == 1) {
            str70 = "sandbox-dn-v.talk.kakao.com";
        } else if (i87 == 2) {
            str70 = "alpha-dn-v.talk.kakao.com";
        } else if (i87 == 3) {
            str70 = "beta-dn-v.talk.kakao.com";
        } else {
            if (i87 != 4 && i87 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str70 = "dn-v.talk.kakao.com";
        }
        I0 = str70;
        int i88 = iArr2[dVar.ordinal()];
        if (i88 == 1) {
            str71 = "sandbox-dn.talk.kakao.com";
        } else if (i88 == 2) {
            str71 = "alpha-dn.talk.kakao.com";
        } else if (i88 == 3) {
            str71 = "beta-dn.talk.kakao.com";
        } else {
            if (i88 != 4 && i88 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str71 = "dn.talk.kakao.com";
        }
        J0 = str71;
        int i89 = iArr2[dVar.ordinal()];
        if (i89 == 1) {
            str72 = "sandbox-dn-a.talk.kakao.com";
        } else if (i89 == 2) {
            str72 = "alpha-dn-a.talk.kakao.com";
        } else if (i89 == 3) {
            str72 = "beta-dn-a.talk.kakao.com";
        } else {
            if (i89 != 4 && i89 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str72 = "dn-a.talk.kakao.com";
        }
        K0 = str72;
        int i91 = iArr2[dVar.ordinal()];
        if (i91 == 1) {
            str73 = "sandbox-mkcdn.kakao.com";
        } else if (i91 == 2) {
            str73 = "alpha-mkcdn.kakao.com";
        } else if (i91 == 3) {
            str73 = "beta-mkcdn.kakao.com";
        } else {
            if (i91 != 4 && i91 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str73 = "drawer-cdn.kakao.com";
        }
        L0 = str73;
        int i92 = iArr2[dVar.ordinal()];
        if (i92 == 1) {
            str74 = "talkcloud-sandbox.kakao.com";
        } else if (i92 == 2) {
            str74 = "talkcloud-dev.kakao.com";
        } else if (i92 == 3 || i92 == 4) {
            str74 = "talkcloud-cbt.kakao.com";
        } else {
            if (i92 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str74 = "talkcloud.kakao.com";
        }
        M0 = str74;
        int i93 = iArr2[dVar.ordinal()];
        if (i93 == 1) {
            str75 = "sandbox-sync.kakao.com";
        } else if (i93 == 2) {
            str75 = "alpha-sync.kakao.com";
        } else if (i93 == 3) {
            str75 = "beta-sync.kakao.com";
        } else if (i93 == 4) {
            str75 = "cbt-sync.kakao.com";
        } else {
            if (i93 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str75 = "sync.kakao.com";
        }
        N0 = str75;
        int i94 = iArr2[dVar.ordinal()];
        if (i94 == 1 || i94 == 2) {
            str76 = "sandbox-talk.mail.kakao.com";
        } else if (i94 == 3) {
            str76 = "cbt-talk.mail.kakao.com";
        } else {
            if (i94 != 4 && i94 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str76 = "talk.mail.kakao.com";
        }
        O0 = str76;
        int i95 = iArr2[dVar.ordinal()];
        if (i95 == 1 || i95 == 2) {
            str77 = "sandbox-cmail.kakao.com";
        } else if (i95 == 3) {
            str77 = "cbt-cmail.kakao.com";
        } else {
            if (i95 != 4 && i95 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str77 = "cmail.kakao.com";
        }
        P0 = str77;
        int i96 = iArr2[dVar.ordinal()];
        if (i96 == 1 || i96 == 2) {
            str78 = "sandbox-account.mail.kakao.com";
        } else if (i96 == 3) {
            str78 = "cbt-account.mail.kakao.com";
        } else {
            if (i96 != 4 && i96 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str78 = "account.mail.kakao.com";
        }
        Q0 = str78;
        R0 = "event.mail.kakao.com";
        int i97 = iArr2[dVar.ordinal()];
        if (i97 == 1) {
            str79 = "sandbox-pf-link.kakao.com";
        } else if (i97 == 2) {
            str79 = "alpha-pf-link.kakao.com";
        } else if (i97 == 3) {
            str79 = "beta-pf-link.kakao.com";
        } else if (i97 == 4) {
            str79 = "cbt-pf-link.kakao.com";
        } else {
            if (i97 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str79 = "pf-link.kakao.com";
        }
        S0 = str79;
        d dVar2 = a;
        int[] iArr3 = h.a;
        int i98 = iArr3[dVar2.ordinal()];
        if (i98 != 1 && i98 != 2 && i98 != 3 && i98 != 4 && i98 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        T0 = "beta-preview-attach.kakaomail.io";
        int i99 = iArr3[dVar2.ordinal()];
        if (i99 == 1) {
            str107 = "sandbox-api1-kage.kakao.com";
        } else if (i99 == 2) {
            str107 = "alpha-api1-kage.kakao.com";
        } else if (i99 != 3 && i99 != 4 && i99 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        U0 = str107;
        int i100 = iArr3[dVar2.ordinal()];
        if (i100 == 1 || i100 == 2 || i100 == 3) {
            str80 = "sandbox-openchat-bot.devel.kakao.com";
        } else if (i100 == 4) {
            str80 = "cbt-openchat-bot.kakao.com";
        } else {
            if (i100 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str80 = "open-bot.kakao.com";
        }
        V0 = str80;
        W0 = "cs.kakao.com/helps_html/1073209469";
        int i101 = iArr3[dVar2.ordinal()];
        if (i101 == 1 || i101 == 2) {
            str81 = "sandbox-m.ticket.melon.com";
        } else if (i101 == 3) {
            str81 = "cbt-m.ticket.melon.com";
        } else {
            if (i101 != 4 && i101 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str81 = "m.ticket.melon.com";
        }
        X0 = str81;
        int i102 = iArr3[dVar2.ordinal()];
        if (i102 == 1) {
            str82 = "sandbox-my.kakao.com";
        } else if (i102 == 2) {
            str82 = "alpha-my.kakao.com";
        } else if (i102 == 3) {
            str82 = "cbt2-my.kakao.com";
        } else if (i102 == 4) {
            str82 = "cbt-my.kakao.com";
        } else {
            if (i102 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str82 = "my.kakao.com";
        }
        Y0 = str82;
        int i103 = iArr3[dVar2.ordinal()];
        if (i103 == 1 || i103 == 2) {
            str83 = "sandbox.pay.kakao.com";
        } else if (i103 == 3) {
            str83 = "cbt.pay.kakao.com";
        } else {
            if (i103 != 4 && i103 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str83 = "pay.kakao.com";
        }
        Z0 = str83;
        int i104 = iArr3[dVar2.ordinal()];
        if (i104 == 1) {
            str84 = "sandbox-shopping-userauth-web.kakao.com";
        } else if (i104 == 2) {
            str84 = "alpha-shopping-userauth-web.kakao.com";
        } else if (i104 == 3) {
            str84 = "beta-shopping-userauth-web.kakao.com";
        } else {
            if (i104 != 4 && i104 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str84 = "shopping-userauth-web.kakao.com";
        }
        a1 = str84;
        int i105 = iArr3[dVar2.ordinal()];
        if (i105 == 1 || i105 == 2) {
            str85 = "sandbox-shopper.devel.kakao.com";
        } else if (i105 == 3) {
            str85 = "beta-shopper.devel.kakao.com";
        } else {
            if (i105 != 4 && i105 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str85 = "shopper.kakao.com";
        }
        b1 = str85;
        int i106 = iArr3[dVar2.ordinal()];
        if (i106 == 1 || i106 == 2) {
            str86 = "m-sandbox-shoppinghow.devel.kakao.com";
        } else if (i106 == 3 || i106 == 4) {
            str86 = "m-cbt-shoppinghow.devel.kakao.com";
        } else {
            if (i106 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str86 = "m.shoppinghow.kakao.com";
        }
        c1 = str86;
        int i107 = iArr3[dVar2.ordinal()];
        if (i107 == 1 || i107 == 2) {
            str87 = "sandbox-pcms.devel.kakao.com";
        } else if (i107 == 3) {
            str87 = "beta-pcms.kakao.com";
        } else {
            if (i107 != 4 && i107 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str87 = "pcms.kakao.com";
        }
        d1 = str87;
        int i108 = iArr3[dVar2.ordinal()];
        if (i108 == 1) {
            str88 = "sandbox-shoppinglive.devel.kakao.com";
        } else if (i108 == 2) {
            str88 = "alpha-shoppinglive.devel.kakao.com";
        } else if (i108 == 3) {
            str88 = "beta-shoppinglive.kakao.com";
        } else {
            if (i108 != 4 && i108 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str88 = "shoppinglive.kakao.com";
        }
        e1 = str88;
        int i109 = iArr3[dVar2.ordinal()];
        if (i109 == 1 || i109 == 2) {
            str89 = "sandbox-storeboard.kakao.com";
        } else if (i109 == 3) {
            str89 = "beta-storeboard.kakao.com";
        } else {
            if (i109 != 4 && i109 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str89 = "storeboard.kakao.com";
        }
        f1 = str89;
        int i110 = iArr3[dVar2.ordinal()];
        if (i110 == 1 || i110 == 2) {
            str90 = "https://st.kakaocdn.net/commerce_ui/static/front-gift/lottie-animations/purchase-complete/sandbox/data.json";
        } else if (i110 == 3) {
            str90 = "https://st.kakaocdn.net/commerce_ui/static/front-gift/lottie-animations/purchase-complete/beta/data.json";
        } else {
            if (i110 != 4 && i110 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str90 = "https://st.kakaocdn.net/commerce_ui/static/front-gift/lottie-animations/purchase-complete/real/data.json";
        }
        g1 = str90;
        int i111 = iArr3[dVar2.ordinal()];
        if (i111 == 1) {
            str91 = "sandbox-wallet.devel.kakao.com";
        } else if (i111 == 2 || i111 == 3 || i111 == 4) {
            str91 = "cbt-wallet.kakao.com";
        } else {
            if (i111 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str91 = "wallet.kakao.com";
        }
        h1 = str91;
        int i112 = iArr3[dVar2.ordinal()];
        if (i112 == 1 || i112 == 2) {
            str92 = "sandbox-on.devel.kakao.com";
        } else if (i112 == 3 || i112 == 4) {
            str92 = "cbt-on.kakao.com";
        } else {
            if (i112 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str92 = "on.kakao.com";
        }
        i1 = str92;
        int i113 = iArr3[dVar2.ordinal()];
        if (i113 == 1 || i113 == 2) {
            str93 = "sandbox-vaccine-qr.devel.kakao.com";
        } else if (i113 == 3 || i113 == 4) {
            str93 = "cbt-vaccine-qr.kakao.com";
        } else {
            if (i113 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str93 = "vaccine-qr.kakao.com";
        }
        j1 = str93;
        int i114 = iArr3[dVar2.ordinal()];
        k1 = i114 != 1 ? i114 != 4 ? "talksafety.kakao.com" : "cbt-talksafety.devel.kakao.com" : "sandbox-talksafety.devel.kakao.com";
        int i115 = iArr3[dVar2.ordinal()];
        if (i115 == 1) {
            str94 = "sandbox-digitaldocs.kakao.com";
        } else if (i115 == 2) {
            str94 = "alpha-digitaldocs.kakao.com";
        } else if (i115 == 3) {
            str94 = "beta-digitaldocs.kakao.com";
        } else if (i115 == 4) {
            str94 = "cbt-digitaldocs.kakao.com";
        } else {
            if (i115 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str94 = "digitaldocs.kakao.com";
        }
        l1 = str94;
        int i116 = iArr3[dVar2.ordinal()];
        if (i116 == 1 || i116 == 2) {
            str104 = "rocket.devel.kakao.com";
        } else if (i116 != 3 && i116 != 4) {
            if (i116 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str104 = "center-pf.kakao.com";
        }
        m1 = str104;
        int i117 = iArr3[dVar2.ordinal()];
        if (i117 == 1 || i117 == 2) {
            str95 = "sandbox-mystore.devel.kakao.com";
        } else if (i117 == 3 || i117 == 4) {
            str95 = "cbt-mystore.devel.kakao.com";
        } else {
            if (i117 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str95 = "mystore.kakao.com";
        }
        n1 = str95;
        int i118 = iArr3[dVar2.ordinal()];
        if (i118 != 1 && i118 != 2 && i118 != 3 && i118 != 4 && i118 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        o1 = "https://cs.kakao.com/helps?service=190";
        int i119 = iArr3[dVar2.ordinal()];
        if (i119 != 1 && i119 != 2 && i119 != 3 && i119 != 4 && i119 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        p1 = "dapi.kakao.com";
        int i120 = iArr3[dVar2.ordinal()];
        q1 = i120 != 1 ? i120 != 2 ? i120 != 3 ? "pc.kakao.com" : "beta-pc.kakao.com" : "alpha-pc.kakao.com" : "sandbox-pc.kakao.com";
        int i121 = iArr3[dVar2.ordinal()];
        r1 = i121 != 1 ? i121 != 4 ? "talk-pilsner.kakao.com/talkfinder-web/" : "cbt-talk-pilsner.kakao.com/talkfinder-web/" : "sandbox-talk-pilsner.kakao.com/talkfinder-web/";
        int i122 = iArr3[dVar2.ordinal()];
        s1 = i122 != 1 ? i122 != 2 ? (i122 == 3 || i122 == 4) ? "cbt-digitalcard.kakao.com" : "digitalcard.kakao.com" : "digitalcard.kakao.com" : "sandbox-digitalcard.devel.kakao.com";
        int i123 = iArr3[dVar2.ordinal()];
        t1 = i123 != 1 ? i123 != 2 ? (i123 == 3 || i123 == 4) ? "cbt-student-id.kakao.com" : "student-id.kakao.com" : "student-id.kakao.com" : "sandbox-student-id.devel.kakao.com";
        int i124 = iArr3[dVar2.ordinal()];
        u1 = i124 != 1 ? i124 != 4 ? "employee-id.kakao.com" : "cbt-employee-id.kakao.com" : "sandbox-employee-id.devel.kakao.com";
        int i125 = iArr3[dVar2.ordinal()];
        v1 = i125 != 1 ? i125 != 4 ? "digital-card.kakao.com" : "cbt-digital-card.kakao.com" : "sandbox-digital-card.devel.kakao.com";
        int i126 = iArr3[dVar2.ordinal()];
        if (i126 == 1) {
            str96 = "sandbox-openlink.kakao.com";
        } else if (i126 == 2) {
            str96 = "dev-openlink.kakao.com";
        } else if (i126 == 3 || i126 == 4) {
            str96 = "cbt-openlink.kakao.com";
        } else {
            if (i126 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str96 = "openlink.kakao.com";
        }
        w1 = str96;
        int i127 = iArr3[dVar2.ordinal()];
        if (i127 == 1 || i127 == 2) {
            str97 = "story.dev.onkakao.net";
        } else if (i127 == 3) {
            str97 = "stage.storyhome.kakao.com";
        } else {
            if (i127 != 4 && i127 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str97 = "storyhome.kakao.com";
        }
        x1 = str97;
        int i128 = iArr3[dVar2.ordinal()];
        y1 = i128 != 1 ? i128 != 2 ? i128 != 3 ? i128 != 4 ? "clink.kakao.com" : "cbt-clink.kakao.com" : "beta-clink.kakao.com" : "clink.kakao.com" : "sandbox-clink.kakao.com";
        int i129 = iArr3[dVar2.ordinal()];
        String str110 = "twg-sandbox.kakaocdn.net";
        String str111 = i129 != 1 ? (i129 == 2 || i129 != 3) ? "twg.kakaocdn.net" : "twg-beta.kakaocdn.net" : "twg-sandbox.kakaocdn.net";
        z1 = str111;
        int i130 = iArr3[dVar2.ordinal()];
        A1 = i130 != 1 ? i130 != 2 ? (i130 == 3 || i130 == 4) ? "beta-together.kakao.com" : "together.kakao.com" : "together.kakao.com" : "sandbox-together.kakao.com";
        int i131 = iArr3[dVar2.ordinal()];
        if (i131 == 1) {
            str98 = "sandbox-calendar.kakao.com";
        } else if (i131 == 2) {
            str98 = "alpha-calendar.kakao.com";
        } else if (i131 == 3 || i131 == 4) {
            str98 = "cbt-calendar.kakao.com";
        } else {
            if (i131 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str98 = "calendar.kakao.com";
        }
        B1 = str98;
        int i132 = iArr3[dVar2.ordinal()];
        if (i132 != 1 && (i132 == 3 || i132 == 4 || i132 == 5)) {
            str110 = "twg-chat-t.kakaocdn.net";
        }
        C1 = str110;
        int i133 = iArr3[dVar2.ordinal()];
        D1 = i133 != 1 ? i133 != 2 ? "mk.kakaocdn.net" : "alpha-mk.kakaocdn.net" : "sandbox-mk.kakaocdn.net";
        int i134 = iArr3[dVar2.ordinal()];
        if (i134 == 1) {
            str99 = "sandbox-invite.kakao.com";
        } else if (i134 == 2) {
            str99 = "alpha-invite.devel.kakao.com";
        } else if (i134 == 3) {
            str99 = "beta-invite.kakao.com";
        } else {
            if (i134 != 4 && i134 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str99 = "invite.kakao.com";
        }
        E1 = str99;
        int i135 = iArr3[dVar2.ordinal()];
        F1 = i135 != 4 ? i135 != 5 ? "https://cs.devel.kakao.com/helps_html/1073206059" : "https://cs.kakao.com/helps_html/1073209915 " : "https://cs-cbt.devel.kakao.com/helps_html/1073206990";
        int i136 = iArr3[dVar2.ordinal()];
        G1 = i136 != 1 ? (i136 == 3 || i136 == 4) ? "https://cbt-linkify.kakao.com" : i136 != 5 ? "https://sandbox-linkify.kakao.com" : "https://linkify.kakao.com" : "https://sandbox-linkify.kakao.com";
        int i137 = iArr3[dVar2.ordinal()];
        H1 = i137 != 1 ? i137 != 4 ? i137 != 5 ? "with.kakao.com" : "with.kakao.com" : "beta-with.devel.kakao.com" : "sandbox-with.devel.kakao.com";
        int i138 = iArr3[dVar2.ordinal()];
        I1 = i138 != 1 ? i138 != 4 ? i138 != 5 ? "mini-game.kakao.com" : "mini-game.kakao.com" : "cbt-mini-game.kakao.com" : "sandbox-mini-game.devel.kakao.com";
        int i139 = iArr3[dVar2.ordinal()];
        if (i139 == 1) {
            str100 = "sandbox-openchat-market.devel.kakao.com";
        } else if (i139 == 2) {
            str100 = "dev-openchat-market.devel.kakao.com";
        } else if (i139 == 3 || i139 == 4) {
            str100 = "cbt-openchat-market.kakao.com";
        } else {
            if (i139 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str100 = "openchat-market.kakao.com";
        }
        J1 = str100;
        int i140 = iArr3[dVar2.ordinal()];
        K1 = i140 != 1 ? i140 != 4 ? i140 != 5 ? "polls.kakao.com" : "polls.kakao.com" : "cbt-polls.kakao.com" : "sandbox-polls.devel.kakao.com";
        L1 = iArr3[dVar2.ordinal()] == 1 ? "sandbox-talkbot.devel.kakao.com" : "talkbot.kakao.com";
        M1 = iArr3[dVar2.ordinal()] == 1 ? "sandbox-shortform.devel.kakao.com" : "shortform.kakao.com";
        int i141 = iArr3[dVar2.ordinal()];
        N1 = i141 != 1 ? i141 != 4 ? i141 != 5 ? "kamp.kakao.com" : "kamp.kakao.com" : "cbt-kamp.kakao.com" : "sbox-kamp.devel.kakao.com";
        O1 = s0 + "/kmap-ping/webview/location-share-target";
        d dVar3 = a;
        int[] iArr4 = h.a;
        int i142 = iArr4[dVar3.ordinal()];
        P1 = i142 != 1 ? i142 != 4 ? "app.map.kakao.com/info/agree/location/third-party" : "cbt-app-map.devel.kakao.com/info/agree/location/third-party" : "sandbox-app-map.devel.kakao.com/info/agree/location/third-party";
        int i143 = iArr4[dVar3.ordinal()];
        Q1 = i143 != 1 ? i143 != 4 ? i143 != 5 ? "https://sandbox-shortform-studio.devel.kakao.com" : "https://shortform-studio.kakao.com" : "https://cbt-shortform-studio.kakao.com" : "https://sandbox-shortform-studio.devel.kakao.com";
        int i144 = iArr4[dVar3.ordinal()];
        R1 = i144 != 1 ? i144 != 4 ? i144 != 5 ? "https://talkcloud-dev.kakao.com/inapp/home" : "https://talkcloud.kakao.com/inapp/home" : "https://talkcloud-cbt.kakao.com/inapp/home" : "https://talkcloud-sandbox.kakao.com/inapp/home";
        int i145 = iArr4[dVar3.ordinal()];
        S1 = i145 != 1 ? i145 != 4 ? i145 != 5 ? "sandbox-kanana.devel.kakao.com" : "kanana.kakao.com" : "cbt-kanana.kakao.com" : "dev-kanana.devel.kakao.com";
    }

    public static final String a() {
        return R1;
    }

    public static final String b() {
        return O1;
    }

    public static final String c() {
        return P1;
    }

    public static final String d() {
        return F1;
    }

    public static final String e() {
        return G1;
    }

    public static final String f() {
        return N1;
    }

    public static final String g() {
        return S1;
    }

    public static final String h() {
        return J1;
    }

    public static final String i() {
        return K1;
    }

    public static final String j() {
        return Q1;
    }

    public static final String k() {
        return M1;
    }

    public static final String l() {
        return L1;
    }

    public static final String m() {
        return G0;
    }

    public static final String n(String str) {
        Intrinsics.j(str, "<this>");
        return "http://" + str;
    }

    public static final String o(String str) {
        Intrinsics.j(str, "<this>");
        return "https://" + str;
    }
}
