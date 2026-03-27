package ry0;

import com.google.common.collect.k;
import com.kakao.talk.activity.main.chatroom.z;
import com.kakao.talk.application.App;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.loco.exception.LocoStatusException;
import com.kakao.talk.loco.net.exception.LocoException;
import com.kakao.talk.log.noncrash.OpenLinkChatsException;
import com.kakao.talk.openlink.db.model.OpenLink;
import cq.ChatData;
import cq.ChatInfo;
import cq.ChatInfoMember;
import cq.ChatRoom;
import eA.C1938i;
import eA.C1946q;
import gN.K;
import hN.q;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import jp.C2844b;
import jp.EnumC2843a;
import jp.EnumC2846d;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import mf.O3;
import pa.r;
import rx0.a;
import ry0.C0989d;
import ry0.C1079d;
import ry0.C1560c;
import ry0.C2616P0;
import ry0.C2635Z;
import ry0.C2730t;
import ry0.EnumC1925a;
import ry0.InterfaceC1569i;
import ry0.N;
import ry0.O;
import ry0.ThreadFactoryC1087l;
import ry0.d0;
import v0.y;

/* JADX INFO: renamed from: hp.J0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomListManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 ü\u00012\u00020\u0001:\u0006»\u0001¡\u0001\u009f\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0003J\u001d\u0010\u0011\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J+\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J-\u0010&\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J'\u0010)\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u0016H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\r¢\u0006\u0004\b2\u0010\u0003J\u001b\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u00103\u001a\u00020\u0018¢\u0006\u0004\b4\u00105J-\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b7\u00108J)\u00109\u001a\u0004\u0018\u00010\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00160\u00042\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u00103\u001a\u00020\u0018¢\u0006\u0004\b;\u00105J\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\r2\b\u0010@\u001a\u0004\u0018\u00010\n¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\r2\u0006\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020\r2\b\b\u0002\u0010G\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bH\u0010IJ!\u0010J\u001a\u00020\r2\b\b\u0002\u0010G\u001a\u00020\u00182\b\b\u0002\u0010D\u001a\u00020C¢\u0006\u0004\bJ\u0010KJ\u001b\u0010L\u001a\u00020\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bR\u0010QJ\u0017\u0010S\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bS\u0010QJ\u0017\u0010T\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bT\u0010QJ\u0015\u0010U\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bU\u0010OJ$\u0010W\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010V\u001a\u00020\u0018H\u0086@¢\u0006\u0004\bW\u0010XJ\"\u0010Z\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010Y\u001a\u00020\u0018H\u0086@¢\u0006\u0004\bZ\u0010XJ\u001f\u0010\\\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b\\\u0010]J3\u0010b\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010_\u001a\u0004\u0018\u00010^2\b\u0010`\u001a\u0004\u0018\u00010^2\b\u0010a\u001a\u0004\u0018\u00010^¢\u0006\u0004\bb\u0010cJ\u0015\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bg\u0010hJ\u0017\u0010k\u001a\u00020\u00052\u0006\u0010j\u001a\u00020iH\u0007¢\u0006\u0004\bk\u0010lJ\u0019\u0010o\u001a\u0004\u0018\u00010\u00052\u0006\u0010n\u001a\u00020mH\u0007¢\u0006\u0004\bo\u0010pJ)\u0010q\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010[\u001a\u00020\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\bq\u0010'J\u000f\u0010r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u0004\u0018\u00010\u00052\u0006\u0010t\u001a\u00020\u0016¢\u0006\u0004\bu\u0010QJ)\u0010w\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00162\u0006\u0010v\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0004\bw\u0010xJ\u001d\u0010{\u001a\u00020\u00182\u0006\u0010y\u001a\u00020\u00052\u0006\u0010z\u001a\u00020\u0016¢\u0006\u0004\b{\u0010|J\u0015\u0010}\u001a\u00020\u00182\u0006\u0010y\u001a\u00020\u0005¢\u0006\u0004\b}\u0010~J\u0017\u0010\u0080\u0001\u001a\u00020\r2\u0006\u0010\u007f\u001a\u00020\u0016¢\u0006\u0005\b\u0080\u0001\u0010OJ\u000f\u0010\u0081\u0001\u001a\u00020\r¢\u0006\u0005\b\u0081\u0001\u0010\u0003J\u0015\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0005\b\u0082\u0001\u0010\u0007J \u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010v\u001a\u00020\u0016H\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001d\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0005\b\u0085\u0001\u00100J\u001e\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010v\u001a\u00020\u0016¢\u0006\u0006\b\u0086\u0001\u0010\u0084\u0001J\u001d\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0005\b\u0087\u0001\u00100J\u001e\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010v\u001a\u00020\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0084\u0001J \u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010v\u001a\u00020\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u0084\u0001J(\u0010\u008e\u0001\u001a\u00020\u00052\n\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00012\n\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J.\u0010\u0090\u0001\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u008b\u0001\u001a\u00030\u008a\u00012\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0019\u0010\u0092\u0001\u001a\u00020\r2\u0006\u0010v\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0092\u0001\u0010OJ\u001a\u0010\u0093\u0001\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001a\u0010\u0095\u0001\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001a\u0010\u0097\u0001\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0094\u0001J\u001a\u0010\u0098\u0001\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0094\u0001J\u0018\u0010\u0099\u0001\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J#\u0010\u009c\u0001\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0007\u0010\u009b\u0001\u001a\u00020\u0005H\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001b\u0010\u009f\u0001\u001a\u00020\u00182\u0007\u0010\u009e\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0006\b\u009f\u0001\u0010\u009a\u0001J+\u0010¡\u0001\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00162\u000f\u0010 \u0001\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0004H\u0017¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\"\u0010£\u0001\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u0016H\u0017¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0019\u0010¥\u0001\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u0016H\u0017¢\u0006\u0005\b¥\u0001\u0010OJ\u001a\u0010¦\u0001\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0006\b¦\u0001\u0010\u0096\u0001J\u0015\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0005\b§\u0001\u0010\u0007J\u0015\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\u0005\b¨\u0001\u0010\u0007J+\u0010¬\u0001\u001a\u00020\r2\u0019\u0010«\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u00050©\u0001j\t\u0012\u0004\u0012\u00020\u0005`ª\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J-\u0010³\u0001\u001a\u00020\r2\b\u0010¯\u0001\u001a\u00030®\u00012\u0007\u0010°\u0001\u001a\u00020\u00162\b\u0010²\u0001\u001a\u00030±\u0001¢\u0006\u0006\b³\u0001\u0010´\u0001J\u001b\u0010¶\u0001\u001a\u00030µ\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0018\u0010¸\u0001\u001a\u00020<2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u000f\u0010º\u0001\u001a\u00020\r¢\u0006\u0005\bº\u0001\u0010\u0003J\u0019\u0010»\u0001\u001a\u00020\r2\u0006\u0010v\u001a\u00020\u0016H\u0016¢\u0006\u0005\b»\u0001\u0010OJ\u0013\u0010¼\u0001\u001a\u00020\rH\u0086@¢\u0006\u0006\b¼\u0001\u0010½\u0001R$\u0010À\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050¾\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010¿\u0001R$\u0010Ã\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00050Á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010Â\u0001R%\u0010Ç\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0005\u0012\u00030Å\u00010Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010Æ\u0001R\u001f\u0010É\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010È\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010Ê\u0001R,\u0010Ì\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130Ä\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010Æ\u0001R>\u0010Î\u0001\u001a)\u0012\r\u0012\u000b Í\u0001*\u0004\u0018\u00010\u00160\u0016 Í\u0001*\u0013\u0012\r\u0012\u000b Í\u0001*\u0004\u0018\u00010\u00160\u0016\u0018\u00010\u00040\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010È\u0001R\u001a\u0010Ñ\u0001\u001a\u00030Ï\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010Ð\u0001R(\u0010×\u0001\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bE\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010Ò\u0001R\u001a\u0010Û\u0001\u001a\u00030Ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010Ú\u0001R\"\u0010Þ\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0018\u0018\u00010Ü\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010Ý\u0001R\u0018\u0010â\u0001\u001a\u00030ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R*\u0010æ\u0001\u001a\u00020\u00182\u0007\u0010ã\u0001\u001a\u00020\u00188\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bä\u0001\u0010Ò\u0001\u001a\u0006\bå\u0001\u0010Ô\u0001R\u0014\u0010è\u0001\u001a\u00020\u00188F¢\u0006\b\u001a\u0006\bç\u0001\u0010Ô\u0001R\u0019\u0010ê\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0007\u001a\u0005\bé\u0001\u0010\u0007R\u0019\u0010ì\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0007\u001a\u0005\bë\u0001\u0010\u0007R\u0019\u0010î\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00138F¢\u0006\u0007\u001a\u0005\bí\u0001\u0010\u0007R\u0019\u0010ð\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048F¢\u0006\u0007\u001a\u0005\bï\u0001\u0010\u0007R\u0019\u0010ò\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048F¢\u0006\u0007\u001a\u0005\bñ\u0001\u0010\u0007R\u0019\u0010ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0007\u001a\u0005\bó\u0001\u0010\u0007R\u0014\u0010÷\u0001\u001a\u00020<8F¢\u0006\b\u001a\u0006\bõ\u0001\u0010ö\u0001R\u0014\u0010ù\u0001\u001a\u00020<8F¢\u0006\b\u001a\u0006\bø\u0001\u0010ö\u0001R\u0019\u0010û\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048G¢\u0006\u0007\u001a\u0005\bú\u0001\u0010\u0007¨\u0006ý\u0001"}, d2 = {"Lhp/J0;", "LgN/K;", "<init>", "()V", "", "Lhp/t;", "A1", "()Ljava/util/List;", "Lhp/P0;", "chatRoomListUpdate", "Ljava/lang/Runnable;", "R", "(Lhp/P0;)Ljava/lang/Runnable;", "", "t1", "z1", "list", "D1", "(Ljava/util/List;)V", "", "chatRooms", "M", "", "chatRoomId", "", "includePreChatRoom", "includeSoftDeleted", "e0", "(JZZ)Lhp/t;", "Lcom/kakao/talk/openlink/db/model/OpenLink;", "openLink", "V", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)Lhp/t;", "chatId", "Ljp/a;", "chatRoomType", "", "userIds", "Z0", "(JLjp/a;[J)Lhp/t;", "userId", "Y0", "(JLjp/a;J)Lhp/t;", "considerNoNotiSetting", "", "g1", "(Z)[I", "M0", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)Ljava/util/List;", "u0", "T", "exceptOpenLink", "s0", "(Z)Ljava/util/List;", "exceptChatRoom", "m0", "(Ljava/util/List;Lhp/t;)Ljava/util/List;", "b1", "(Ljava/util/List;Lhp/t;)Lhp/t;", "t0", "", "oldVersion", "H0", "(I)Ljava/util/List;", "callback", "m1", "(Ljava/lang/Runnable;)V", "Lhp/R0;", "chatRoomSortType", "i", "(Lhp/R0;)V", "messageUpdated", "v1", "(ZLjp/a;)V", "u1", "(ZLhp/R0;)V", "h1", "(Ljp/a;)V", "o1", "(J)V", "l0", "(J)Lhp/t;", "d0", "h0", "g0", "P", "force", "j0", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isNeedToChatInfo", "i0", "type", "W0", "(Ljp/a;[J)Lhp/t;", "", "referer", "joinTicket", "params", "W", "(Lcom/kakao/talk/openlink/db/model/OpenLink;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lhp/t;", "LXi/q;", "adViewController", "Lcom/kakao/talk/activity/main/chatroom/z;", "L0", "(LXi/q;)Lcom/kakao/talk/activity/main/chatroom/z;", "Lcq/b;", "chatInfo", "U0", "(Lcq/b;)Lhp/t;", "Lcq/a;", "chatData", "T0", "(Lcq/a;)Lhp/t;", "S0", "K0", "()Lhp/t;", "othersUserId", "d1", "openLinkId", "X0", "(JJ[J)Lhp/t;", "chatRoom", "beforeChatRoomId", "B1", "(Lhp/t;J)Z", "Q", "(Lhp/t;)Z", "id", "r1", "p1", "X", "Y", "(J)Ljava/util/List;", "y0", "x0", "P0", "b0", "a1", "Lcq/g;", "locoChatRoom", "Ljp/d;", "chatRoomOriginType", "j1", "(Lcq/g;Ljp/d;)Lhp/t;", "g", "(Lcom/kakao/talk/openlink/db/model/OpenLink;Lcq/g;Ljp/d;)J", "d", "j", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)Z", "l", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)V", "e", "f", "U", "(J)Z", "removedChatRoom", "k", "(Lcom/kakao/talk/openlink/db/model/OpenLink;Lhp/t;)V", "linkId", "a", "blindUserIds", "b", "(JLjava/util/List;)V", "q1", "(JJ)V", "O", "h", "B0", "q0", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "chatRoomsToUpdate", "C1", "(Ljava/util/ArrayList;)V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "feedLogId", "LIp/a;", "feedType", "n1", "(Lcom/kakao/talk/db/model/chatlog/c;JLIp/a;)V", "Lhp/J0$a$a;", "C0", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)Lhp/J0$a$a;", "I0", "(Lcom/kakao/talk/openlink/db/model/OpenLink;)I", "F0", "c", "N", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "allChatRooms", "Lv0/y;", "Lv0/y;", "preChatCache", "", "Ljava/util/concurrent/locks/Condition;", "Ljava/util/Map;", "chatInfoConditionMap", "Ljava/util/List;", "sortedChatRoomsForUI", "Lhp/t;", "memoChatRoom", "chatRoomsByOpenLinkIdForUI", "kotlin.jvm.PlatformType", "softDeletedChatRoomList", "Lhp/J0$b;", "Lhp/J0$b;", "fetchStatus", "Z", "D0", "()Z", "s1", "(Z)V", "destroyed", "checkedPinValidation", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "chatInfoLock", "Ljava/util/concurrent/Future;", "Ljava/util/concurrent/Future;", "loading", "Lhp/J0$c;", "m", "Lhp/J0$c;", "sortExecutor", "value", "n", "l1", "isSortedChatRoomsForUIInitialized", "k1", "isFetchedAllRoomsFromDB", "c0", "allVisibleChatRooms", "E0", "favoriteChatRooms", "r0", "chatRoomsWhenDrawer", "o0", "chatRoomsIdWhenDrawer", "p0", "chatRoomsIdWhenWarehouse", "J0", "listForLogin", "e1", "()I", "totalUnreadCount", "f1", "unreadCountOfOpenChat", "n0", "chatRoomsForDrawerRestore", "o", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2603J0 implements K {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;
    public static volatile C2603J0 q;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public C2730t memoChatRoom;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public volatile boolean destroyed;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public volatile boolean checkedPinValidation;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Future<Boolean> loading;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isSortedChatRoomsForUIInitialized;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConcurrentHashMap<Long, C2730t> allChatRooms = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final y<Long, C2730t> preChatCache = new y<>(5);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map<Long, Condition> chatInfoConditionMap = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List<C2730t> sortedChatRoomsForUI = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Map<Long, List<C2730t>> chatRoomsByOpenLinkIdForUI = new ConcurrentHashMap();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final List<Long> softDeletedChatRoomList = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public volatile b fetchStatus = b.NOT_FETCHED;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ReentrantLock chatInfoLock = new ReentrantLock();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final c sortExecutor = new c();

    /* JADX INFO: renamed from: hp.J0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomListManager.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u000eJ\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u000eJ\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ#\u0010\"\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lhp/J0$a;", "", "<init>", "()V", "Lhp/J0;", "j", "()Lhp/J0;", "", "p", "h", "Lhp/t;", "chatRoom", "", "c", "(Lhp/t;)Z", "d", "g", "exceptOpenLink", "e", "(Lhp/t;Z)Z", "k", "l", "", "chatRoomId", "m", "(J)Z", "n", "b", "f", "o", "Ljp/a;", "type", "", "userIds", "i", "(Ljp/a;[J)J", "", "LOGIN_CHATROOM_LIMIT", "I", "sInstance", "Lhp/J0;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: hp.J0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChatRoomListManager.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B+\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u000b\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010¨\u0006\u001b"}, d2 = {"Lhp/J0$a$a;", "", "Lhp/t;", "lastChild", "", "unreadCount", "childSize", "", "failedSendingLog", "<init>", "(Lhp/t;IIZ)V", "a", "Lhp/t;", "c", "()Lhp/t;", "b", "I", "d", "()I", "Z", "()Z", "", "e", "J", "lastLogId", "f", "lastUpdatedAt", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0373a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final C2730t lastChild;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final int unreadCount;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final int childSize;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final boolean failedSendingLog;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @JvmField
            public long lastLogId;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @JvmField
            public int lastUpdatedAt;

            public C0373a(C2730t c2730t, int i, int i2, boolean z) {
                this.lastChild = c2730t;
                this.unreadCount = i;
                this.childSize = i2;
                this.failedSendingLog = z;
                if (c2730t != null) {
                    this.lastUpdatedAt = c2730t.getLastUpdatedAt();
                    this.lastLogId = c2730t.getLastLogId();
                } else {
                    this.lastUpdatedAt = 0;
                    this.lastLogId = 0L;
                }
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getChildSize() {
                return this.childSize;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getFailedSendingLog() {
                return this.failedSendingLog;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final C2730t getLastChild() {
                return this.lastChild;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getUnreadCount() {
                return this.unreadCount;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean b(C2730t chatRoom) {
            Intrinsics.j(chatRoom, "chatRoom");
            if (chatRoom.getIsDestroyed()) {
                return false;
            }
            return ((chatRoom.y1() != EnumC2843a.NormalMulti && chatRoom.y1() != EnumC2843a.NormalDirect) || chatRoom.D2() || chatRoom.R1() || O3.G(chatRoom) || O3.I(chatRoom)) ? false : true;
        }

        public final boolean c(C2730t chatRoom) {
            Intrinsics.j(chatRoom, "chatRoom");
            return ((chatRoom.y1() != EnumC2843a.NormalMulti && chatRoom.y1() != EnumC2843a.SecretMulti) || chatRoom.getIsDestroyed() || O3.r(chatRoom) || chatRoom.R1() || O3.g(chatRoom) || O3.G(chatRoom) || O3.I(chatRoom)) ? false : true;
        }

        public final boolean d(C2730t chatRoom) {
            Intrinsics.j(chatRoom, "chatRoom");
            return (chatRoom.getIsDestroyed() || C2844b.s(chatRoom.y1()) || chatRoom.R1() || O3.g(chatRoom) || chatRoom.D2() || O3.G(chatRoom) || !f(chatRoom) || C2844b.r(chatRoom.y1()) || O3.j(chatRoom) || O3.I(chatRoom)) ? false : true;
        }

        public final boolean e(C2730t chatRoom, boolean exceptOpenLink) {
            Intrinsics.j(chatRoom, "chatRoom");
            return exceptOpenLink ? d(chatRoom) && !O3.q(chatRoom) : d(chatRoom);
        }

        public final boolean f(C2730t chatRoom) {
            if (O3.q(chatRoom)) {
                return (O3.r(chatRoom) || q.y().i(chatRoom)) ? false : true;
            }
            return true;
        }

        public final boolean g(C2730t chatRoom) {
            Intrinsics.j(chatRoom, "chatRoom");
            return (chatRoom.getIsDestroyed() || chatRoom.R1() || O3.g(chatRoom) || chatRoom.D2() || O3.G(chatRoom) || O3.I(chatRoom) || !f(chatRoom)) ? false : true;
        }

        public final void h() {
            if (C2603J0.q != null) {
                C2603J0 c2603j0 = C2603J0.q;
                if (c2603j0 == null) {
                    Intrinsics.B("sInstance");
                    c2603j0 = null;
                }
                c2603j0.T();
            }
        }

        public final long i(EnumC2843a type, long[] userIds) {
            return (userIds == null || userIds.length != 1 || userIds[0] <= 0 || C2844b.p(type)) ? C2844b.k(type) ? -HU.h.a.t() : -C1079d.t() : C2844b.u(type) ? userIds[0] - Long.MAX_VALUE : -userIds[0];
        }

        @JvmStatic
        public final C2603J0 j() {
            if (C2603J0.q == null) {
                synchronized (C2603J0.class) {
                    try {
                        if (C2603J0.q == null) {
                            C2603J0.q = new C2603J0();
                            C2603J0 c2603j0 = C2603J0.q;
                            if (c2603j0 == null) {
                                Intrinsics.B("sInstance");
                                c2603j0 = null;
                            }
                            c2603j0.s1(false);
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            C2603J0 c2603j02 = C2603J0.q;
            if (c2603j02 == null) {
                Intrinsics.B("sInstance");
                c2603j02 = null;
            }
            if (c2603j02.getDestroyed()) {
                C2603J0 c2603j03 = C2603J0.q;
                if (c2603j03 == null) {
                    Intrinsics.B("sInstance");
                    c2603j03 = null;
                }
                c2603j03.m1(null);
                C2603J0 c2603j04 = C2603J0.q;
                if (c2603j04 == null) {
                    Intrinsics.B("sInstance");
                    c2603j04 = null;
                }
                c2603j04.s1(false);
            }
            C2603J0 c2603j05 = C2603J0.q;
            if (c2603j05 != null) {
                return c2603j05;
            }
            Intrinsics.B("sInstance");
            return null;
        }

        public final boolean k(C2730t chatRoom) {
            Intrinsics.j(chatRoom, "chatRoom");
            return (chatRoom.getIsDestroyed() || C2844b.s(chatRoom.y1()) || C2844b.r(chatRoom.y1()) || O3.r(chatRoom) || O3.q(chatRoom) || O3.g(chatRoom) || O3.G(chatRoom) || C2844b.u(chatRoom.y1()) || O3.I(chatRoom)) ? false : true;
        }

        public final boolean l(C2730t chatRoom) {
            Intrinsics.j(chatRoom, "chatRoom");
            return (chatRoom.getIsDestroyed() || O3.p(chatRoom) || O3.r(chatRoom) || O3.q(chatRoom) || O3.g(chatRoom) || O3.G(chatRoom) || C2844b.u(chatRoom.y1()) || O3.I(chatRoom)) ? false : true;
        }

        public final boolean m(long chatRoomId) {
            C2603J0 c2603j0 = C2603J0.q;
            if (c2603j0 == null) {
                Intrinsics.B("sInstance");
                c2603j0 = null;
            }
            C2730t c2730tF0 = C2603J0.f0(c2603j0, chatRoomId, true, false, 4, null);
            if (c2730tF0 != null) {
                return o(c2730tF0);
            }
            return false;
        }

        public final boolean n(C2730t chatRoom) {
            Intrinsics.j(chatRoom, "chatRoom");
            return (chatRoom.getIsDestroyed() || C2844b.s(chatRoom.y1()) || O3.r(chatRoom) || O3.q(chatRoom) || O3.g(chatRoom) || O3.G(chatRoom) || C2844b.u(chatRoom.y1()) || O3.I(chatRoom)) ? false : true;
        }

        public final boolean o(C2730t chatRoom) {
            return (chatRoom.getIsDestroyed() || O3.r(chatRoom) || O3.g(chatRoom) || O3.G(chatRoom) || C2844b.u(chatRoom.y1()) || O3.I(chatRoom)) ? false : true;
        }

        public final void p() {
            MasterDatabase.INSTANCE.c().O().u();
            if (C2603J0.q != null) {
                j().T();
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: hp.J0$b */
    /* JADX INFO: compiled from: ChatRoomListManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lhp/J0$b;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_FETCHED", "PARTIALLY_FETCHED", "ALL_FETCHED", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b NOT_FETCHED = new b("NOT_FETCHED", 0);
        public static final b PARTIALLY_FETCHED = new b("PARTIALLY_FETCHED", 1);
        public static final b ALL_FETCHED = new b("ALL_FETCHED", 2);

        private static final /* synthetic */ b[] $values() {
            return new b[]{NOT_FETCHED, PARTIALLY_FETCHED, ALL_FETCHED};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: hp.J0$c */
    /* JADX INFO: compiled from: ChatRoomListManager.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lhp/J0$c;", "Ljava/lang/Runnable;", "<init>", "()V", "", "messageUpdated", "Lhp/R0;", "chatRoomSortType", "Lkotlin/Function1;", "Lhp/P0;", "jobSupplier", "", "b", "(ZLhp/R0;Lkotlin/jvm/functions/Function1;)V", "run", "a", "()Ljava/lang/Runnable;", "", "C", "J", "CHATROOM_SORT_DELAY", "D", "Lhp/R0;", "Ljava/util/Deque;", "E", "Ljava/util/Deque;", "jobStack", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "F", "Ljava/util/concurrent/ScheduledExecutorService;", "executorService", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Runnable {

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public EnumC2619R0 chatRoomSortType;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final long CHATROOM_SORT_DELAY = 300;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public final Deque<Runnable> jobStack = new ArrayDeque();

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        public final ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC1087l("chatRoom list sortExecutor", null, false, 6, null));

        public final synchronized Runnable a() {
            Runnable runnablePop;
            runnablePop = this.jobStack.pop();
            this.jobStack.clear();
            this.chatRoomSortType = null;
            Intrinsics.g(runnablePop);
            return runnablePop;
        }

        public final synchronized void b(boolean messageUpdated, EnumC2619R0 chatRoomSortType, Function1<? super C2616P0, ? extends Runnable> jobSupplier) {
            try {
                Intrinsics.j(chatRoomSortType, "chatRoomSortType");
                Intrinsics.j(jobSupplier, "jobSupplier");
                EnumC2619R0 enumC2619R0 = this.chatRoomSortType;
                if (enumC2619R0 != null) {
                    this.chatRoomSortType = EnumC2619R0.INSTANCE.b(enumC2619R0, chatRoomSortType);
                } else {
                    this.chatRoomSortType = chatRoomSortType;
                }
                this.jobStack.push((Runnable) jobSupplier.invoke(C2616P0.INSTANCE.a(messageUpdated, this.chatRoomSortType)));
                this.executorService.schedule(this, this.CHATROOM_SORT_DELAY, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a().run();
        }
    }

    /* JADX INFO: renamed from: hp.J0$d */
    /* JADX INFO: compiled from: ChatRoomListManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListManager", f = "ChatRoomListManager.kt", l = {1614, 1620, 1633, 1652}, m = "cleanTimeChatNoiseFeed")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public /* synthetic */ Object G;
        public int I;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C2603J0.this.N(this);
        }
    }

    /* JADX INFO: renamed from: hp.J0$e */
    /* JADX INFO: compiled from: ChatRoomListManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListManager", f = "ChatRoomListManager.kt", l = {715}, m = "getChatRoomOrChatInfo")
    public static final class e extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C2603J0.this.i0(0L, false, this);
        }
    }

    /* JADX INFO: renamed from: hp.J0$f */
    /* JADX INFO: compiled from: ChatRoomListManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListManager", f = "ChatRoomListManager.kt", l = {691}, m = "getChatRoomOrChatInfoThrow")
    public static final class f extends ContinuationImpl {
        public Object C;
        public Object D;
        public long E;
        public /* synthetic */ Object F;
        public int H;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return C2603J0.this.j0(0L, false, this);
        }
    }

    /* JADX INFO: renamed from: hp.J0$g */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((C2730t) t).S()), Integer.valueOf(((C2730t) t2).S()));
        }
    }

    /* JADX INFO: renamed from: hp.J0$h */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class h<T> implements Comparator {
        public final /* synthetic */ Comparator C;

        public h(Comparator comparator) {
            this.C = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.C.compare(t, t2);
            return iCompare != 0 ? iCompare : px0.c.e(Integer.valueOf(((C2730t) t2).getLastUpdatedAt()), Integer.valueOf(((C2730t) t).getLastUpdatedAt()));
        }
    }

    /* JADX INFO: renamed from: hp.J0$i */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class i<T> implements Comparator {
        public final /* synthetic */ Comparator C;

        public i(Comparator comparator) {
            this.C = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.C.compare(t, t2);
            return iCompare != 0 ? iCompare : px0.c.e(Long.valueOf(((C2730t) t2).getId()), Long.valueOf(((C2730t) t).getId()));
        }
    }

    /* JADX INFO: renamed from: hp.J0$j, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ChatRoomListManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lry0/M;", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListManager$loadChatRooms$1", f = "ChatRoomListManager.kt", l = {373, 1903}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public long G;
        public int H;
        public /* synthetic */ Object I;
        public final /* synthetic */ Runnable K;

        /* JADX INFO: renamed from: hp.J0$j$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: ChatRoomListManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListManager$loadChatRooms$1$2", f = "ChatRoomListManager.kt", l = {}, m = "invokeSuspend")
        public static final class C0374a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;

            public C0374a(Continuation<? super C0374a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0374a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                rs.f.a.initWarehouseInfoList();
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Runnable runnable, Continuation<? super M> continuation) {
            super(2, continuation);
            this.K = runnable;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            M m = C2603J0.this.new M(this.K, continuation);
            m.I = obj;
            return m;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(17:0|2|100|(1:(1:(6:6|102|7|8|48|(4:50|(2:53|51)|115|45)(11:54|55|113|56|60|61|62|(1:66)|67|90|91))(2:11|12))(3:13|14|15))(4:19|104|20|21)|16|108|24|(2:27|25)|116|31|109|32|36|(1:38)|39|(6:41|62|(2:64|66)|67|90|91)(5:42|106|43|44|45)|(2:(0)|(1:99))) */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
        
            if (r13 == r2) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x009c, code lost:
        
            r10 = r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00ad, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
        
            r7 = kotlin.Result.D;
            kotlin.Result.b(kotlin.ResultKt.a(r0));
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0129, code lost:
        
            if (r7 != r2) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x012b, code lost:
        
            return r2;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x021b  */
        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12, types: [long] */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v15, types: [long] */
        /* JADX WARN: Type inference failed for: r10v16 */
        /* JADX WARN: Type inference failed for: r10v17 */
        /* JADX WARN: Type inference failed for: r10v18 */
        /* JADX WARN: Type inference failed for: r10v19 */
        /* JADX WARN: Type inference failed for: r10v2, types: [long] */
        /* JADX WARN: Type inference failed for: r10v20 */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v4, types: [long] */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [long] */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v3 */
        /* JADX WARN: Type inference failed for: r15v0 */
        /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r15v7 */
        /* JADX WARN: Type inference failed for: r15v8 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0129 -> B:48:0x012c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 671
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ry0.C2603J0.M.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: hp.J0$k, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatRoomListManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.chatroom.ChatRoomListManager$updateChatRoom$2", f = "ChatRoomListManager.kt", l = {951}, m = "invokeSuspend")
    public static final class C2604k extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long D;
        public final /* synthetic */ long E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2604k(long j, long j2, Continuation<? super C2604k> continuation) {
            super(2, continuation);
            this.D = j;
            this.E = j2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2604k(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    com.kakao.talk.manager.send.sending.b bVar = com.kakao.talk.manager.send.sending.b.a;
                    long j = this.D;
                    long j2 = this.E;
                    this.C = 1;
                    if (bVar.F(j, j2, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
            } catch (Exception unused) {
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C2603J0() {
        m1(null);
    }

    public static final boolean A0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean C(C2730t c2730t) {
        Intrinsics.g(c2730t);
        return !c2730t.getIsDestroyed();
    }

    public static final boolean D(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean E(C2730t c2730t) {
        return c2730t != null && C2844b.f(c2730t.y1());
    }

    public static final boolean F(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @JvmStatic
    public static final C2603J0 G0() {
        return INSTANCE.j();
    }

    public static final boolean N0(OpenLink openLink, C2730t c2730t) {
        return c2730t != null && c2730t.getLinkId() == openLink.x() && O3.r(c2730t);
    }

    public static final boolean O0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final boolean Q0(C2730t c2730t) {
        return c2730t != null && O3.r(c2730t);
    }

    public static final boolean R0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static final void S(C2603J0 c2603j0, C2616P0 c2616p0) {
        c2603j0.t1();
        Tp.a.a.g(new C1938i(16, c2616p0), 200L);
    }

    public static /* synthetic */ C2730t V0(C2603J0 c2603j0, long j, EnumC2843a enumC2843a, long[] jArr, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            jArr = null;
        }
        return c2603j0.S0(j, enumC2843a, jArr);
    }

    public static final boolean Z(long j, C2730t c2730t) {
        return c2730t != null && c2730t.getLinkId() == j;
    }

    public static final boolean a0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ C2730t c1(C2603J0 c2603j0, List list, C2730t c2730t, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c2730t = null;
        }
        return c2603j0.b1(list, c2730t);
    }

    public static /* synthetic */ C2730t f0(C2603J0 c2603j0, long j, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return c2603j0.e0(j, z, z2);
    }

    public static /* synthetic */ void i1(C2603J0 c2603j0, EnumC2843a enumC2843a, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            enumC2843a = null;
        }
        c2603j0.h1(enumC2843a);
    }

    public static /* synthetic */ Object k0(C2603J0 c2603j0, long j, boolean z, Continuation continuation, int i2, Object obj) throws ExecutionException, LocoStatusException, LocoException, InterruptedException {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return c2603j0.j0(j, z, continuation);
    }

    public static final boolean v0(OpenLink openLink, C2730t c2730t) {
        return (c2730t == null || c2730t.getLinkId() != openLink.x() || O3.r(c2730t)) ? false : true;
    }

    public static final boolean w0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public static /* synthetic */ void w1(C2603J0 c2603j0, boolean z, EnumC2619R0 enumC2619R0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            enumC2619R0 = EnumC2619R0.SORT_ALL;
        }
        c2603j0.u1(z, enumC2619R0);
    }

    public static /* synthetic */ void x1(C2603J0 c2603j0, boolean z, EnumC2843a enumC2843a, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        c2603j0.v1(z, enumC2843a);
    }

    public static final Runnable y1(C2603J0 c2603j0, C2616P0 c2616p0) {
        Intrinsics.j(c2616p0, "chatRoomListUpdate");
        return c2603j0.R(c2616p0);
    }

    public static final boolean z0(C2730t c2730t) {
        return (c2730t == null || O3.r(c2730t)) ? false : true;
    }

    public final List<C2730t> A1() {
        C2730t c2730t;
        List arrayList;
        ArrayList arrayList2 = new ArrayList(this.sortedChatRoomsForUI);
        HashMap map = new HashMap();
        Iterator it = arrayList2.iterator();
        Intrinsics.i(it, "iterator(...)");
        while (it.hasNext()) {
            C2730t c2730t2 = (C2730t) it.next();
            if (c2730t2.getLinkId() > 0 && !c2730t2.v2()) {
                if (map.containsKey(Long.valueOf(c2730t2.getLinkId()))) {
                    Object obj = map.get(Long.valueOf(c2730t2.getLinkId()));
                    Intrinsics.g(obj);
                    arrayList = (List) obj;
                } else {
                    arrayList = new ArrayList();
                    map.put(Long.valueOf(c2730t2.getLinkId()), arrayList);
                }
                Intrinsics.g(c2730t2);
                arrayList.add(c2730t2);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            List list = (List) entry.getValue();
            OpenLink openLinkC = q.y().c(jLongValue);
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    c2730t = null;
                    break;
                }
                c2730t = (C2730t) it2.next();
                if (O3.r(c2730t)) {
                    break;
                }
            }
            if (openLinkC != null && openLinkC.X() && openLinkC.Z()) {
                if (c2730t == null) {
                    openLinkC.toString();
                    list.toString();
                } else {
                    int iIndexOf = arrayList2.indexOf(c2730t);
                    List list2 = list;
                    int size = list2.size();
                    int i2 = -1;
                    for (int i3 = 0; i3 < size; i3++) {
                        C2730t c2730t3 = (C2730t) list.get(i3);
                        int iIndexOf2 = arrayList2.indexOf(c2730t3);
                        if (!Intrinsics.e(c2730t, c2730t3) && c2730t3.I0() > 0) {
                            if (i2 >= 0) {
                                iIndexOf2 = Math.min(i2, iIndexOf2);
                            }
                            i2 = iIndexOf2;
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(list2);
                    if (i2 < 0 || i2 > iIndexOf) {
                        arrayList3.remove(c2730t);
                        arrayList2.removeAll(arrayList3);
                    } else {
                        C2730t c2730t4 = (C2730t) arrayList2.get(i2);
                        arrayList3.remove(c2730t4);
                        arrayList2.removeAll(arrayList3);
                        arrayList2.set(arrayList2.indexOf(c2730t4), c2730t);
                    }
                }
            } else if (c2730t != null) {
                arrayList2.remove(c2730t);
            }
        }
        Iterator it3 = map.entrySet().iterator();
        while (it3.hasNext()) {
            List list3 = (List) ((Map.Entry) it3.next()).getValue();
            if (!list3.isEmpty()) {
                Collections.sort(list3, ip.f.INSTANCE.b(HU.f.a.N()));
            }
        }
        this.chatRoomsByOpenLinkIdForUI = new ConcurrentHashMap(map);
        List<C2730t> listSynchronizedList = Collections.synchronizedList(arrayList2);
        Intrinsics.i(listSynchronizedList, "synchronizedList(...)");
        return listSynchronizedList;
    }

    public final List<C2730t> B0() {
        ArrayList arrayList = new ArrayList();
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (c2730t.y1() != EnumC2843a.PlusDirect && !O3.q(c2730t)) {
                arrayList.add(c2730t);
            }
        }
        return arrayList;
    }

    public final boolean B1(C2730t chatRoom, long beforeChatRoomId) {
        Intrinsics.j(chatRoom, "chatRoom");
        if (beforeChatRoomId == 0) {
            return false;
        }
        long id = chatRoom.getId();
        if (id == beforeChatRoomId) {
            return false;
        }
        synchronized (this.preChatCache) {
            try {
                if (this.preChatCache.remove(Long.valueOf(beforeChatRoomId)) != null) {
                    this.preChatCache.put(Long.valueOf(id), chatRoom);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.allChatRooms.remove(Long.valueOf(beforeChatRoomId)) != null && this.allChatRooms.putIfAbsent(Long.valueOf(id), chatRoom) != null) {
            return false;
        }
        if (com.kakao.talk.manager.send.sending.b.a.y(beforeChatRoomId)) {
            ry0.i.f((CoroutineContext) null, new C2604k(beforeChatRoomId, id, null), 1, (Object) null);
        }
        Tp.a.a.b(new C1938i(18, Long.valueOf(chatRoom.getId())));
        return true;
    }

    public final Companion.C0373a C0(OpenLink openLink) {
        List<C2730t> listEmptyList;
        if (openLink == null || (listEmptyList = y0(openLink)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        int iZ1 = 0;
        C2730t c2730t = null;
        boolean z = false;
        for (C2730t c2730t2 : listEmptyList) {
            if (!c2730t2.h0()) {
                iZ1 += c2730t2.z1();
            }
            if (com.kakao.talk.manager.send.sending.b.a.w(c2730t2)) {
                z = true;
            }
            if (c2730t2.getId() > 0 && (c2730t == null || c2730t.I0() <= c2730t2.I0())) {
                c2730t = c2730t2;
            }
        }
        return new Companion.C0373a(c2730t, iZ1, listEmptyList.size(), z);
    }

    public final void C1(ArrayList<C2730t> chatRoomsToUpdate) {
        Intrinsics.j(chatRoomsToUpdate, "chatRoomsToUpdate");
        C2706m0.a.G(chatRoomsToUpdate);
        Tp.a aVar = Tp.a.a;
        aVar.b(new C1946q(4));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(chatRoomsToUpdate, 10));
        Iterator<T> it = chatRoomsToUpdate.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((C2730t) it.next()).getId()));
        }
        Boolean bool = Boolean.FALSE;
        aVar.b(new C1938i(26, new Triple(arrayList, bool, bool)));
    }

    /* JADX INFO: renamed from: D0, reason: from getter */
    public final boolean getDestroyed() {
        return this.destroyed;
    }

    public final void D1(List<C2730t> list) {
        try {
            if (!k1() || this.checkedPinValidation) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) ph.a.a.c().getValue()).iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                if (jLongValue != -9223372036854775794L && jLongValue != -9223372036854775792L && jLongValue != -9223372036854775784L && jLongValue != -9223372036854775799L && jLongValue != -9223372036854775791L && jLongValue != -9223372036854775793L) {
                    Iterator<C2730t> it2 = list.iterator();
                    boolean z = false;
                    while (it2.hasNext()) {
                        if (jLongValue == it2.next().getId()) {
                            z = true;
                        }
                    }
                    if (!z) {
                        arrayList.add(Long.valueOf(jLongValue));
                    }
                }
            }
            Iterator it3 = arrayList.iterator();
            Intrinsics.i(it3, "iterator(...)");
            while (it3.hasNext()) {
                HU.f.a.s3(((Number) it3.next()).longValue());
            }
            this.checkedPinValidation = true;
        } catch (Exception unused) {
        }
    }

    public final List<C2730t> E0() {
        ArrayList arrayList = new ArrayList();
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (c2730t.d2() && !c2730t.getIsDestroyed()) {
                arrayList.add(c2730t);
            }
        }
        return arrayList;
    }

    public final void F0() {
        String str;
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (c2730t.s0().h0()) {
                if (C2844b.e(c2730t.y1())) {
                    str = "d";
                } else {
                    int iS = c2730t.S() + 1;
                    str = iS >= 150 ? "m4" : iS >= 50 ? "m3" : iS >= 15 ? "m2" : "m1";
                }
                EnumC1925a.C004.action(53).e("t", EnumC2843a.INSTANCE.d(c2730t)).e("m", str).h();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r0.get().booleanValue() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<ry0.C2730t> H0(int r5) {
        /*
            r4 = this;
            boolean r0 = r4.k1()     // Catch: java.lang.Exception -> L52
            if (r0 != 0) goto L19
            java.util.concurrent.Future<java.lang.Boolean> r0 = r4.loading     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L52
            kotlin.jvm.internal.Intrinsics.g(r0)     // Catch: java.lang.Exception -> L52
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L52
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L52
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L52
        L19:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Exception -> L52
            r0.<init>()     // Catch: java.lang.Exception -> L52
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L52
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, hp.t> r4 = r4.allChatRooms     // Catch: java.lang.Exception -> L52
            java.util.Collection r4 = r4.values()     // Catch: java.lang.Exception -> L52
            r1.<init>(r4)     // Catch: java.lang.Exception -> L52
            java.util.Iterator r4 = r1.iterator()     // Catch: java.lang.Exception -> L52
        L2d:
            boolean r1 = r4.hasNext()     // Catch: java.lang.Exception -> L52
            if (r1 == 0) goto L51
            java.lang.Object r1 = r4.next()     // Catch: java.lang.Exception -> L52
            hp.t r1 = (ry0.C2730t) r1     // Catch: java.lang.Exception -> L52
            Op.c r2 = r1.getLastChatLogType()     // Catch: java.lang.Exception -> L52
            Op.c r3 = Op.c.UNDEFINED     // Catch: java.lang.Exception -> L52
            if (r2 == r3) goto L4d
            Op.c r2 = r1.getLastChatLogType()     // Catch: java.lang.Exception -> L52
            Op.c r3 = Op.c.Leverage     // Catch: java.lang.Exception -> L52
            if (r2 != r3) goto L2d
            r2 = 8250(0x203a, float:1.1561E-41)
            if (r5 >= r2) goto L2d
        L4d:
            r0.add(r1)     // Catch: java.lang.Exception -> L52
            goto L2d
        L51:
            return r0
        L52:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2603J0.H0(int):java.util.List");
    }

    public final int I0(OpenLink openLink) {
        Object obj;
        Intrinsics.j(openLink, "openLink");
        List<C2730t> listY0 = y0(openLink);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listY0) {
            if (((C2730t) obj2).getId() > 0) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long jI0 = ((C2730t) next).I0();
                do {
                    Object next2 = it.next();
                    long jI02 = ((C2730t) next2).I0();
                    if (jI0 < jI02) {
                        next = next2;
                        jI0 = jI02;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        C2730t c2730t = (C2730t) obj;
        if (c2730t != null) {
            return c2730t.getLastUpdatedAt();
        }
        return 0;
    }

    public final List<C2730t> J0() throws ExecutionException, InterruptedException {
        Future<Boolean> future = this.loading;
        if (future != null) {
            future.get();
        }
        ArrayList<C2730t> arrayList = new ArrayList(this.allChatRooms.values());
        Collections.sort(arrayList, ip.f.INSTANCE.b(HU.f.a.N()));
        ArrayList arrayList2 = new ArrayList();
        for (C2730t c2730t : arrayList) {
            if (arrayList2.size() >= 100) {
                break;
            }
            if (!c2730t.v2() && !C2844b.s(c2730t.y1()) && c2730t.getLastReadLogId() > c2730t.getLastUpdateSeenLogId() && !O3.r(c2730t) && !O3.g(c2730t)) {
                arrayList2.add(c2730t);
            }
        }
        return arrayList2;
    }

    public final C2730t K0() {
        return k1() ? O3.e(this.allChatRooms) : C2706m0.a.s(EnumC2843a.Memo);
    }

    public final z L0(Xi.q adViewController) {
        Intrinsics.j(adViewController, "adViewController");
        return new z(0L, adViewController, adViewController.w(), adViewController.x(), adViewController.o(), 1, (DefaultConstructorMarker) null);
    }

    public final void M(List<C2730t> chatRooms) {
        if (this.memoChatRoom == null) {
            Iterator<C2730t> it = chatRooms.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C2730t next = it.next();
                if (C2844b.k(next.y1())) {
                    this.memoChatRoom = next;
                    break;
                }
            }
        }
        C2730t c2730t = this.memoChatRoom;
        if (c2730t != null) {
            Intrinsics.g(c2730t);
            if (O3.k(c2730t)) {
                TypeIntrinsics.a(chatRooms).remove(this.memoChatRoom);
            }
        }
    }

    public final List<C2730t> M0(final OpenLink openLink) {
        ArrayList arrayList = new ArrayList(this.allChatRooms.values());
        final Function1 function1 = new Function1() { // from class: hp.D0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2603J0.N0(openLink, (C2730t) obj));
            }
        };
        return new ArrayList(k.b(arrayList, new r() { // from class: hp.E0
            public final boolean apply(Object obj) {
                return C2603J0.O0(function1, obj);
            }
        }));
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e5, code lost:
    
        if (r12.j(r7, r6, r2) == r3) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0218, code lost:
    
        if (r0.set(r1, r2) == r3) goto L96;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0143 A[LOOP:0: B:57:0x013d->B:59:0x0143, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0161 A[Catch: Exception -> 0x0046, TRY_ENTER, TryCatch #0 {Exception -> 0x0046, blocks: (B:15:0x0040, B:64:0x0161, B:65:0x016a, B:67:0x0170, B:68:0x0177, B:69:0x0180, B:71:0x0192, B:75:0x019d, B:77:0x01a1, B:80:0x01a9, B:82:0x01ae, B:83:0x01bb, B:85:0x01c1, B:86:0x01d3), top: B:100:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fe  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x010b -> B:63:0x015f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x010e -> B:52:0x010f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x01e5 -> B:16:0x0043). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2603J0.N(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void O(long chatId) {
        C2681f0 c2681f0N;
        C2730t c2730tD0 = d0(chatId);
        if (c2730tD0 == null || (c2681f0N = c2730tD0.J().n()) == null) {
            return;
        }
        C2681f0.f(c2681f0N, null, 1, null);
    }

    public final void P(long chatRoomId) {
        List<Long> list = this.softDeletedChatRoomList;
        Intrinsics.i(list, "softDeletedChatRoomList");
        synchronized (list) {
            try {
                if (this.softDeletedChatRoomList.contains(Long.valueOf(chatRoomId))) {
                    this.softDeletedChatRoomList.remove(Long.valueOf(chatRoomId));
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List<C2730t> P0(OpenLink openLink) {
        Intrinsics.j(openLink, "openLink");
        List<C2730t> listB0 = b0(openLink.x());
        final Function1 function1 = new Function1() { // from class: hp.w0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2603J0.Q0((C2730t) obj));
            }
        };
        return new ArrayList(k.b(listB0, new r() { // from class: hp.x0
            public final boolean apply(Object obj) {
                return C2603J0.R0(function1, obj);
            }
        }));
    }

    public final boolean Q(C2730t chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        long id = chatRoom.getId();
        if (this.allChatRooms.containsKey(Long.valueOf(id)) || this.allChatRooms.putIfAbsent(Long.valueOf(id), chatRoom) != null) {
            return false;
        }
        synchronized (this.preChatCache) {
        }
        Tp.a.a.b(new C1938i(18, Long.valueOf(chatRoom.getId())));
        return true;
    }

    public final Runnable R(final C2616P0 chatRoomListUpdate) {
        return new Runnable() { // from class: hp.I0
            @Override // java.lang.Runnable
            public final void run() {
                C2603J0.S(this.C, chatRoomListUpdate);
            }
        };
    }

    public final C2730t S0(long chatRoomId, EnumC2843a type, long[] userIds) {
        long j;
        C2603J0 c2603j0;
        long j2;
        EnumC2843a enumC2843a;
        C2730t c2730tK0;
        Intrinsics.j(type, "type");
        C2730t c2730tL0 = l0(chatRoomId);
        if (c2730tL0 != null) {
            return c2730tL0;
        }
        if ((C2844b.e(type) || C2844b.r(type)) && !C2844b.p(type) && userIds != null) {
            if (!(userIds.length == 0)) {
                long j3 = userIds[0];
                if (userIds.length > 1) {
                    for (long j4 : userIds) {
                        if (!C0989d.a(Kp.b.a).h(j4)) {
                            j = j4;
                            enumC2843a = type;
                            c2603j0 = this;
                            j2 = chatRoomId;
                            break;
                        }
                    }
                    j = j3;
                    c2603j0 = this;
                    j2 = chatRoomId;
                    enumC2843a = type;
                } else {
                    j = j3;
                    c2603j0 = this;
                    j2 = chatRoomId;
                    enumC2843a = type;
                }
                return c2603j0.Y0(j2, enumC2843a, j);
            }
        }
        return C2844b.p(type) ? Z0(chatRoomId, type, userIds) : ((C2844b.k(type) || (userIds != null && userIds.length == 1 && userIds[0] == HU.h.a.t())) && (c2730tK0 = K0()) != null) ? c2730tK0 : Z0(chatRoomId, type, userIds);
    }

    public final void T() {
        this.allChatRooms.clear();
        this.sortedChatRoomsForUI.clear();
        this.preChatCache.evictAll();
        this.chatInfoConditionMap.clear();
        this.chatRoomsByOpenLinkIdForUI.clear();
        this.fetchStatus = b.NOT_FETCHED;
        this.destroyed = true;
        this.chatInfoLock = new ReentrantLock();
    }

    public final C2730t T0(ChatData chatData) {
        Intrinsics.j(chatData, "chatData");
        List<Long> listE = chatData.e();
        long[] jArr = new long[listE.size()];
        int size = listE.size();
        for (int i2 = 0; i2 < size; i2++) {
            jArr[i2] = listE.get(i2).longValue();
        }
        EnumC2843a enumC2843aA = EnumC2843a.INSTANCE.a(chatData.getType());
        if (enumC2843aA == null) {
            return null;
        }
        return (C2844b.p(enumC2843aA) && C2844b.l(enumC2843aA) && chatData.getLinkId() > 0) ? X0(chatData.getChatId(), chatData.getLinkId(), jArr) : S0(chatData.getChatId(), enumC2843aA, jArr);
    }

    public final boolean U(long chatId) {
        return this.allChatRooms.containsKey(Long.valueOf(chatId));
    }

    public final C2730t U0(ChatInfo chatInfo) {
        Intrinsics.j(chatInfo, "chatInfo");
        EnumC2843a enumC2843aA = EnumC2843a.INSTANCE.a(chatInfo.getType());
        if (enumC2843aA == null) {
            throw new IllegalArgumentException("Unsupported chat type: " + chatInfo.getType());
        }
        List<ChatInfoMember> listE = chatInfo.e();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listE, 10));
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((ChatInfoMember) it.next()).getUserId()));
        }
        long[] longArray = CollectionsKt.toLongArray(arrayList);
        return (C2844b.p(enumC2843aA) && C2844b.l(enumC2843aA) && chatInfo.getLinkId() > 0) ? X0(chatInfo.getChatId(), chatInfo.getLinkId(), longArray) : S0(chatInfo.getChatId(), enumC2843aA, longArray);
    }

    public final C2730t V(OpenLink openLink) {
        Object objH;
        long j = -C1079d.t();
        synchronized (this.preChatCache) {
            try {
                objH = this.preChatCache.get(Long.valueOf(j));
                if (objH == null) {
                    objH = C2730t.INSTANCE.h(j, openLink);
                    this.preChatCache.put(Long.valueOf(j), objH);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Intrinsics.g(objH);
        return (C2730t) objH;
    }

    public final C2730t W(OpenLink openLink, String referer, String joinTicket, String params) {
        Object objI;
        Intrinsics.j(openLink, "openLink");
        long jI = INSTANCE.i(openLink.V() ? EnumC2843a.OpenDirect : EnumC2843a.OpenMulti, new long[]{openLink.L()});
        synchronized (this.preChatCache) {
            try {
                objI = this.preChatCache.get(Long.valueOf(jI));
                if (objI == null) {
                    objI = C2730t.INSTANCE.i(jI, openLink, referer, joinTicket, params);
                    this.preChatCache.put(Long.valueOf(jI), objI);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Intrinsics.g(objI);
        return (C2730t) objI;
    }

    public final C2730t W0(EnumC2843a type, long[] userIds) {
        Intrinsics.j(type, "type");
        return S0(0L, type, userIds);
    }

    public final List<C2730t> X() {
        return new ArrayList(this.allChatRooms.values());
    }

    public final synchronized C2730t X0(long chatId, long openLinkId, long[] userIds) {
        C2730t c2730tL0 = l0(chatId);
        if (c2730tL0 != null) {
            return c2730tL0;
        }
        OpenLink openLinkC = q.y().c(openLinkId);
        if (openLinkC != null && !q.y().x(openLinkC) && !q.y().l(openLinkC)) {
            long jL = openLinkC.L();
            if (k1()) {
                for (C2730t c2730t : this.allChatRooms.values()) {
                    if (c2730t.y1() == EnumC2843a.OpenMulti && c2730t.v2() && c2730t.L1(jL) && c2730t.getLinkId() == openLinkId) {
                        return c2730t;
                    }
                }
            } else {
                C2730t c2730tW = C2706m0.a.w(openLinkId, jL);
                if (c2730tW != null && c2730tW.v2()) {
                    C2730t c2730tPutIfAbsent = this.allChatRooms.putIfAbsent(Long.valueOf(c2730tW.getId()), c2730tW);
                    if (c2730tPutIfAbsent != null) {
                        c2730tW = c2730tPutIfAbsent;
                    }
                    return c2730tW;
                }
            }
        }
        return Z0(chatId, EnumC2843a.OpenMulti, userIds);
    }

    public final List<C2730t> Y(final long openLinkId) {
        ArrayList arrayList = new ArrayList(this.allChatRooms.values());
        final Function1 function1 = new Function1() { // from class: hp.B0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2603J0.Z(openLinkId, (C2730t) obj));
            }
        };
        return new ArrayList(k.b(arrayList, new r() { // from class: hp.C0
            public final boolean apply(Object obj) {
                return C2603J0.a0(function1, obj);
            }
        }));
    }

    public final C2730t Y0(long chatId, EnumC2843a chatRoomType, long userId) {
        if (!k1()) {
            C2730t c2730tX = C2706m0.a.x(userId, chatRoomType);
            if (c2730tX == null) {
                return Z0(chatId, chatRoomType, new long[]{userId});
            }
            C2730t c2730tPutIfAbsent = this.allChatRooms.putIfAbsent(Long.valueOf(c2730tX.getId()), c2730tX);
            return c2730tPutIfAbsent == null ? c2730tX : c2730tPutIfAbsent;
        }
        for (C2730t c2730t : this.allChatRooms.values()) {
            if (c2730t.y1() == chatRoomType || c2730t.y1() == EnumC2843a.PlusDirect) {
                if (c2730t.L1(userId) && (!C2844b.u(c2730t.y1()) || !c2730t.R1())) {
                    return c2730t;
                }
            }
        }
        return Z0(chatId, chatRoomType, new long[]{userId});
    }

    public final C2730t Z0(long chatId, EnumC2843a chatRoomType, long[] userIds) {
        C2730t c2730tB;
        if (chatId == 0) {
            chatId = INSTANCE.i(chatRoomType, userIds);
        }
        synchronized (this.preChatCache) {
            try {
                c2730tB = (C2730t) this.preChatCache.get(Long.valueOf(chatId));
                if (c2730tB == null) {
                    c2730tB = (C2730t) this.preChatCache.get(Long.valueOf(INSTANCE.i(chatRoomType, userIds)));
                }
                if (c2730tB == null) {
                    C2730t.Companion companion = C2730t.INSTANCE;
                    if (userIds == null) {
                        userIds = new long[0];
                    }
                    c2730tB = companion.b(chatId, userIds, chatRoomType);
                    this.preChatCache.put(Long.valueOf(chatId), c2730tB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2730tB;
    }

    public boolean a(long linkId) {
        Iterator<C2730t> it = Y(linkId).iterator();
        while (it.hasNext()) {
            if (!it.next().getIsDestroyed()) {
                return true;
            }
        }
        return false;
    }

    public final List<C2730t> a1(long openLinkId) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.preChatCache) {
            try {
                Iterator it = this.preChatCache.snapshot().entrySet().iterator();
                while (it.hasNext()) {
                    C2730t c2730t = (C2730t) ((Map.Entry) it.next()).getValue();
                    Intrinsics.g(c2730t);
                    if (c2730t.getLinkId() == openLinkId) {
                        arrayList.add(c2730t);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public void b(long chatId, List<Long> blindUserIds) {
        C2681f0 c2681f0N;
        C2730t c2730tD0 = d0(chatId);
        if (c2730tD0 == null || blindUserIds == null || (c2681f0N = c2730tD0.E(blindUserIds).n()) == null) {
            return;
        }
        C2681f0.f(c2681f0N, null, 1, null);
    }

    public final List<C2730t> b0(long openLinkId) {
        ArrayList arrayList = new ArrayList();
        List<C2730t> list = this.chatRoomsByOpenLinkIdForUI.get(Long.valueOf(openLinkId));
        if (list != null && (!list.isEmpty())) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final C2730t b1(List<Long> userIds, C2730t exceptChatRoom) {
        Intrinsics.j(userIds, "userIds");
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (!Intrinsics.e(c2730t, exceptChatRoom) && INSTANCE.e(c2730t, true) && c2730t.U0().getActiveMembersCount() >= 3 && Intrinsics.e(CollectionsKt.toSet(userIds), CollectionsKt.toSet(c2730t.U0().h()))) {
                return c2730t;
            }
        }
        return null;
    }

    public void c(long openLinkId) {
        Iterator<T> it = Y(openLinkId).iterator();
        while (it.hasNext()) {
            C2681f0.f(((C2730t) it.next()).L3(""), null, 1, null);
        }
    }

    public final List<C2730t> c0() {
        ArrayList arrayList = new ArrayList(this.sortedChatRoomsForUI);
        final Function1 function1 = new Function1() { // from class: hp.u0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2603J0.C((C2730t) obj));
            }
        };
        ArrayList arrayListI = com.google.common.collect.K.i(k.b(arrayList, new r() { // from class: hp.v0
            public final boolean apply(Object obj) {
                return C2603J0.D(function1, obj);
            }
        }));
        Intrinsics.i(arrayListI, "newArrayList(...)");
        return arrayListI;
    }

    public void d(long openLinkId) {
        List<C2730t> listY = Y(openLinkId);
        ArrayList arrayList = new ArrayList(listY.size());
        for (C2730t c2730t : listY) {
            if (O3.r(c2730t)) {
                r1(c2730t.getId());
                arrayList.add(Long.valueOf(c2730t.getId()));
            } else {
                arrayList.add(Long.valueOf(c2730t.getId()));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C2635Z.Companion.x0(C2635Z.INSTANCE, arrayList, false, null, 4, null);
    }

    public final C2730t d0(long chatRoomId) {
        return f0(this, chatRoomId, false, false, 4, null);
    }

    public final C2730t d1(long othersUserId) {
        for (C2730t c2730t : this.allChatRooms.values()) {
            if (c2730t.y1() == EnumC2843a.SecretDirect && c2730t.L1(othersUserId)) {
                return c2730t;
            }
        }
        return null;
    }

    public boolean e(OpenLink openLink) {
        Intrinsics.j(openLink, "openLink");
        List<C2730t> listA1 = a1(openLink.x());
        if (!u0(openLink).isEmpty() || !listA1.isEmpty()) {
            return false;
        }
        l(openLink);
        return true;
    }

    public final C2730t e0(long chatRoomId, boolean includePreChatRoom, boolean includeSoftDeleted) {
        C2730t c2730tPutIfAbsent;
        Object obj;
        if (k1() && this.allChatRooms.containsKey(Long.valueOf(chatRoomId))) {
            return this.allChatRooms.get(Long.valueOf(chatRoomId));
        }
        if (chatRoomId == -9223372036854775803L) {
            return C2730t.INSTANCE.f();
        }
        if (includePreChatRoom) {
            synchronized (this.preChatCache) {
                obj = this.preChatCache.get(Long.valueOf(chatRoomId));
                Unit unit = Unit.a;
            }
            if (obj != null) {
                return (C2730t) obj;
            }
        }
        if (chatRoomId > 0 && !includeSoftDeleted) {
            List<Long> list = this.softDeletedChatRoomList;
            Intrinsics.i(list, "softDeletedChatRoomList");
            synchronized (list) {
                if (this.softDeletedChatRoomList.contains(Long.valueOf(chatRoomId))) {
                    return null;
                }
                Unit unit2 = Unit.a;
            }
        }
        if (k1() || !this.allChatRooms.containsKey(Long.valueOf(chatRoomId))) {
            C2730t c2730tO = C2706m0.a.o(chatRoomId);
            if (c2730tO == null || (c2730tPutIfAbsent = this.allChatRooms.putIfAbsent(Long.valueOf(chatRoomId), c2730tO)) == null) {
                c2730tPutIfAbsent = c2730tO;
            }
        } else {
            c2730tPutIfAbsent = this.allChatRooms.get(Long.valueOf(chatRoomId));
        }
        return c2730tPutIfAbsent;
    }

    public final int e1() throws ExecutionException, InterruptedException {
        return g1(false)[0];
    }

    public boolean f(OpenLink openLink) {
        Intrinsics.j(openLink, "openLink");
        return !Y(openLink.x()).isEmpty();
    }

    public final int f1() throws ExecutionException, InterruptedException {
        int iZ1;
        Future<Boolean> future = this.loading;
        if (future != null) {
            future.get();
        }
        int i2 = 0;
        for (C2730t c2730t : this.allChatRooms.values()) {
            if (!O3.r(c2730t) && O3.q(c2730t) && !com.kakao.talk.activity.chatroom.e.D0.g(c2730t.getId()) && !c2730t.h0() && !c2730t.getIsDestroyed() && (iZ1 = c2730t.z1()) > 0) {
                i2 += iZ1;
            }
        }
        return i2;
    }

    public long g(OpenLink openLink, ChatRoom locoChatRoom, EnumC2846d chatRoomOriginType) throws ExecutionException, InterruptedException {
        Intrinsics.j(openLink, "openLink");
        Intrinsics.j(locoChatRoom, "locoChatRoom");
        Intrinsics.j(chatRoomOriginType, "chatRoomOriginType");
        if (d0(locoChatRoom.getChatId()) == null) {
            List<Long> listA = locoChatRoom.a();
            long[] jArr = new long[listA.size()];
            int size = listA.size();
            for (int i2 = 0; i2 < size; i2++) {
                jArr[i2] = listA.get(i2).longValue();
            }
            long chatId = locoChatRoom.getChatId();
            EnumC2843a enumC2843aA = EnumC2843a.INSTANCE.a(locoChatRoom.getType());
            Intrinsics.g(enumC2843aA);
            C2730t c2730tS0 = S0(chatId, enumC2843aA, jArr);
            c2730tS0.d5(App.I.a().getString(2132022020));
            Future futureF = C2681f0.f(c2730tS0.g3(locoChatRoom, chatRoomOriginType, openLink), null, 1, null);
            Intrinsics.g(futureF);
            if (((Boolean) futureF.get()).booleanValue()) {
                Future futureF2 = C2681f0.f(c2730tS0.W2(openLink), null, 1, null);
                Intrinsics.g(futureF2);
                if (((Boolean) futureF2.get()).booleanValue()) {
                    if (O3.q(c2730tS0)) {
                        Result.a(c2730tS0.U0().f(c2730tS0.getId(), c2730tS0.getLinkId()));
                    } else {
                        c2730tS0.U0().e(c2730tS0.getId());
                    }
                }
            }
        }
        long chatId2 = locoChatRoom.getChatId();
        Tp.a.a.g(new C1938i(16, C2616P0.Companion.i(C2616P0.INSTANCE, false, 1, null)), 300L);
        return chatId2;
    }

    public final C2730t g0(long chatRoomId) {
        if (this.fetchStatus != b.PARTIALLY_FETCHED) {
            return d0(chatRoomId);
        }
        if (this.allChatRooms.containsKey(Long.valueOf(chatRoomId))) {
            return this.allChatRooms.get(Long.valueOf(chatRoomId));
        }
        return null;
    }

    public final int[] g1(boolean considerNoNotiSetting) throws ExecutionException, InterruptedException {
        Future<Boolean> future = this.loading;
        if (future != null) {
            future.get();
        }
        int i2 = 0;
        boolean z = considerNoNotiSetting && HU.f.a.x2();
        int i3 = 0;
        for (C2730t c2730t : this.allChatRooms.values()) {
            if (!O3.r(c2730t) && !O3.g(c2730t) && !O3.j(c2730t) && !O3.I(c2730t) && !com.kakao.talk.activity.chatroom.e.D0.g(c2730t.getId()) && !c2730t.h0() && !c2730t.getIsDestroyed() && !O3.G(c2730t) && !c2730t.f2() && (!q.y().h(c2730t) || !c2730t.b2())) {
                int iZ1 = c2730t.z1();
                if (iZ1 > 0) {
                    i2 += iZ1;
                    if (z && c2730t.s0().W()) {
                        i3 += iZ1;
                    }
                }
            }
        }
        if (!z) {
            i3 = i2;
        }
        return new int[]{i2, i3};
    }

    public void h(OpenLink openLink) {
        Intrinsics.j(openLink, "openLink");
        Iterator<C2730t> it = Y(openLink.x()).iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (HU.f.a.s3(it.next().getId())) {
                z = true;
            }
        }
        if (z) {
            i(EnumC2619R0.SORT_OPENLINK);
        }
    }

    public final C2730t h0(long chatRoomId) {
        return e0(chatRoomId, false, true);
    }

    public final void h1(EnumC2843a chatRoomType) {
        R(C2616P0.Companion.d(C2616P0.INSTANCE, false, chatRoomType, 1, null)).run();
    }

    public void i(EnumC2619R0 chatRoomSortType) {
        Intrinsics.j(chatRoomSortType, "chatRoomSortType");
        u1(false, chatRoomSortType);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.exception.LocoStatusException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakao.talk.loco.net.exception.LocoException */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i0(long r9, boolean r11, kotlin.coroutines.Continuation<? super ry0.C2730t> r12) throws com.kakao.talk.loco.exception.LocoStatusException, com.kakao.talk.loco.net.exception.LocoException, com.kakao.talk.activity.chatroom.exception.ChatRoomNotFoundException, java.lang.InterruptedException {
        /*
            r8 = this;
            boolean r0 = r12 instanceof ry0.C2603J0.e
            if (r0 == 0) goto L14
            r0 = r12
            hp.J0$e r0 = (ry0.C2603J0.e) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.F = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            hp.J0$e r0 = new hp.J0$e
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r5.D
            java.lang.Object r0 = rx0.a.f()
            int r1 = r5.F
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            java.lang.Object r8 = r5.C
            hp.t r8 = (ry0.C2730t) r8
            kotlin.ResultKt.b(r12)     // Catch: java.lang.Exception -> L2f
            return r12
        L2f:
            r0 = move-exception
            r9 = r0
            goto L59
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.ResultKt.b(r12)
            hp.t r12 = r8.d0(r9)
            if (r12 != 0) goto L5d
            if (r11 == 0) goto L5d
            r5.C = r12     // Catch: java.lang.Exception -> L56
            r5.F = r2     // Catch: java.lang.Exception -> L56
            r4 = 0
            r6 = 2
            r7 = 0
            r1 = r8
            r2 = r9
            java.lang.Object r8 = k0(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L56
            if (r8 != r0) goto L55
            return r0
        L55:
            return r8
        L56:
            r0 = move-exception
            r9 = r0
            r8 = r12
        L59:
            r9.toString()
            return r8
        L5d:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2603J0.i0(long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean j(OpenLink openLink) throws ExecutionException, InterruptedException {
        Intrinsics.j(openLink, "openLink");
        List<C2730t> listM0 = M0(openLink);
        if (listM0.isEmpty()) {
            C2730t c2730tV = V(openLink);
            Intrinsics.g(c2730tV);
            C2681f0 c2681f0W2 = c2730tV.W2(openLink);
            Future futureF = c2681f0W2 != null ? C2681f0.f(c2681f0W2, null, 1, null) : null;
            Intrinsics.g(futureF);
            if (((Boolean) futureF.get()).booleanValue()) {
                return true;
            }
            r1(c2730tV.getId());
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(c2730tV.getId()));
            C2635Z.Companion.x0(C2635Z.INSTANCE, arrayList, false, null, 4, null);
            return false;
        }
        if (listM0.size() <= 1) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = listM0.size();
        for (int i2 = 1; i2 < size; i2++) {
            long id = listM0.get(i2).getId();
            r1(id);
            arrayList2.add(Long.valueOf(id));
        }
        C2635Z.Companion.x0(C2635Z.INSTANCE, arrayList2, false, null, 4, null);
        InterfaceC1569i.a.a(C1560c.a, new OpenLinkChatsException("generateOpenLinkChatsIfNeed - openlink chats is too many"), null, 2, null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j0(long r8, boolean r10, kotlin.coroutines.Continuation<? super ry0.C2730t> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C2603J0.j0(long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final C2730t j1(ChatRoom locoChatRoom, EnumC2846d chatRoomOriginType) throws ExecutionException, InterruptedException {
        C2730t c2730tD0;
        if (locoChatRoom != null) {
            c2730tD0 = d0(locoChatRoom.getChatId());
            if (c2730tD0 == null) {
                List<Long> listA = locoChatRoom.a();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listA) {
                    if (((Number) obj).longValue() != C0989d.a(Kp.b.a).getUserId()) {
                        arrayList.add(obj);
                    }
                }
                long[] jArr = new long[arrayList.size()];
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    jArr[i2] = ((Number) arrayList.get(i2)).longValue();
                }
                C2730t c2730tZ0 = Z0(locoChatRoom.getChatId(), EnumC2843a.INSTANCE.a(locoChatRoom.getType()), jArr);
                Intrinsics.g(chatRoomOriginType);
                if (((Boolean) C2681f0.f(C2730t.h3(c2730tZ0, locoChatRoom, chatRoomOriginType, null, 4, null), null, 1, null).get()).booleanValue()) {
                    if (O3.q(c2730tZ0)) {
                        Result.a(c2730tZ0.U0().f(c2730tZ0.getId(), c2730tZ0.getLinkId()));
                    } else {
                        c2730tZ0.U0().e(c2730tZ0.getId());
                    }
                }
                c2730tD0 = c2730tZ0;
            }
        } else {
            c2730tD0 = null;
        }
        Tp.a.a.g(new C1938i(16, C2616P0.Companion.d(C2616P0.INSTANCE, false, c2730tD0 != null ? c2730tD0.y1() : null, 1, null)), 300L);
        Intrinsics.g(c2730tD0);
        return c2730tD0;
    }

    public void k(OpenLink openLink, C2730t removedChatRoom) {
        Intrinsics.j(openLink, "openLink");
        Intrinsics.j(removedChatRoom, "removedChatRoom");
        List<C2730t> listM0 = M0(openLink);
        if (listM0.isEmpty()) {
            return;
        }
        for (C2730t c2730t : u0(openLink)) {
            if (!c2730t.v2() && (removedChatRoom == null || removedChatRoom.I0() <= c2730t.I0())) {
                removedChatRoom = c2730t;
            }
        }
        if (removedChatRoom != null && !removedChatRoom.v2()) {
            Iterator<C2730t> it = listM0.iterator();
            while (it.hasNext()) {
                C2681f0.f(it.next().T2(removedChatRoom.getLastUpdatedAt()), null, 1, null);
            }
        }
        if (listM0.size() > 1) {
            InterfaceC1569i.a.a(C1560c.a, new OpenLinkChatsException("updateLastUpdateTimeInChats - openlink chats is too many"), null, 2, null);
        }
    }

    public final boolean k1() {
        return this.fetchStatus == b.ALL_FETCHED;
    }

    public void l(OpenLink openLink) {
        Intrinsics.j(openLink, "openLink");
        List<C2730t> listM0 = M0(openLink);
        List<C2730t> list = listM0;
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            long id = listM0.get(i2).getId();
            r1(id);
            arrayList.add(Long.valueOf(id));
        }
        C2635Z.Companion.x0(C2635Z.INSTANCE, arrayList, false, null, 4, null);
        if (arrayList.size() > 1) {
            InterfaceC1569i.a.a(C1560c.a, new OpenLinkChatsException("removeChatsIfNeed - openlink chats is too many"), null, 2, null);
        }
    }

    public final C2730t l0(long chatRoomId) {
        return f0(this, chatRoomId, true, false, 4, null);
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public final boolean getIsSortedChatRoomsForUIInitialized() {
        return this.isSortedChatRoomsForUIInitialized;
    }

    public final List<C2730t> m0(List<Long> userIds, C2730t exceptChatRoom) {
        Intrinsics.j(userIds, "userIds");
        ArrayList arrayList = new ArrayList();
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (!Intrinsics.e(c2730t, exceptChatRoom) && INSTANCE.e(c2730t, true) && c2730t.U0().h().containsAll(userIds)) {
                arrayList.add(c2730t);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new i(new h(new g())));
    }

    public final void m1(Runnable callback) {
        this.loading = wy0.b.b(N.a(d0.b()), (CoroutineContext) null, (O) null, new M(callback, null), 3, (Object) null);
    }

    public final List<C2730t> n0() throws ExecutionException, InterruptedException {
        Future<Boolean> future = this.loading;
        if (future != null) {
            future.get();
        }
        ArrayList arrayList = new ArrayList(this.allChatRooms.values());
        final Function1 function1 = new Function1() { // from class: hp.y0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2603J0.E((C2730t) obj));
            }
        };
        return new ArrayList(k.b(arrayList, new r() { // from class: hp.z0
            public final boolean apply(Object obj) {
                return C2603J0.F(function1, obj);
            }
        }));
    }

    public final void n1(com.kakao.talk.db.model.chatlog.c chatLog, long feedLogId, Ip.a feedType) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(feedType, "feedType");
        C2730t c2730tD0 = d0(chatLog.getChatRoomId());
        if (c2730tD0 == null) {
            return;
        }
        com.kakao.talk.db.model.chatlog.c cVarT0 = com.kakao.talk.db.model.chatlog.d.a.T0(chatLog.getChatRoomId());
        if (cVarT0 != null && cVarT0.getId() <= chatLog.getId()) {
            if (feedType == Ip.a.OPENLINK_DELETE_LINK || feedType == Ip.a.OPENLINK_REWRITE_FEED) {
                C2681f0.f(C2730t.A3(c2730tD0, feedLogId, App.I.a().getString(2132026603), Op.c.Feed, false, Op.b.i(chatLog.getScope()), 8, null), null, 1, null);
                return;
            }
            if (feedType == Ip.a.DELETE_TO_ALL || feedType == Ip.a.RICH_CONTENT) {
                C2681f0.f(C2730t.A3(c2730tD0, feedLogId, App.I.a().getString(chatLog.O() ? 2132026603 : 2132025797), Op.c.DeletedAll, false, Op.b.i(chatLog.getScope()), 8, null), null, 1, null);
                return;
            } else if (feedType == Ip.a.TIMECHAT_SAFE_BOT_BLIND) {
                C2681f0.f(c2730tD0.z3(feedLogId, App.I.a().getString(2132024881), Op.c.Feed, false, Op.b.i(chatLog.getScope())), null, 1, null);
                return;
            } else if (feedType == Ip.a.OPENLINK_BLIND) {
                C2681f0.f(C2730t.A3(c2730tD0, feedLogId, Ip.a.INSTANCE.l(chatLog) ? App.I.a().getString(2132022047) : App.I.a().getString(2132022019), Op.c.Feed, false, Op.b.i(chatLog.getScope()), 8, null), null, 1, null);
                return;
            }
        }
        C2681f0.f(c2730tD0.w3(cVarT0, true), null, 1, null);
    }

    public final List<Long> o0() {
        ArrayList arrayList = new ArrayList();
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (INSTANCE.k(c2730t)) {
                arrayList.add(Long.valueOf(c2730t.getId()));
            }
        }
        C2730t c2730t2 = this.memoChatRoom;
        if (c2730t2 != null) {
            Intrinsics.g(c2730t2);
            if (O3.k(c2730t2)) {
                C2730t c2730t3 = this.memoChatRoom;
                Intrinsics.g(c2730t3);
                arrayList.add(0, Long.valueOf(c2730t3.getId()));
            }
        }
        return arrayList;
    }

    public final void o1(long chatRoomId) {
        synchronized (this.preChatCache) {
        }
        if (this.allChatRooms.containsKey(Long.valueOf(chatRoomId))) {
            List<Long> list = this.softDeletedChatRoomList;
            Intrinsics.i(list, "softDeletedChatRoomList");
            synchronized (list) {
                try {
                    if (!this.softDeletedChatRoomList.contains(Long.valueOf(chatRoomId))) {
                        this.softDeletedChatRoomList.add(Long.valueOf(chatRoomId));
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C2730t c2730tRemove = this.allChatRooms.remove(Long.valueOf(chatRoomId));
        if (c2730tRemove != null) {
            List<C2730t> list2 = this.chatRoomsByOpenLinkIdForUI.get(Long.valueOf(c2730tRemove.getLinkId()));
            if (list2 != null) {
                list2.remove(c2730tRemove);
            }
            C2718p1.p(chatRoomId);
        }
        Tp.a.a.b(new C1938i(15, Long.valueOf(chatRoomId)));
    }

    public final List<Long> p0() {
        ArrayList arrayList = new ArrayList();
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (c2730t.H2()) {
                arrayList.add(Long.valueOf(c2730t.getId()));
            }
        }
        return arrayList;
    }

    public final void p1() {
        Collection<C2730t> collectionValues;
        synchronized (this.preChatCache) {
            collectionValues = this.preChatCache.snapshot().values();
            this.preChatCache.evictAll();
            Unit unit = Unit.a;
        }
        for (C2730t c2730t : collectionValues) {
            if (C2844b.p(c2730t.y1())) {
                q.y().p(c2730t);
            }
        }
    }

    public final List<C2730t> q0() {
        List<C2730t> list = this.sortedChatRoomsForUI;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (INSTANCE.l((C2730t) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toMutableList(arrayList);
    }

    public void q1(long chatId, long userId) {
        C2681f0 c2681f0N;
        C2730t c2730tD0 = d0(chatId);
        if (c2730tD0 == null || (c2681f0N = c2730tD0.T3(userId).n()) == null) {
            return;
        }
        C2681f0.f(c2681f0N, null, 1, null);
    }

    public final List<C2730t> r0() {
        ArrayList arrayList = new ArrayList();
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (INSTANCE.k(c2730t)) {
                arrayList.add(c2730t);
            }
        }
        C2730t c2730t2 = this.memoChatRoom;
        if (c2730t2 != null) {
            Intrinsics.g(c2730t2);
            if (O3.k(c2730t2)) {
                C2730t c2730t3 = this.memoChatRoom;
                Intrinsics.g(c2730t3);
                arrayList.add(0, c2730t3);
            }
        }
        return arrayList;
    }

    public final void r1(long id) {
        Object objRemove;
        synchronized (this.preChatCache) {
            objRemove = this.preChatCache.remove(Long.valueOf(id));
            Unit unit = Unit.a;
        }
        C2730t c2730t = (C2730t) objRemove;
        if (C2844b.p(c2730t != null ? c2730t.y1() : null)) {
            q.y().p(c2730t);
        }
    }

    public final List<C2730t> s0(boolean exceptOpenLink) {
        ArrayList arrayList = new ArrayList();
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (INSTANCE.e(c2730t, exceptOpenLink)) {
                arrayList.add(c2730t);
            }
        }
        return arrayList;
    }

    public final void s1(boolean z) {
        this.destroyed = z;
    }

    public final List<C2730t> t0(boolean exceptOpenLink) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (C2730t c2730t : this.sortedChatRoomsForUI) {
            if (INSTANCE.e(c2730t, exceptOpenLink) && (c2730t.y1() == EnumC2843a.NormalDirect || c2730t.y1() == EnumC2843a.NormalMulti)) {
                arrayList.add(c2730t);
                i2++;
            }
            if (i2 == 10) {
                break;
            }
        }
        return arrayList;
    }

    public final void t1() {
        z1();
        D1(A1());
    }

    public final List<C2730t> u0(final OpenLink openLink) {
        ArrayList arrayList = new ArrayList(this.allChatRooms.values());
        final Function1 function1 = new Function1() { // from class: hp.t0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2603J0.v0(openLink, (C2730t) obj));
            }
        };
        return new ArrayList(k.b(arrayList, new r() { // from class: hp.A0
            public final boolean apply(Object obj) {
                return C2603J0.w0(function1, obj);
            }
        }));
    }

    public final void u1(boolean messageUpdated, EnumC2619R0 chatRoomSortType) {
        Intrinsics.j(chatRoomSortType, "chatRoomSortType");
        this.sortExecutor.b(messageUpdated, chatRoomSortType, new Function1() { // from class: hp.H0
            public final Object invoke(Object obj) {
                return C2603J0.y1(this.C, (C2616P0) obj);
            }
        });
    }

    public final void v1(boolean messageUpdated, EnumC2843a chatRoomType) {
        Intrinsics.j(chatRoomType, "chatRoomType");
        u1(messageUpdated, EnumC2619R0.INSTANCE.a(chatRoomType));
    }

    public final List<C2730t> x0(long openLinkId) {
        List<C2730t> listB0 = b0(openLinkId);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            if (!O3.r((C2730t) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<C2730t> y0(OpenLink openLink) {
        Intrinsics.j(openLink, "openLink");
        List<C2730t> listB0 = b0(openLink.x());
        final Function1 function1 = new Function1() { // from class: hp.F0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2603J0.z0((C2730t) obj));
            }
        };
        return new ArrayList(k.b(listB0, new r() { // from class: hp.G0
            public final boolean apply(Object obj) {
                return C2603J0.A0(function1, obj);
            }
        }));
    }

    public final void z1() {
        ArrayList arrayList = new ArrayList(this.allChatRooms.values());
        Collections.sort(arrayList, ip.f.INSTANCE.b(HU.f.a.N()));
        M(arrayList);
        this.sortedChatRoomsForUI = arrayList;
        this.isSortedChatRoomsForUIInitialized = true;
    }
}
