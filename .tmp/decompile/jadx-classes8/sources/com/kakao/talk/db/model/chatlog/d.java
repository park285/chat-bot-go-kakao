package com.kakao.talk.db.model.chatlog;

import Au.F;
import android.content.res.Resources;
import android.database.SQLException;
import as.AbstractC1644k;
import as.MaxChatLogIdAndCount;
import com.kakao.talk.database.MasterDatabase;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.d;
import com.kakao.talk.drawer.model.DrawerKey;
import com.kakao.talk.drawer.repository.DrawerQuery;
import com.kakao.talk.drawer.warehouse.model.WarehouseKey;
import com.kakao.talk.drawer.warehouse.model.WarehouseQuery;
import cs.C1916c;
import cs.C1917d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import ry0.C0989d;
import ry0.C2804o0;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.d0;

/* JADX INFO: compiled from: ChatLogDaoHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\bT\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\t\u0010\bJ4\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0087\u0002¢\u0006\u0004\b\u001f\u0010 J5\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0016H\u0007¢\u0006\u0004\b%\u0010&Jk\u0010\u0004\u001a\u0002012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\b\b\u0002\u0010)\u001a\u00020\u00142\b\b\u0002\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020\u00162\b\b\u0002\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0004\u00102J'\u00107\u001a\u0002062\u0006\u00103\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u0002062\b\u00109\u001a\u0004\u0018\u00010\u00112\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b:\u0010;J_\u0010D\u001a\u00020\u00162\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102B\u0010C\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001b0\u0010¢\u0006\f\b>\u0012\b\b?\u0012\u0004\b\b(@\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u001b0\u0010¢\u0006\f\b>\u0012\b\b?\u0012\u0004\b\b(A\u0012\u0004\u0012\u00020B0=¢\u0006\u0004\bD\u0010EJ#\u0010G\u001a\u00020B2\u0006\u0010F\u001a\u00020\u001b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u0005¢\u0006\u0004\bG\u0010HJ%\u0010J\u001a\u00020B2\u0006\u0010F\u001a\u00020\u001b2\u000e\b\u0002\u0010I\u001a\b\u0012\u0004\u0012\u00020B0\u0005¢\u0006\u0004\bJ\u0010HJ\u0018\u0010K\u001a\u00020B2\u0006\u0010F\u001a\u00020\u001bH\u0086@¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020B2\u0006\u0010F\u001a\u00020\u001b¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\u00020B2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0010¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\u00020B2\u0006\u0010F\u001a\u00020\u001b¢\u0006\u0004\bT\u0010NJ\u0015\u0010U\u001a\u00020B2\u0006\u0010F\u001a\u00020\u001b¢\u0006\u0004\bU\u0010NJ\u0015\u0010V\u001a\u00020B2\u0006\u0010F\u001a\u00020\u001b¢\u0006\u0004\bV\u0010NJ#\u0010X\u001a\u00020B2\u0006\u0010F\u001a\u00020\u001b2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020B0\u0005¢\u0006\u0004\bX\u0010HJ1\u0010Y\u001a\u00020B2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\f\u0010W\u001a\b\u0012\u0004\u0012\u00020B0\u0005¢\u0006\u0004\bY\u0010ZJ&\u0010\\\u001a\u00020B2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0086@¢\u0006\u0004\b\\\u0010]J\u0015\u0010^\u001a\u00020B2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020B¢\u0006\u0004\b`\u0010\u0003J.\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0004\bb\u0010cJ.\u0010d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0004\bd\u0010cJ6\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0004\bf\u0010gJ6\u0010h\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\u0006\u0010a\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0004\bh\u0010gJ&\u0010j\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010i\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bj\u0010kJ.\u0010l\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\u0006\u0010i\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bl\u0010mJ#\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014¢\u0006\u0004\bn\u0010oJ&\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0004\bp\u0010qJ\u001a\u0010r\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\bt\u0010uJ\u001a\u0010v\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bv\u0010sJ\u001f\u0010w\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014¢\u0006\u0004\bw\u0010 J&\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u0014H\u0086@¢\u0006\u0004\by\u0010kJ.\u0010z\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bz\u0010mJ\u001a\u0010{\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b{\u0010sJ\u0017\u0010|\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b|\u0010uJ\"\u0010}\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b}\u0010kJ\u001f\u0010~\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014¢\u0006\u0004\b~\u0010 J1\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u007f\u001a\u00020\u00142\u0007\u0010\u0080\u0001\u001a\u00020\u0014H\u0086@¢\u0006\u0005\b\u0081\u0001\u0010mJ(\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0005\b\u0082\u0001\u0010qJ\u001a\u0010\u0083\u0001\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u0014H\u0086@¢\u0006\u0005\b\u0083\u0001\u0010sJ\u0018\u0010\u0084\u0001\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001d\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0005\b\u0086\u0001\u0010\u0013J$\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u00103\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014H\u0086@¢\u0006\u0005\b\u0087\u0001\u0010kJ,\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0086@¢\u0006\u0005\b\u0088\u0001\u0010mJ-\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J \u0010\u008c\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J(\u0010\u008e\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J \u0010\u0090\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J$\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0086@¢\u0006\u0005\b\u0092\u0001\u0010kJ$\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0086@¢\u0006\u0005\b\u0093\u0001\u0010kJ6\u0010\u0098\u0001\u001a\u00030\u0097\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0007\u0010\u0094\u0001\u001a\u00020\u00142\u0007\u0010\u0095\u0001\u001a\u00020\u00142\u0007\u0010\u0096\u0001\u001a\u00020\u0016H\u0086@¢\u0006\u0005\b\u0098\u0001\u0010gJ!\u0010\u009a\u0001\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0007\u0010\u0099\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J \u0010\u009c\u0001\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0006\b\u009c\u0001\u0010\u009b\u0001J*\u0010\u009f\u0001\u001a\u00020\u00162\u0006\u00103\u001a\u00020\u00142\u0007\u0010\u009d\u0001\u001a\u00020\u00142\u0007\u0010\u009e\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J3\u0010¤\u0001\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0007\u0010¡\u0001\u001a\u00020\u00142\u0007\u0010¢\u0001\u001a\u00020\u00142\u0007\u0010£\u0001\u001a\u00020\u0014¢\u0006\u0006\b¤\u0001\u0010¥\u0001J?\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2\u0007\u0010¦\u0001\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016¢\u0006\u0006\b§\u0001\u0010¨\u0001J0\u0010©\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0005\b©\u0001\u0010cJh\u0010°\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\r\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u0010)\u001a\u00020\u00142\u0007\u0010¬\u0001\u001a\u00020\u00142\u0007\u0010\u00ad\u0001\u001a\u00020\u00142\u0007\u0010®\u0001\u001a\u00020\u00162\u0007\u0010¯\u0001\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J(\u0010´\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010³\u0001\u001a\u00030²\u0001¢\u0006\u0006\b´\u0001\u0010µ\u0001J)\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0007\u0010\u000f\u001a\u00030¶\u00012\b\u0010³\u0001\u001a\u00030·\u0001¢\u0006\u0006\b¸\u0001\u0010¹\u0001J7\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\r\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\r\u0010«\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0010H\u0086@¢\u0006\u0006\bº\u0001\u0010»\u0001J6\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\r\u0010ª\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0086@¢\u0006\u0006\b¼\u0001\u0010»\u0001J.\u0010¿\u0001\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0007\u0010½\u0001\u001a\u00020\u00142\u0007\u0010¾\u0001\u001a\u00020\u0014H\u0086@¢\u0006\u0005\b¿\u0001\u0010mJ0\u0010À\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0006\u00103\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0005\bÀ\u0001\u0010cJ=\u0010Ä\u0001\u001a\t\u0012\u0005\u0012\u00030Ã\u00010\u00102\u0006\u00103\u001a\u00020\u00142\u001a\u0010Â\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140Á\u00010\u0010H\u0086@¢\u0006\u0005\bÄ\u0001\u0010]JF\u0010Å\u0001\u001a\t\u0012\u0005\u0012\u00030Ã\u00010\u00102\u0006\u00103\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\u001a\u0010Â\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140Á\u00010\u0010H\u0086@¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J1\u0010Ç\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00102\u0007\u0010½\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0016H\u0086@¢\u0006\u0005\bÇ\u0001\u0010cJ \u0010È\u0001\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014¢\u0006\u0006\bÈ\u0001\u0010\u008d\u0001J\"\u0010É\u0001\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014H\u0086@¢\u0006\u0005\bÉ\u0001\u0010kJ6\u0010Ì\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140Ë\u00012\u0006\u00103\u001a\u00020\u00142\r\u0010Ê\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0086@¢\u0006\u0005\bÌ\u0001\u0010]J%\u0010Ï\u0001\u001a\t\u0012\u0005\u0012\u00030Î\u00010\u00102\r\u0010Í\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\u0005\bÏ\u0001\u0010SJ#\u0010Ð\u0001\u001a\u0005\u0018\u00010Î\u00012\u0006\u00103\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0014¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001R\u0018\u0010Õ\u0001\u001a\u00030Ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001¨\u0006Ö\u0001"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/d;", "", "<init>", "()V", "T", "Lkotlin/Function0;", "block", "P1", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Q1", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "l2", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;", "query", "", "", "C1", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;)Ljava/util/List;", "", "chatRoomId", "", "u0", "(J)I", "start", "chatLogLimit", "Lcom/kakao/talk/db/model/chatlog/c;", "h0", "(JJI)Ljava/util/List;", "logId", "Z", "(JJ)Lcom/kakao/talk/db/model/chatlog/c;", "chatLogId", "LOp/c;", "type", "limit", "j1", "(JJLOp/c;I)Ljava/util/List;", "chatIds", "types", "userId", "idKey", "orderDir", "", "isNext", "dateStart", "dateEnd", "limitSize", "Lz5/j;", "(Ljava/util/List;Ljava/util/List;JJLjava/lang/String;ZIII)Lz5/j;", "chatId", "Lorg/json/JSONObject;", "updateJSONObject", "Lhs/o0;", "G1", "(JJLorg/json/JSONObject;)Lhs/o0;", "vFromDb", "H1", "(Ljava/lang/String;Lorg/json/JSONObject;)Lhs/o0;", "chatLogList", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "failedList", "successList", "", "onInsert", "U", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;)I", "chatLog", "D1", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/jvm/functions/Function0;)V", "onUpdate", "T1", "b2", "(Lcom/kakao/talk/db/model/chatlog/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c2", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "chatLogs", "d2", "(Ljava/util/List;)V", "h2", "(Ljava/util/List;)Ljava/util/List;", "k2", "Y1", "a2", "onRemove", "I1", "L1", "(JLjava/util/List;Lkotlin/jvm/functions/Function0;)V", "chatLogIdList", "O1", "(JLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "X", "(J)V", "R1", "startChatLogId", "f0", "(JJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c0", "threadId", "g0", "(JJJILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d0", "findChatLogId", "h1", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i1", "(JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f1", "(JJ)Ljava/util/List;", "r1", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L0", "(J)Lcom/kakao/talk/db/model/chatlog/c;", "K0", "N0", "lastSeenLogId", "e0", "b0", "S0", "T0", "V0", "W0", "startId", "endId", "o1", "s1", "j0", "o0", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;)I", "C0", "P0", "Q0", "logIdList", "Y0", "(JLjava/util/List;)Ljava/util/List;", "G0", "(JJ)J", "I0", "(JJJ)J", "d1", "(JI)J", "a1", "R0", "cur", "max", "reqChkLostLimit", "Las/c0;", "c1", "clientMsgId", "s0", "(JJ)I", "A1", "oldReadLogId", "newReadLogId", "p1", "(JJJ)I", "from", "to", "ignoreId", "q0", "(JJJJ)I", "since", "l1", "(JJLOp/c;II)Ljava/util/List;", "n1", "chatRoomIdList", "typeList", "prevChatLogId", "nextChatLogId", "searchStart", "searchEnd", "v1", "(Ljava/util/List;Ljava/util/List;JJJIII)Ljava/util/List;", "Lcom/kakao/talk/drawer/repository/DrawerQuery$a;", "params", "t1", "(Lcom/kakao/talk/drawer/repository/DrawerQuery$DrawerLocalQuery;Lcom/kakao/talk/drawer/repository/DrawerQuery$a;)Ljava/util/List;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery;", "Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery$b;", "u1", "(Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery;Lcom/kakao/talk/drawer/warehouse/model/WarehouseQuery$b;)Ljava/util/List;", "n0", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l0", "lastReadLogId", "lastLogId", "F0", "m0", "Lkotlin/Pair;", "timeStamps", "Las/w;", "A0", "B0", "(JJLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z1", "x0", "w0", "threadIds", "", "z0", "exceptedChatIdList", "Lcs/c;", "b1", "k0", "(JJ)Lcs/c;", "Las/k;", "b", "Las/k;", "chatLogDao", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AbstractC1644k chatLogDao = MasterDatabase.INSTANCE.c().P();
    public static final int c = 8;

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {1069, 1088}, m = "getUnreadChatLog")
    public static final class A extends ContinuationImpl {
        public long C;
        public int D;
        public /* synthetic */ Object E;
        public int G;

        public A(Continuation<? super A> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return d.this.z1(0L, 0L, 0, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper$updateEncryptedDataWithCoroutineIfValid$1", f = "ChatLogDaoHelper.kt", l = {}, m = "invokeSuspend")
    public static final class B extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ c E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(c cVar, Continuation<? super B> continuation) {
            super(2, continuation);
            this.E = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            B b = new B(this.E, continuation);
            b.D = obj;
            return b;
        }

        public final Object invokeSuspend(Object obj) {
            Object objB;
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            c cVar = this.E;
            try {
                Result.Companion companion = Result.D;
                d.a.Y1(cVar);
                objB = Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Result.e(objB);
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper$updateV$2", f = "ChatLogDaoHelper.kt", l = {110}, m = "invokeSuspend")
    public static final class C extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        public int C;
        public final /* synthetic */ c D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(c cVar, Continuation<? super C> continuation) {
            super(1, continuation);
            this.D = cVar;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            Pair pairA = TuplesKt.a(Boxing.e(this.D.getChatRoomId()), Boxing.e(this.D.getId()));
            long jLongValue = ((Number) pairA.c()).longValue();
            long jLongValue2 = ((Number) pairA.d()).longValue();
            C2804o0 c2804o0G1 = d.a.G1(jLongValue, jLongValue2, this.D.v.k());
            AbstractC1644k abstractC1644k = d.chatLogDao;
            String string = c2804o0G1.toString();
            this.C = 1;
            Object objO1 = abstractC1644k.O1(jLongValue, jLongValue2, string, this);
            return objO1 == objF ? objF : objO1;
        }

        public final Object invoke(Continuation<? super Integer> continuation) {
            return create(continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper$updateVWithCoroutine$1", f = "ChatLogDaoHelper.kt", l = {164}, m = "invokeSuspend")
    public static final class D extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ c E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(c cVar, Continuation<? super D> continuation) {
            super(2, continuation);
            this.E = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            D d = new D(this.E, continuation);
            d.D = obj;
            return d;
        }

        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objF = rx0.a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    c cVar = this.E;
                    Result.Companion companion = Result.D;
                    d dVar = d.a;
                    this.C = 1;
                    if (dVar.b2(cVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                objB = Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Result.e(objB);
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.d$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {442}, m = "getByAfterLastSeenLogIdInThread")
    public static final class C1901a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C1901a(Continuation<? super C1901a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.b0(0L, 0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.d$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {276}, m = "getByChatIdAfterInChatRoom")
    public static final class C1902b extends ContinuationImpl {
        public long C;
        public long D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public C1902b(Continuation<? super C1902b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return d.this.c0(0L, 0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.d$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {324}, m = "getByChatIdAfterInThread")
    public static final class C1903c extends ContinuationImpl {
        public long C;
        public long D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public C1903c(Continuation<? super C1903c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return d.this.d0(0L, 0L, 0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {389, 408, 417}, m = "getByChatIdAfterLastSeenLogIdInChatRoom")
    public static final class C0307d extends ContinuationImpl {
        public long C;
        public long D;
        public Object E;
        public Object F;
        public Object G;
        public /* synthetic */ Object H;
        public int J;

        public C0307d(Continuation<? super C0307d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return d.this.e0(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {254}, m = "getByChatIdBeforeInChatRoom")
    public static final class e extends ContinuationImpl {
        public long C;
        public long D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return d.this.f0(0L, 0L, 0, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {300}, m = "getByChatIdBeforeInThread")
    public static final class f extends ContinuationImpl {
        public long C;
        public long D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return d.this.g0(0L, 0L, 0L, 0, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {928}, m = "getChatLogs")
    public static final class g extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.l0(null, null, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {947}, m = "getChatLogsAfterLogId")
    public static final class h extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.m0(0L, 0L, 0, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {1137}, m = "getCountsInThreads")
    public static final class i extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.z0(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {994}, m = "getDatesWithChatLogInChatRoom")
    public static final class j extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.A0(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {1030}, m = "getDatesWithChatLogInThread")
    public static final class k extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.B0(0L, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {366}, m = "getFirst")
    public static final class l extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.E0(0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {937}, m = "getFirstChatLogByOthersAfterLastReadLogId")
    public static final class m extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public m(Continuation<? super m> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.F0(0L, 0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {376}, m = "getFirstInChatRoom")
    public static final class n extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public n(Continuation<? super n> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.K0(0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {626}, m = "getInChatRoom")
    public static final class o extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public o(Continuation<? super o> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.P0(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {631}, m = "getInThread")
    public static final class p extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public p(Continuation<? super p> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.Q0(0L, 0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {667}, m = "getIncludeDeleted")
    public static final class q extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public q(Continuation<? super q> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.R0(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {456, 462}, m = "getLastInChatRoom")
    public static final class r extends ContinuationImpl {
        public long C;
        public /* synthetic */ Object D;
        public int F;

        public r(Continuation<? super r> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return d.this.S0(0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {482, 488}, m = "getLastInThread")
    public static final class s extends ContinuationImpl {
        public long C;
        public long D;
        public /* synthetic */ Object E;
        public int G;

        public s(Continuation<? super s> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return d.this.V0(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {662}, m = "getMoreThanOne")
    public static final class t extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public t(Continuation<? super t> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.a1(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {338}, m = "getPartiallyInChatRoom")
    public static final class u extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public u(Continuation<? super u> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.h1(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {343}, m = "getPartiallyInThread")
    public static final class v extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public v(Continuation<? super v> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.i1(0L, 0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {749}, m = "getPreviousIncludeDeleted")
    public static final class w extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public w(Continuation<? super w> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.n1(0L, 0L, 0, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {517}, m = "getPreviousLostIds")
    public static final class x extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public x(Continuation<? super x> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.o1(0L, 0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {361}, m = "getRecentInChatRoom")
    public static final class y extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public y(Continuation<? super y> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.r1(0L, 0, this);
        }
    }

    /* JADX INFO: compiled from: ChatLogDaoHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLogDaoHelper", f = "ChatLogDaoHelper.kt", l = {527}, m = "getRecentMediaChatLogs")
    public static final class z extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public z(Continuation<? super z> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.s1(0L, 0, this);
        }
    }

    public static final int B1(long j2, long j3) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(Integer.valueOf(chatLogDao.r1(j2, j3, C0989d.a(Kp.b.a).getUserId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = -1;
        }
        return ((Number) objB).intValue();
    }

    public static final List D0(z5.a aVar) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(C1917d.d(chatLogDao.u0(aVar)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.g(objB)) {
            objB = listEmptyList;
        }
        return (List) objB;
    }

    public static final long E1(c cVar, final Function0 function0) {
        return chatLogDao.D1(cVar, new Function1() { // from class: hs.K
            public final Object invoke(Object obj) {
                return d.F1(function0, ((Long) obj).longValue());
            }
        });
    }

    public static final Unit F1(Function0 function0, long j2) {
        function0.invoke();
        return Unit.a;
    }

    public static final long H0(long j2, long j3) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(chatLogDao.B0(j2, j3));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = null;
        }
        Long l2 = (Long) objB;
        if (l2 != null) {
            return l2.longValue();
        }
        return -1L;
    }

    public static final long J0(long j2, long j3, long j4) {
        Long lC0 = chatLogDao.C0(j2, j3, j4);
        if (lC0 != null) {
            return lC0.longValue();
        }
        return -1L;
    }

    public static final int J1(c cVar, final Function0 function0) {
        return chatLogDao.K1(cVar, System.currentTimeMillis(), new Function1() { // from class: hs.A
            public final Object invoke(Object obj) {
                return d.K1(function0, ((Integer) obj).intValue());
            }
        });
    }

    public static final Unit K1(Function0 function0, int i2) {
        function0.invoke();
        return Unit.a;
    }

    public static final c M0(long j2) {
        C1916c c1916cE0 = chatLogDao.E0(j2);
        if (c1916cE0 != null) {
            return C1917d.b(c1916cE0);
        }
        return null;
    }

    public static final int M1(long j2, List list, final Function0 function0) {
        return chatLogDao.J1(j2, list, System.currentTimeMillis(), new Function1() { // from class: hs.I
            public final Object invoke(Object obj) {
                return d.N1(function0, ((Integer) obj).intValue());
            }
        });
    }

    public static final Unit N1(Function0 function0, int i2) {
        function0.invoke();
        return Unit.a;
    }

    public static final c O0(long j2, long j3) {
        C1916c c1916cA0 = chatLogDao.A0(j2, j3);
        if (c1916cA0 != null) {
            return C1917d.b(c1916cA0);
        }
        return null;
    }

    public static final Unit S1() {
        AbstractC1644k.h(chatLogDao, null, 1, null);
        return Unit.a;
    }

    public static final c U0(long j2) {
        AbstractC1644k abstractC1644k = chatLogDao;
        C1916c c1916cT0 = abstractC1644k.T0(j2);
        c cVarB = c1916cT0 != null ? C1917d.b(c1916cT0) : null;
        c.Companion companion = c.INSTANCE;
        if (companion.p(cVarB) || companion.g(cVarB) || companion.m(cVarB) || IK.m.c.g(cVarB)) {
            return cVarB;
        }
        C1916c c1916cP0 = abstractC1644k.P0(j2, Op.c.Feed.getValue());
        if (c1916cP0 != null) {
            return C1917d.b(c1916cP0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void U1(d dVar, c cVar, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = new Function0() { // from class: hs.s
                public final Object invoke() {
                    return d.X1();
                }
            };
        }
        dVar.T1(cVar, function0);
    }

    public static final long[] V(final List list, final Function2 function2) {
        return chatLogDao.y1(list, new Function1() { // from class: hs.L
            public final Object invoke(Object obj) {
                return d.W(list, function2, (long[]) obj);
            }
        });
    }

    public static final int V1(c cVar, final Function0 function0) {
        return chatLogDao.Q1(cVar, new Function1() { // from class: hs.F
            public final Object invoke(Object obj) {
                return d.W1(function0, ((Integer) obj).intValue());
            }
        });
    }

    public static final Unit W(List list, Function2 function2, long[] jArr) {
        Intrinsics.j(jArr, "it");
        List listZip = CollectionsKt.zip(list, ArraysKt___ArraysKt.S1(jArr));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listZip) {
            if (((Number) ((Pair) obj).d()).longValue() == -1) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list2 = (List) pair.c();
        List list3 = (List) pair.d();
        List list4 = list2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            arrayList3.add((c) ((Pair) it.next()).g());
        }
        List list5 = list3;
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        Iterator it2 = list5.iterator();
        while (it2.hasNext()) {
            arrayList4.add((c) ((Pair) it2.next()).g());
        }
        function2.invoke(arrayList3, arrayList4);
        return Unit.a;
    }

    public static final Unit W1(Function0 function0, int i2) {
        function0.invoke();
        return Unit.a;
    }

    public static final c X0(long j2, long j3) {
        AbstractC1644k abstractC1644k = chatLogDao;
        C1916c c1916cN0 = abstractC1644k.N0(j2, j3);
        c cVarB = c1916cN0 != null ? C1917d.b(c1916cN0) : null;
        c.Companion companion = c.INSTANCE;
        if (companion.p(cVarB) || companion.g(cVarB) || companion.m(cVarB) || IK.m.c.g(cVarB)) {
            return cVarB;
        }
        C1916c c1916cQ0 = abstractC1644k.Q0(j2, j3, Op.c.Feed.getValue());
        if (c1916cQ0 != null) {
            return C1917d.b(c1916cQ0);
        }
        return null;
    }

    public static final Unit X1() {
        return Unit.a;
    }

    public static final Unit Y(long j2) {
        AbstractC1644k.m(chatLogDao, j2, null, 2, null);
        return Unit.a;
    }

    @JvmStatic
    public static final c Z(final long chatRoomId, final long logId) throws Exception {
        return (c) a.P1(new Function0() { // from class: hs.f
            public final Object invoke() {
                return d.a0(chatRoomId, logId);
            }
        });
    }

    public static final List Z0(long j2, List list) {
        return C1917d.d(chatLogDao.U0(j2, list));
    }

    public static final Object Z1(c cVar) {
        AbstractC1644k abstractC1644k = chatLogDao;
        C1916c c1916cP = abstractC1644k.p(cVar.getChatRoomId(), cVar.getId());
        c cVarB = c1916cP != null ? C1917d.b(c1916cP) : null;
        if (cVarB == null || !c.INSTANCE.M(cVar, cVarB)) {
            cVar.getId();
            return Unit.a;
        }
        cVarB.v.M(cVar.v.k());
        Unit unit = Unit.a;
        cVar.v.B0(cVarB.v.toString());
        C1916c c1916cC = C1917d.c(cVar);
        return Integer.valueOf(abstractC1644k.N1(cVar.getChatRoomId(), cVar.getId(), c1916cC.getMessage(), c1916cC.getSupplement(), c1916cC.getAttachment(), c1916cC.getV()));
    }

    public static final c a0(long j2, long j3) {
        C1916c c1916cP = chatLogDao.p(j2, j3);
        if (c1916cP != null) {
            return C1917d.b(c1916cP);
        }
        return null;
    }

    public static final long e1(long j2, int i2) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(chatLogDao.a1(j2, i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = null;
        }
        Long l2 = (Long) objB;
        if (l2 != null) {
            return l2.longValue();
        }
        return -1L;
    }

    public static final int e2(c cVar) {
        Pair pairA = TuplesKt.a(Long.valueOf(cVar.getChatRoomId()), Long.valueOf(cVar.getId()));
        long jLongValue = ((Number) pairA.c()).longValue();
        long jLongValue2 = ((Number) pairA.d()).longValue();
        return chatLogDao.P1(jLongValue, jLongValue2, a.G1(jLongValue, jLongValue2, cVar.v.k()).toString());
    }

    public static final int f2(List list) {
        return chatLogDao.L1(list, new Function3() { // from class: hs.O
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return d.g2(((Long) obj).longValue(), ((Long) obj2).longValue(), (c) obj3);
            }
        });
    }

    public static final List g1(long j2, long j3) {
        return C1917d.d(chatLogDao.b1(j2, j3, 30));
    }

    public static final C2804o0 g2(long j2, long j3, c cVar) {
        Intrinsics.j(cVar, "chatLog");
        return a.G1(j2, j3, cVar.v.k());
    }

    @JvmStatic
    public static final List<c> h0(final long chatRoomId, final long start, final int chatLogLimit) {
        return (List) a.P1(new Function0() { // from class: hs.r
            public final Object invoke() {
                return d.i0(chatRoomId, start, chatLogLimit);
            }
        });
    }

    public static final List i0(long j2, long j3, int i2) {
        return C1917d.d(chatLogDao.A(j2, j3, i2));
    }

    public static final List i2(List list) {
        c cVarB;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            C1916c c1916cP = chatLogDao.p(cVar.getChatRoomId(), cVar.getId());
            Pair pairA = null;
            if (c1916cP != null && (cVarB = C1917d.b(c1916cP)) != null) {
                if (!c.INSTANCE.M(cVar, cVarB)) {
                    cVarB = null;
                }
                if (cVarB != null) {
                    pairA = TuplesKt.a(cVar, cVarB);
                }
            }
            if (pairA != null) {
                arrayList.add(pairA);
            }
        }
        final Map mapX = kotlin.collections.w.x(arrayList);
        List<? extends c> list2 = CollectionsKt.toList(mapX.keySet());
        if (!list2.isEmpty()) {
            chatLogDao.L1(list2, new Function3() { // from class: hs.v
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d.j2(mapX, ((Long) obj).longValue(), ((Long) obj2).longValue(), (c) obj3);
                }
            });
        }
        return list2;
    }

    @JvmStatic
    public static final List<c> j1(final long chatRoomId, final long chatLogId, final Op.c type, final int limit) throws Exception {
        Intrinsics.j(type, "type");
        return (List) a.P1(new Function0() { // from class: hs.H
            public final Object invoke() {
                return d.k1(chatRoomId, chatLogId, type, limit);
            }
        });
    }

    public static final C2804o0 j2(Map map, long j2, long j3, c cVar) {
        C2804o0 c2804o0;
        Intrinsics.j(cVar, "chatLog");
        d dVar = a;
        c cVar2 = (c) map.get(cVar);
        return dVar.H1((cVar2 == null || (c2804o0 = cVar2.v) == null) ? null : c2804o0.toString(), cVar.v.k());
    }

    public static final List k1(long j2, long j3, Op.c cVar, int i2) {
        return C1917d.d(chatLogDao.d1(j2, j3, cVar.getValue(), i2));
    }

    public static final List m1(long j2, long j3, Op.c cVar, int i2, int i3) {
        return C1917d.d(chatLogDao.e1(j2, j3, cVar.getValue(), i2, i3));
    }

    public static final int p0(z5.a aVar) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(Integer.valueOf(chatLogDao.m0(aVar)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = 0;
        }
        return ((Number) objB).intValue();
    }

    public static final int q1(long j2, long j3, long j4) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(Integer.valueOf(chatLogDao.i1(j2, j3, j4, C0989d.a(Kp.b.a).getUserId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = -1;
        }
        return ((Number) objB).intValue();
    }

    public static final int r0(long j2, long j3, long j4, long j5) {
        return chatLogDao.j0(j2, j3, j4, j5);
    }

    public static final int t0(long j2, long j3) {
        return chatLogDao.l0(j2, j3);
    }

    @JvmStatic
    public static final int u0(final long chatRoomId) throws Exception {
        return ((Number) a.P1(new Function0() { // from class: hs.V
            public final Object invoke() {
                return Integer.valueOf(d.v0(chatRoomId));
            }
        })).intValue();
    }

    public static final int v0(long j2) {
        return chatLogDao.n0(j2);
    }

    public static final List w1(long j2, long j3, List list, List list2, long j4, int i2, int i3, int i4) {
        long j5 = j2 != -1 ? j2 : j3 != -1 ? j3 : -1L;
        boolean z2 = j2 != -1 || j5 == -1;
        d dVar = a;
        List list3 = list2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Op.c) it.next()).getValue()));
        }
        List<C1916c> listL1 = chatLogDao.l1(dVar.T(list, arrayList, j4, j5, "DESC", z2, i2, i3, i4));
        if (!z2) {
            listL1 = kotlin.collections.m.asReversed(listL1);
        }
        return C1917d.d(listL1);
    }

    public static final List x1(DrawerQuery.LoadParams loadParams, DrawerQuery.DrawerLocalQuery drawerLocalQuery) {
        DrawerKey key = loadParams.getKey();
        long sortKey = key != null ? key.getSortKey() : 9223372036854775806L;
        d dVar = a;
        List<Long> listK = drawerLocalQuery.k();
        List<Op.c> messageTypes = drawerLocalQuery.getDrawerType().getMessageTypes();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(messageTypes, 10));
        Iterator<T> it = messageTypes.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Op.c) it.next()).getValue()));
        }
        List<C1916c> listL1 = chatLogDao.l1(dVar.T(listK, arrayList, drawerLocalQuery.getUserId(), sortKey, drawerLocalQuery.getOrder().name(), loadParams.getIsNext(), -1, drawerLocalQuery.getDate(), loadParams.getSize()));
        if (!loadParams.getIsNext()) {
            listL1 = kotlin.collections.m.asReversed(listL1);
        }
        return C1917d.d(listL1);
    }

    public static final long y0(long j2, long j3) {
        return chatLogDao.p0(j2, j3);
    }

    public static final List y1(WarehouseQuery.LoadParams loadParams, WarehouseQuery warehouseQuery) {
        WarehouseKey key = loadParams.getKey();
        long sortKey = key != null ? key.getSortKey() : 9223372036854775806L;
        d dVar = a;
        List<Long> listListOf = kotlin.collections.i.listOf(Long.valueOf(warehouseQuery.getChatId()));
        List<Op.c> listA = warehouseQuery.getDataSourceType().a();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Op.c) it.next()).getValue()));
        }
        List<C1916c> listL1 = chatLogDao.l1(dVar.T(listListOf, arrayList, -1L, sortKey, warehouseQuery.getDirection().name(), loadParams.getIsNext(), -1, -1, loadParams.getSize()));
        if (!loadParams.getIsNext()) {
            listL1 = kotlin.collections.m.asReversed(listL1);
        }
        return C1917d.d(listL1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A0(long r12, java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>> r14, kotlin.coroutines.Continuation<? super java.util.List<as.DateRange>> r15) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.A0(long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int A1(final long chatId, final long logId) {
        return ((Number) P1(new Function0() { // from class: hs.g
            public final Object invoke() {
                return Integer.valueOf(d.B1(chatId, logId));
            }
        })).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(long r13, long r15, java.util.List<kotlin.Pair<java.lang.Long, java.lang.Long>> r17, kotlin.coroutines.Continuation<? super java.util.List<as.DateRange>> r18) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.B0(long, long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<c> C0(DrawerQuery.DrawerLocalQuery query) {
        Intrinsics.j(query, "query");
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM chat_logs");
        List<String> listC1 = C1(query);
        if (!listC1.isEmpty()) {
            sb.append(" WHERE ");
            sb.append(CollectionsKt.joinToString$default(listC1, " AND ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        final z5.a aVar = new z5.a(string);
        return (List) P1(new Function0() { // from class: hs.M
            public final Object invoke() {
                return d.D0(aVar);
            }
        });
    }

    public final List<String> C1(DrawerQuery.DrawerLocalQuery query) {
        ArrayList arrayList = new ArrayList();
        List<Long> listK = query.k();
        if (!listK.isEmpty()) {
            arrayList.add("chat_id IN (" + CollectionsKt.joinToString$default(listK, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ")");
        }
        List<Op.c> messageTypes = query.getDrawerType().getMessageTypes();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(messageTypes, 10));
        Iterator<T> it = messageTypes.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((Op.c) it.next()).getValue()));
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add("type IN (" + CollectionsKt.joinToString$default(arrayList2, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ")");
        }
        arrayList.add("deleted_at = 0");
        if (query.getUserId() != -1) {
            arrayList.add("user_id = " + query.getUserId());
        }
        if (query.getDate() != -1) {
            arrayList.add("created_at <= " + query.getDate());
        }
        return arrayList;
    }

    public final void D1(final c chatLog, final Function0<Unit> onInsert) throws SQLException {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(onInsert, "onInsert");
        Q1(new Function0() { // from class: hs.y
            public final Object invoke() {
                return Long.valueOf(d.E1(chatLog, onInsert));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object E0(long r5, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r7) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.kakao.talk.db.model.chatlog.d.l
            if (r0 == 0) goto L13
            r0 = r7
            com.kakao.talk.db.model.chatlog.d$l r0 = (com.kakao.talk.db.model.chatlog.d.l) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.db.model.chatlog.d$l r0 = new com.kakao.talk.db.model.chatlog.d$l
            r0.<init>(r7)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r7 = rx0.a.f()
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.b(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r0.E = r2
            java.lang.Object r4 = r4.v0(r5, r0)
            if (r4 != r7) goto L3f
            return r7
        L3f:
            cs.c r4 = (cs.C1916c) r4
            if (r4 == 0) goto L48
            com.kakao.talk.db.model.chatlog.c r4 = cs.C1917d.b(r4)
            return r4
        L48:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.E0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F0(long r14, long r16, long r18, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r20) throws java.lang.Exception {
        /*
            r13 = this;
            r0 = r20
            boolean r1 = r0 instanceof com.kakao.talk.db.model.chatlog.d.m
            if (r1 == 0) goto L16
            r1 = r0
            com.kakao.talk.db.model.chatlog.d$m r1 = (com.kakao.talk.db.model.chatlog.d.m) r1
            int r2 = r1.E
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.E = r2
        L14:
            r12 = r1
            goto L1c
        L16:
            com.kakao.talk.db.model.chatlog.d$m r1 = new com.kakao.talk.db.model.chatlog.d$m
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r13 = r12.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r12.E
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.b(r13)
            goto L6f
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            kotlin.ResultKt.b(r13)
            as.k r13 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            Op.c r1 = Op.c.Feed
            int r1 = r1.getValue()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r1)
            Op.c r3 = Op.c.TimeLine
            int r3 = r3.getValue()
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r3}
            java.util.List r9 = kotlin.collections.CollectionsKt.listOf(r1)
            Kp.b r1 = Kp.b.a
            Rq.b r1 = ry0.C0989d.a(r1)
            long r10 = r1.getUserId()
            r12.E = r2
            r2 = r13
            r3 = r14
            r5 = r16
            r7 = r18
            java.lang.Object r13 = r2.w0(r3, r5, r7, r9, r10, r12)
            if (r13 != r0) goto L6f
            return r0
        L6f:
            cs.c r13 = (cs.C1916c) r13
            if (r13 == 0) goto L78
            com.kakao.talk.db.model.chatlog.c r13 = cs.C1917d.b(r13)
            return r13
        L78:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.F0(long, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long G0(final long chatRoomId, final long logId) {
        return ((Number) P1(new Function0() { // from class: hs.w
            public final Object invoke() {
                return Long.valueOf(d.H0(chatRoomId, logId));
            }
        })).longValue();
    }

    public final C2804o0 G1(long chatId, long chatLogId, JSONObject updateJSONObject) {
        return H1(chatLogDao.s1(chatId, chatLogId), updateJSONObject);
    }

    public final C2804o0 H1(String vFromDb, JSONObject updateJSONObject) {
        C2804o0 c2804o0 = new C2804o0();
        c2804o0.B0(vFromDb);
        c2804o0.M(updateJSONObject);
        return c2804o0;
    }

    public final long I0(final long chatRoomId, final long threadId, final long logId) {
        return ((Number) P1(new Function0() { // from class: hs.z
            public final Object invoke() {
                return Long.valueOf(d.J0(chatRoomId, threadId, logId));
            }
        })).longValue();
    }

    public final void I1(final c chatLog, final Function0<Unit> onRemove) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(onRemove, "onRemove");
        Q1(new Function0() { // from class: hs.T
            public final Object invoke() {
                return Integer.valueOf(d.J1(chatLog, onRemove));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K0(long r5, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r7) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.kakao.talk.db.model.chatlog.d.n
            if (r0 == 0) goto L13
            r0 = r7
            com.kakao.talk.db.model.chatlog.d$n r0 = (com.kakao.talk.db.model.chatlog.d.n) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.db.model.chatlog.d$n r0 = new com.kakao.talk.db.model.chatlog.d$n
            r0.<init>(r7)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r7 = rx0.a.f()
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.b(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r0.E = r2
            java.lang.Object r4 = r4.D0(r5, r0)
            if (r4 != r7) goto L3f
            return r7
        L3f:
            cs.c r4 = (cs.C1916c) r4
            if (r4 == 0) goto L48
            com.kakao.talk.db.model.chatlog.c r4 = cs.C1917d.b(r4)
            return r4
        L48:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.K0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final c L0(final long chatRoomId) throws Exception {
        return (c) P1(new Function0() { // from class: hs.U
            public final Object invoke() {
                return d.M0(chatRoomId);
            }
        });
    }

    public final void L1(final long chatRoomId, final List<? extends c> chatLogs, final Function0<Unit> onRemove) {
        Intrinsics.j(chatLogs, "chatLogs");
        Intrinsics.j(onRemove, "onRemove");
        Q1(new Function0() { // from class: hs.x
            public final Object invoke() {
                return Integer.valueOf(d.M1(chatRoomId, chatLogs, onRemove));
            }
        });
    }

    public final c N0(final long chatRoomId, final long threadId) throws Exception {
        return (c) P1(new Function0() { // from class: hs.k
            public final Object invoke() {
                return d.O0(chatRoomId, threadId);
            }
        });
    }

    public final Object O1(long j2, List<Long> list, Continuation<? super Unit> continuation) {
        Object objO = chatLogDao.o(j2, list, continuation);
        return objO == rx0.a.f() ? objO : Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P0(long r5, long r7, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r9) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.kakao.talk.db.model.chatlog.d.o
            if (r0 == 0) goto L14
            r0 = r9
            com.kakao.talk.db.model.chatlog.d$o r0 = (com.kakao.talk.db.model.chatlog.d.o) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$o r0 = new com.kakao.talk.db.model.chatlog.d$o
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r4 = r9.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r9.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r4)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r9.E = r2
            java.lang.Object r4 = r4.F0(r5, r7, r9)
            if (r4 != r0) goto L41
            return r0
        L41:
            cs.c r4 = (cs.C1916c) r4
            if (r4 == 0) goto L4a
            com.kakao.talk.db.model.chatlog.c r4 = cs.C1917d.b(r4)
            return r4
        L4a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.P0(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final <T> T P1(Function0<? extends T> block) {
        return (T) com.kakao.talk.database.a.a.h(block);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q0(long r5, long r7, long r9, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r11) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r11 instanceof com.kakao.talk.db.model.chatlog.d.p
            if (r0 == 0) goto L14
            r0 = r11
            com.kakao.talk.db.model.chatlog.d$p r0 = (com.kakao.talk.db.model.chatlog.d.p) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r11 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$p r0 = new com.kakao.talk.db.model.chatlog.d$p
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r4 = r11.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r11.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r4)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r11.E = r2
            java.lang.Object r4 = r4.G0(r5, r7, r9, r11)
            if (r4 != r0) goto L41
            return r0
        L41:
            cs.c r4 = (cs.C1916c) r4
            if (r4 == 0) goto L4a
            com.kakao.talk.db.model.chatlog.c r4 = cs.C1917d.b(r4)
            return r4
        L4a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.Q0(long, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final <T> T Q1(Function0<? extends T> block) {
        return (T) com.kakao.talk.database.a.a.j(block);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object R0(long r5, long r7, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r9) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.kakao.talk.db.model.chatlog.d.q
            if (r0 == 0) goto L14
            r0 = r9
            com.kakao.talk.db.model.chatlog.d$q r0 = (com.kakao.talk.db.model.chatlog.d.q) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$q r0 = new com.kakao.talk.db.model.chatlog.d$q
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r4 = r9.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r9.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r4)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r9.E = r2
            java.lang.Object r4 = r4.H0(r5, r7, r9)
            if (r4 != r0) goto L41
            return r0
        L41:
            as.n r4 = (as.ChatLogEntityWithDeleted) r4
            if (r4 == 0) goto L4a
            com.kakao.talk.db.model.chatlog.c r4 = cs.C1917d.a(r4)
            return r4
        L4a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.R0(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void R1() {
        Q1(new Function0() { // from class: hs.B
            public final Object invoke() {
                return d.S1();
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        if (r5 == r8) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object S0(long r6, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.kakao.talk.db.model.chatlog.d.r
            if (r0 == 0) goto L13
            r0 = r8
            com.kakao.talk.db.model.chatlog.d$r r0 = (com.kakao.talk.db.model.chatlog.d.r) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.db.model.chatlog.d$r r0 = new com.kakao.talk.db.model.chatlog.d$r
            r0.<init>(r8)
        L18:
            java.lang.Object r5 = r0.D
            java.lang.Object r8 = rx0.a.f()
            int r1 = r0.F
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2d
            kotlin.ResultKt.b(r5)
            goto L86
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            long r6 = r0.C
            kotlin.ResultKt.b(r5)
            goto L4b
        L3b:
            kotlin.ResultKt.b(r5)
            as.k r5 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r0.C = r6
            r0.F = r4
            java.lang.Object r5 = r5.S0(r6, r0)
            if (r5 != r8) goto L4b
            goto L85
        L4b:
            cs.c r5 = (cs.C1916c) r5
            if (r5 == 0) goto L54
            com.kakao.talk.db.model.chatlog.c r5 = cs.C1917d.b(r5)
            goto L55
        L54:
            r5 = r2
        L55:
            com.kakao.talk.db.model.chatlog.c$a r1 = com.kakao.talk.db.model.chatlog.c.INSTANCE
            boolean r4 = r1.p(r5)
            if (r4 == 0) goto L5e
            goto L74
        L5e:
            boolean r4 = r1.g(r5)
            if (r4 == 0) goto L65
            goto L74
        L65:
            boolean r1 = r1.m(r5)
            if (r1 == 0) goto L6c
            goto L74
        L6c:
            IK.m$a r1 = IK.m.c
            boolean r1 = r1.g(r5)
            if (r1 == 0) goto L75
        L74:
            return r5
        L75:
            as.k r5 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            Op.c r1 = Op.c.Feed
            int r1 = r1.getValue()
            r0.F = r3
            java.lang.Object r5 = r5.O0(r6, r1, r0)
            if (r5 != r8) goto L86
        L85:
            return r8
        L86:
            cs.c r5 = (cs.C1916c) r5
            if (r5 == 0) goto L8f
            com.kakao.talk.db.model.chatlog.c r5 = cs.C1917d.b(r5)
            return r5
        L8f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.S0(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final z5.j T(List<Long> chatIds, List<Integer> types, long userId, long idKey, String orderDir, boolean isNext, int dateStart, int dateEnd, int limitSize) {
        String str = orderDir;
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM chat_logs");
        ArrayList arrayList = new ArrayList();
        if (!chatIds.isEmpty()) {
            arrayList.add("chat_id IN (" + CollectionsKt.joinToString$default(chatIds, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ")");
        }
        if (!types.isEmpty()) {
            arrayList.add("type IN (" + CollectionsKt.joinToString$default(types, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + ")");
        }
        arrayList.add("deleted_at = 0");
        if (userId != -1) {
            arrayList.add("user_id = " + userId);
        }
        if (idKey != -1) {
            if (Intrinsics.e(str, "DESC")) {
                if (isNext) {
                    arrayList.add("id < " + idKey);
                } else {
                    arrayList.add("id > " + idKey);
                }
            } else if (isNext) {
                arrayList.add("id > " + idKey);
            } else {
                arrayList.add("id < " + idKey);
            }
        }
        if (dateStart >= 0) {
            arrayList.add("created_at >= " + dateStart);
        }
        if (dateEnd >= 0) {
            arrayList.add("created_at <= " + dateEnd);
        }
        if (!arrayList.isEmpty()) {
            sb.append(" WHERE ");
            sb.append(CollectionsKt.joinToString$default(arrayList, " AND ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        if (!isNext) {
            str = Intrinsics.e(str, "DESC") ? "ASC" : "DESC";
        }
        sb.append(" ORDER BY id ");
        sb.append(str);
        if (limitSize > 0) {
            sb.append(" LIMIT " + limitSize);
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return new z5.a(string);
    }

    public final c T0(final long chatRoomId) {
        return (c) P1(new Function0() { // from class: hs.S
            public final Object invoke() {
                return d.U0(chatRoomId);
            }
        });
    }

    public final void T1(final c chatLog, final Function0<Unit> onUpdate) {
        Intrinsics.j(chatLog, "chatLog");
        Intrinsics.j(onUpdate, "onUpdate");
        Q1(new Function0() { // from class: hs.t
            public final Object invoke() {
                return Integer.valueOf(d.V1(chatLog, onUpdate));
            }
        });
    }

    public final int U(final List<? extends c> chatLogList, final Function2<? super List<? extends c>, ? super List<? extends c>, Unit> onInsert) {
        Intrinsics.j(chatLogList, "chatLogList");
        Intrinsics.j(onInsert, "onInsert");
        long[] jArr = (long[]) Q1(new Function0() { // from class: hs.D
            public final Object invoke() {
                return d.V(chatLogList, onInsert);
            }
        });
        ArrayList arrayList = new ArrayList();
        for (long j2 : jArr) {
            if (j2 != -1) {
                arrayList.add(Long.valueOf(j2));
            }
        }
        return arrayList.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        if (r9 == r0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object V0(long r10, long r12, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r14) {
        /*
            r9 = this;
            boolean r0 = r14 instanceof com.kakao.talk.db.model.chatlog.d.s
            if (r0 == 0) goto L14
            r0 = r14
            com.kakao.talk.db.model.chatlog.d$s r0 = (com.kakao.talk.db.model.chatlog.d.s) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.G = r1
        L12:
            r14 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$s r0 = new com.kakao.talk.db.model.chatlog.d$s
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r9 = r14.E
            java.lang.Object r0 = rx0.a.f()
            int r1 = r14.G
            r8 = 0
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L40
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.b(r9)
            goto L8f
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            long r12 = r14.D
            long r10 = r14.C
            kotlin.ResultKt.b(r9)
        L3e:
            r4 = r12
            goto L52
        L40:
            kotlin.ResultKt.b(r9)
            as.k r9 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r14.C = r10
            r14.D = r12
            r14.G = r3
            java.lang.Object r9 = r9.M0(r10, r12, r14)
            if (r9 != r0) goto L3e
            goto L8e
        L52:
            cs.c r9 = (cs.C1916c) r9
            if (r9 == 0) goto L5b
            com.kakao.talk.db.model.chatlog.c r9 = cs.C1917d.b(r9)
            goto L5c
        L5b:
            r9 = r8
        L5c:
            com.kakao.talk.db.model.chatlog.c$a r12 = com.kakao.talk.db.model.chatlog.c.INSTANCE
            boolean r13 = r12.p(r9)
            if (r13 == 0) goto L65
            goto L7b
        L65:
            boolean r13 = r12.g(r9)
            if (r13 == 0) goto L6c
            goto L7b
        L6c:
            boolean r12 = r12.m(r9)
            if (r12 == 0) goto L73
            goto L7b
        L73:
            IK.m$a r12 = IK.m.c
            boolean r12 = r12.g(r9)
            if (r12 == 0) goto L7c
        L7b:
            return r9
        L7c:
            as.k r1 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            Op.c r9 = Op.c.Feed
            int r6 = r9.getValue()
            r14.G = r2
            r2 = r10
            r7 = r14
            java.lang.Object r9 = r1.J0(r2, r4, r6, r7)
            if (r9 != r0) goto L8f
        L8e:
            return r0
        L8f:
            cs.c r9 = (cs.C1916c) r9
            if (r9 == 0) goto L98
            com.kakao.talk.db.model.chatlog.c r9 = cs.C1917d.b(r9)
            return r9
        L98:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.V0(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final c W0(final long chatRoomId, final long threadId) {
        return (c) P1(new Function0() { // from class: hs.p
            public final Object invoke() {
                return d.X0(chatRoomId, threadId);
            }
        });
    }

    public final void X(final long chatRoomId) throws Resources.NotFoundException {
        Q1(new Function0() { // from class: hs.i
            public final Object invoke() {
                return d.Y(chatRoomId);
            }
        });
    }

    public final List<c> Y0(final long chatRoomId, final List<Long> logIdList) throws Exception {
        Intrinsics.j(logIdList, "logIdList");
        return (List) P1(new Function0() { // from class: hs.C
            public final Object invoke() {
                return d.Z0(chatRoomId, logIdList);
            }
        });
    }

    public final void Y1(final c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        Q1(new Function0() { // from class: hs.h
            public final Object invoke() {
                return d.Z1(chatLog);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a1(long r5, long r7, kotlin.coroutines.Continuation<? super com.kakao.talk.db.model.chatlog.c> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.kakao.talk.db.model.chatlog.d.t
            if (r0 == 0) goto L14
            r0 = r9
            com.kakao.talk.db.model.chatlog.d$t r0 = (com.kakao.talk.db.model.chatlog.d.t) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$t r0 = new com.kakao.talk.db.model.chatlog.d$t
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r4 = r9.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r9.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r4)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r9.E = r2
            java.lang.Object r4 = r4.X0(r5, r7, r9)
            if (r4 != r0) goto L41
            return r0
        L41:
            cs.c r4 = (cs.C1916c) r4
            if (r4 == 0) goto L4a
            com.kakao.talk.db.model.chatlog.c r4 = cs.C1917d.b(r4)
            return r4
        L4a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.a1(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void a2(c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        ry0.i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new B(chatLog, null), 3, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b0(long r12, long r14, long r16, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r18) throws java.lang.Exception {
        /*
            r11 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.kakao.talk.db.model.chatlog.d.C1901a
            if (r1 == 0) goto L16
            r1 = r0
            com.kakao.talk.db.model.chatlog.d$a r1 = (com.kakao.talk.db.model.chatlog.d.C1901a) r1
            int r2 = r1.E
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.E = r2
        L14:
            r10 = r1
            goto L1c
        L16:
            com.kakao.talk.db.model.chatlog.d$a r1 = new com.kakao.talk.db.model.chatlog.d$a
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r11 = r10.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r10.E
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.b(r11)
            goto L4a
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            kotlin.ResultKt.b(r11)
            as.k r11 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r10.E = r2
            r9 = 30
            r2 = r11
            r3 = r12
            r5 = r14
            r7 = r16
            java.lang.Object r11 = r2.v(r3, r5, r7, r9, r10)
            if (r11 != r0) goto L4a
            return r0
        L4a:
            java.util.List r11 = (java.util.List) r11
            java.util.List r11 = cs.C1917d.d(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.b0(long, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<C1916c> b1(List<Long> exceptedChatIdList) {
        Object objB;
        Collection collectionH;
        Intrinsics.j(exceptedChatIdList, "exceptedChatIdList");
        try {
            Result.Companion companion = Result.D;
            Op.c cVar = Op.c.Mvoip;
            List<Integer> listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(cVar.getValue()), Integer.valueOf(cVar.getValue() | Op.c.DELETED_ALL_CHAT_TYPE)});
            if (exceptedChatIdList.size() > 999) {
                Set set = CollectionsKt.toSet(exceptedChatIdList);
                List<C1916c> listG = chatLogDao.G(listListOf, 2251799813685248L);
                collectionH = new ArrayList();
                for (Object obj : listG) {
                    if (!set.contains(Long.valueOf(((C1916c) obj).getChatId()))) {
                        collectionH.add(obj);
                    }
                }
            } else {
                collectionH = chatLogDao.H(listListOf, 2251799813685248L, exceptedChatIdList);
            }
            objB = Result.b(collectionH);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.e(objB) != null) {
            objB = CollectionsKt.emptyList();
        }
        return (List) objB;
    }

    public final Object b2(c cVar, Continuation<? super Unit> continuation) {
        Object objL2 = l2(new C(cVar, null), continuation);
        return objL2 == rx0.a.f() ? objL2 : Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c0(long r5, long r7, int r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof com.kakao.talk.db.model.chatlog.d.C1902b
            if (r0 == 0) goto L14
            r0 = r10
            com.kakao.talk.db.model.chatlog.d$b r0 = (com.kakao.talk.db.model.chatlog.d.C1902b) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.I = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$b r0 = new com.kakao.talk.db.model.chatlog.d$b
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r4 = r10.G
            java.lang.Object r0 = rx0.a.f()
            int r1 = r10.I
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 != r2) goto L3a
            long r7 = r10.D
            long r5 = r10.C
            java.lang.Object r9 = r10.F
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r10.E
            hs.d r10 = (ry0.C2781d) r10
            kotlin.ResultKt.b(r4)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            goto L64
        L37:
            r0 = move-exception
            r4 = r0
            goto L8d
        L3a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L42:
            kotlin.ResultKt.b(r4)
            hs.d r1 = new hs.d
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.E = r1     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.F = r3     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.C = r5     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.D = r7     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.I = r2     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            java.lang.Object r4 = r4.s(r5, r7, r9, r10)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            if (r4 != r0) goto L62
            return r0
        L62:
            r10 = r1
            r9 = r3
        L64:
            java.util.List r4 = (java.util.List) r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            java.util.Iterator r4 = r4.iterator()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
        L6c:
            boolean r0 = r4.hasNext()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            if (r0 == 0) goto L89
            java.lang.Object r0 = r4.next()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            cs.c r0 = (cs.C1916c) r0     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            com.kakao.talk.db.model.chatlog.c$a r1 = com.kakao.talk.db.model.chatlog.c.INSTANCE     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            com.kakao.talk.db.model.chatlog.c r0 = r1.v(r0)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            r9.add(r0)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            long r0 = r0.getId()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            r10.f(r0)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            goto L6c
        L89:
            return r9
        L8a:
            r0 = move-exception
            r4 = r0
            r10 = r1
        L8d:
            java.lang.String r9 = ">"
            java.lang.String r7 = java.lang.String.valueOf(r7)
            kotlin.Pair r7 = kotlin.TuplesKt.a(r9, r7)
            r10.a(r5, r7)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.c0(long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object c1(long j2, long j3, long j4, int i2, Continuation<? super MaxChatLogIdAndCount> continuation) throws Exception {
        return chatLogDao.Y0(j2, j3, j4, i2, continuation);
    }

    public final void c2(final c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        Q1(new Function0() { // from class: hs.W
            public final Object invoke() {
                return Integer.valueOf(d.e2(chatLog));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d0(long r5, long r7, long r9, int r11, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r12) {
        /*
            r4 = this;
            boolean r0 = r12 instanceof com.kakao.talk.db.model.chatlog.d.C1903c
            if (r0 == 0) goto L14
            r0 = r12
            com.kakao.talk.db.model.chatlog.d$c r0 = (com.kakao.talk.db.model.chatlog.d.C1903c) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.I = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$c r0 = new com.kakao.talk.db.model.chatlog.d$c
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r4 = r12.G
            java.lang.Object r0 = rx0.a.f()
            int r1 = r12.I
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 != r2) goto L3a
            long r9 = r12.D
            long r5 = r12.C
            java.lang.Object r7 = r12.F
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r12.E
            hs.d r8 = (ry0.C2781d) r8
            kotlin.ResultKt.b(r4)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            goto L64
        L37:
            r0 = move-exception
            r4 = r0
            goto L8d
        L3a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L42:
            kotlin.ResultKt.b(r4)
            hs.d r1 = new hs.d
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.E = r1     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.F = r3     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.C = r5     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.D = r9     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.I = r2     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            java.lang.Object r4 = r4.t(r5, r7, r9, r11, r12)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            if (r4 != r0) goto L62
            return r0
        L62:
            r8 = r1
            r7 = r3
        L64:
            java.util.List r4 = (java.util.List) r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            java.util.Iterator r4 = r4.iterator()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
        L6c:
            boolean r11 = r4.hasNext()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            if (r11 == 0) goto L89
            java.lang.Object r11 = r4.next()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            cs.c r11 = (cs.C1916c) r11     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            com.kakao.talk.db.model.chatlog.c$a r12 = com.kakao.talk.db.model.chatlog.c.INSTANCE     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            com.kakao.talk.db.model.chatlog.c r11 = r12.v(r11)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            r7.add(r11)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            long r11 = r11.getId()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            r8.f(r11)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            goto L6c
        L89:
            return r7
        L8a:
            r0 = move-exception
            r4 = r0
            r8 = r1
        L8d:
            java.lang.String r7 = ">"
            java.lang.String r9 = java.lang.String.valueOf(r9)
            kotlin.Pair r7 = kotlin.TuplesKt.a(r7, r9)
            r8.a(r5, r7)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.d0(long, long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final long d1(final long chatRoomId, final int limit) {
        return ((Number) P1(new Function0() { // from class: hs.u
            public final Object invoke() {
                return Long.valueOf(d.e1(chatRoomId, limit));
            }
        })).longValue();
    }

    public final void d2(final List<? extends c> chatLogs) {
        Intrinsics.j(chatLogs, "chatLogs");
        Q1(new Function0() { // from class: hs.N
            public final Object invoke() {
                return Integer.valueOf(d.f2(chatLogs));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0153 A[LOOP:0: B:55:0x014d->B:57:0x0153, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0123 -> B:49:0x0125). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e0(long r20, long r22, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r24) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.e0(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f0(long r5, long r7, int r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof com.kakao.talk.db.model.chatlog.d.e
            if (r0 == 0) goto L14
            r0 = r10
            com.kakao.talk.db.model.chatlog.d$e r0 = (com.kakao.talk.db.model.chatlog.d.e) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.I = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$e r0 = new com.kakao.talk.db.model.chatlog.d$e
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r4 = r10.G
            java.lang.Object r0 = rx0.a.f()
            int r1 = r10.I
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 != r2) goto L3a
            long r7 = r10.D
            long r5 = r10.C
            java.lang.Object r9 = r10.F
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r10.E
            hs.d r10 = (ry0.C2781d) r10
            kotlin.ResultKt.b(r4)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            goto L64
        L37:
            r0 = move-exception
            r4 = r0
            goto L8d
        L3a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L42:
            kotlin.ResultKt.b(r4)
            hs.d r1 = new hs.d
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.E = r1     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.F = r3     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.C = r5     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.D = r7     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r10.I = r2     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            java.lang.Object r4 = r4.x(r5, r7, r9, r10)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            if (r4 != r0) goto L62
            return r0
        L62:
            r10 = r1
            r9 = r3
        L64:
            java.util.List r4 = (java.util.List) r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            java.util.Iterator r4 = r4.iterator()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
        L6c:
            boolean r0 = r4.hasNext()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            if (r0 == 0) goto L89
            java.lang.Object r0 = r4.next()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            cs.c r0 = (cs.C1916c) r0     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            com.kakao.talk.db.model.chatlog.c$a r1 = com.kakao.talk.db.model.chatlog.c.INSTANCE     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            com.kakao.talk.db.model.chatlog.c r0 = r1.v(r0)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            r9.add(r0)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            long r0 = r0.getId()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            r10.f(r0)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            goto L6c
        L89:
            return r9
        L8a:
            r0 = move-exception
            r4 = r0
            r10 = r1
        L8d:
            java.lang.String r9 = "<"
            java.lang.String r7 = java.lang.String.valueOf(r7)
            kotlin.Pair r7 = kotlin.TuplesKt.a(r9, r7)
            r10.a(r5, r7)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.f0(long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<c> f1(final long chatRoomId, final long threadId) {
        return (List) P1(new Function0() { // from class: hs.E
            public final Object invoke() {
                return d.g1(chatRoomId, threadId);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g0(long r5, long r7, long r9, int r11, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r12) {
        /*
            r4 = this;
            boolean r0 = r12 instanceof com.kakao.talk.db.model.chatlog.d.f
            if (r0 == 0) goto L14
            r0 = r12
            com.kakao.talk.db.model.chatlog.d$f r0 = (com.kakao.talk.db.model.chatlog.d.f) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.I = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$f r0 = new com.kakao.talk.db.model.chatlog.d$f
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r4 = r12.G
            java.lang.Object r0 = rx0.a.f()
            int r1 = r12.I
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 != r2) goto L3a
            long r9 = r12.D
            long r5 = r12.C
            java.lang.Object r7 = r12.F
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r12.E
            hs.d r8 = (ry0.C2781d) r8
            kotlin.ResultKt.b(r4)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            goto L64
        L37:
            r0 = move-exception
            r4 = r0
            goto L8d
        L3a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L42:
            kotlin.ResultKt.b(r4)
            hs.d r1 = new hs.d
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.E = r1     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.F = r3     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.C = r5     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.D = r9     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            r12.I = r2     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            java.lang.Object r4 = r4.y(r5, r7, r9, r11, r12)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L8a
            if (r4 != r0) goto L62
            return r0
        L62:
            r8 = r1
            r7 = r3
        L64:
            java.util.List r4 = (java.util.List) r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            java.util.Iterator r4 = r4.iterator()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
        L6c:
            boolean r11 = r4.hasNext()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            if (r11 == 0) goto L89
            java.lang.Object r11 = r4.next()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            cs.c r11 = (cs.C1916c) r11     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            com.kakao.talk.db.model.chatlog.c$a r12 = com.kakao.talk.db.model.chatlog.c.INSTANCE     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            com.kakao.talk.db.model.chatlog.c r11 = r12.v(r11)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            r7.add(r11)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            long r11 = r11.getId()     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            r8.f(r11)     // Catch: android.database.sqlite.SQLiteBlobTooBigException -> L37
            goto L6c
        L89:
            return r7
        L8a:
            r0 = move-exception
            r4 = r0
            r8 = r1
        L8d:
            java.lang.String r7 = "<"
            java.lang.String r9 = java.lang.String.valueOf(r9)
            kotlin.Pair r7 = kotlin.TuplesKt.a(r7, r9)
            r8.a(r5, r7)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.g0(long, long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h1(long r9, long r11, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.kakao.talk.db.model.chatlog.d.u
            if (r0 == 0) goto L14
            r0 = r13
            com.kakao.talk.db.model.chatlog.d$u r0 = (com.kakao.talk.db.model.chatlog.d.u) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$u r0 = new com.kakao.talk.db.model.chatlog.d$u
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r8 = r7.C
            java.lang.Object r13 = rx0.a.f()
            int r0 = r7.E
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            kotlin.ResultKt.b(r8)
            goto L46
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.b(r8)
            r8 = r1
            as.k r1 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r7.E = r8
            r6 = 30
            r2 = r9
            r4 = r11
            java.lang.Object r8 = r1.c1(r2, r4, r6, r7)
            if (r8 != r13) goto L46
            return r13
        L46:
            java.util.List r8 = (java.util.List) r8
            java.util.List r8 = cs.C1917d.d(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.h1(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<c> h2(final List<? extends c> chatLogs) {
        Intrinsics.j(chatLogs, "chatLogs");
        return (List) Q1(new Function0() { // from class: hs.j
            public final Object invoke() {
                return d.i2(chatLogs);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i1(long r12, long r14, long r16, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r18) {
        /*
            r11 = this;
            r0 = r18
            boolean r1 = r0 instanceof com.kakao.talk.db.model.chatlog.d.v
            if (r1 == 0) goto L16
            r1 = r0
            com.kakao.talk.db.model.chatlog.d$v r1 = (com.kakao.talk.db.model.chatlog.d.v) r1
            int r2 = r1.E
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.E = r2
        L14:
            r10 = r1
            goto L1c
        L16:
            com.kakao.talk.db.model.chatlog.d$v r1 = new com.kakao.talk.db.model.chatlog.d$v
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r11 = r10.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r10.E
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.b(r11)
            goto L4a
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            kotlin.ResultKt.b(r11)
            as.k r11 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r10.E = r2
            r9 = 30
            r2 = r11
            r3 = r12
            r5 = r14
            r7 = r16
            java.lang.Object r11 = r2.g0(r3, r5, r7, r9, r10)
            if (r11 != r0) goto L4a
            return r0
        L4a:
            java.util.List r11 = (java.util.List) r11
            java.util.List r11 = cs.C1917d.d(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.i1(long, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object j0(long j2, Continuation<? super Integer> continuation) {
        return chatLogDao.P(j2, continuation);
    }

    public final C1916c k0(long chatId, long chatLogId) {
        return chatLogDao.T(chatId, chatLogId, 2251799813685248L);
    }

    public final void k2(c chatLog) {
        Intrinsics.j(chatLog, "chatLog");
        ry0.i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new D(chatLog, null), 3, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l0(java.util.List<java.lang.Long> r5, java.util.List<java.lang.Long> r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.kakao.talk.db.model.chatlog.d.g
            if (r0 == 0) goto L13
            r0 = r7
            com.kakao.talk.db.model.chatlog.d$g r0 = (com.kakao.talk.db.model.chatlog.d.g) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.db.model.chatlog.d$g r0 = new com.kakao.talk.db.model.chatlog.d$g
            r0.<init>(r7)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r7 = rx0.a.f()
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.b(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r0.E = r2
            java.lang.Object r4 = r4.Z(r5, r6, r0)
            if (r4 != r7) goto L3f
            return r7
        L3f:
            java.util.List r4 = (java.util.List) r4
            java.util.List r4 = cs.C1917d.d(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.l0(java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<c> l1(final long chatRoomId, final long chatLogId, final Op.c type, final int since, final int limit) throws Exception {
        Intrinsics.j(type, "type");
        return (List) P1(new Function0() { // from class: hs.J
            public final Object invoke() {
                return d.m1(chatRoomId, chatLogId, type, since, limit);
            }
        });
    }

    public final <T> Object l2(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        return com.kakao.talk.database.a.a.l(function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m0(long r5, long r7, int r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r10) {
        /*
            r4 = this;
            boolean r0 = r10 instanceof com.kakao.talk.db.model.chatlog.d.h
            if (r0 == 0) goto L14
            r0 = r10
            com.kakao.talk.db.model.chatlog.d$h r0 = (com.kakao.talk.db.model.chatlog.d.h) r0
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
            com.kakao.talk.db.model.chatlog.d$h r0 = new com.kakao.talk.db.model.chatlog.d$h
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r4 = r10.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r10.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r4)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r10.E = r2
            java.lang.Object r4 = r4.a0(r5, r7, r9, r10)
            if (r4 != r0) goto L41
            return r0
        L41:
            java.util.List r4 = (java.util.List) r4
            java.util.List r4 = cs.C1917d.d(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.m0(long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object n0(List<Long> list, List<? extends Op.c> list2, Continuation<? super List<Long>> continuation) {
        AbstractC1644k abstractC1644k = chatLogDao;
        List<? extends Op.c> list3 = list2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(Boxing.d(((Op.c) it.next()).getValue()));
        }
        return abstractC1644k.h0(list, arrayList, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n1(long r5, long r7, int r9, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r10) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r10 instanceof com.kakao.talk.db.model.chatlog.d.w
            if (r0 == 0) goto L14
            r0 = r10
            com.kakao.talk.db.model.chatlog.d$w r0 = (com.kakao.talk.db.model.chatlog.d.w) r0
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
            com.kakao.talk.db.model.chatlog.d$w r0 = new com.kakao.talk.db.model.chatlog.d$w
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r4 = r10.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r10.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r4)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r10.E = r2
            java.lang.Object r4 = r4.g1(r5, r7, r9, r10)
            if (r4 != r0) goto L41
            return r0
        L41:
            java.util.List r4 = (java.util.List) r4
            java.util.List r4 = cs.C1917d.e(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.n1(long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int o0(DrawerQuery.DrawerLocalQuery query) {
        Intrinsics.j(query, "query");
        if (query.getDrawerType() == F.MEDIA) {
            if (query.getType() == DrawerQuery.c.Keyword) {
                return 0;
            }
            String keyword = query.getKeyword();
            if (keyword != null && !StringsKt__StringsKt.z0(keyword)) {
                return 0;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT COUNT() FROM chat_logs");
        List<String> listC1 = C1(query);
        if (!listC1.isEmpty()) {
            sb.append(" WHERE ");
            sb.append(CollectionsKt.joinToString$default(listC1, " AND ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        final z5.a aVar = new z5.a(string);
        return ((Number) P1(new Function0() { // from class: hs.q
            public final Object invoke() {
                return Integer.valueOf(d.p0(aVar));
            }
        })).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o1(long r6, long r8, long r10, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r12) {
        /*
            r5 = this;
            boolean r0 = r12 instanceof com.kakao.talk.db.model.chatlog.d.x
            if (r0 == 0) goto L14
            r0 = r12
            com.kakao.talk.db.model.chatlog.d$x r0 = (com.kakao.talk.db.model.chatlog.d.x) r0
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
            com.kakao.talk.db.model.chatlog.d$x r0 = new com.kakao.talk.db.model.chatlog.d$x
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r5 = r12.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r12.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r5)
            goto L4a
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.b(r5)
            r3 = r8
            long r8 = kotlin.ranges.b.i(r3, r10)
            long r10 = kotlin.ranges.b.n(r3, r10)
            as.k r5 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r12.E = r2
            java.lang.Object r5 = r5.h1(r6, r8, r10, r12)
            if (r5 != r0) goto L4a
            return r0
        L4a:
            java.util.List r5 = (java.util.List) r5
            java.util.List r5 = cs.C1917d.d(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.o1(long, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int p1(final long chatId, final long oldReadLogId, final long newReadLogId) {
        return ((Number) P1(new Function0() { // from class: hs.o
            public final Object invoke() {
                return Integer.valueOf(d.q1(chatId, oldReadLogId, newReadLogId));
            }
        })).intValue();
    }

    public final int q0(final long chatRoomId, final long from, final long to, final long ignoreId) throws Exception {
        return ((Number) P1(new Function0() { // from class: hs.G
            public final Object invoke() {
                return Integer.valueOf(d.r0(chatRoomId, from, to, ignoreId));
            }
        })).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r1(long r5, int r7, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.kakao.talk.db.model.chatlog.d.y
            if (r0 == 0) goto L13
            r0 = r8
            com.kakao.talk.db.model.chatlog.d$y r0 = (com.kakao.talk.db.model.chatlog.d.y) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.db.model.chatlog.d$y r0 = new com.kakao.talk.db.model.chatlog.d$y
            r0.<init>(r8)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r8 = rx0.a.f()
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.b(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r0.E = r2
            java.lang.Object r4 = r4.j1(r5, r7, r0)
            if (r4 != r8) goto L3f
            return r8
        L3f:
            java.util.List r4 = (java.util.List) r4
            java.util.List r4 = cs.C1917d.d(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.r1(long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int s0(final long chatRoomId, final long clientMsgId) throws Exception {
        return ((Number) P1(new Function0() { // from class: hs.l
            public final Object invoke() {
                return Integer.valueOf(d.t0(chatRoomId, clientMsgId));
            }
        })).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s1(long r8, int r10, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r11) throws java.lang.Exception {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.kakao.talk.db.model.chatlog.d.z
            if (r0 == 0) goto L14
            r0 = r11
            com.kakao.talk.db.model.chatlog.d$z r0 = (com.kakao.talk.db.model.chatlog.d.z) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.kakao.talk.db.model.chatlog.d$z r0 = new com.kakao.talk.db.model.chatlog.d$z
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r7 = r6.C
            java.lang.Object r11 = rx0.a.f()
            int r0 = r6.E
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            kotlin.ResultKt.b(r7)
            goto L6a
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.b(r7)
            Op.c r7 = Op.c.Photo
            int r7 = r7.getValue()
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.d(r7)
            Op.c r0 = Op.c.MultiPhoto
            int r0 = r0.getValue()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.d(r0)
            Op.c r2 = Op.c.Video
            int r2 = r2.getValue()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
            java.lang.Integer[] r7 = new java.lang.Integer[]{r7, r0, r2}
            java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r7)
            r7 = r1
            as.k r1 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r6.E = r7
            r2 = r8
            r5 = r10
            java.lang.Object r7 = r1.k1(r2, r4, r5, r6)
            if (r7 != r11) goto L6a
            return r11
        L6a:
            java.util.List r7 = (java.util.List) r7
            java.util.List r7 = cs.C1917d.d(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.s1(long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<c> t1(final DrawerQuery.DrawerLocalQuery query, final DrawerQuery.LoadParams params) {
        Intrinsics.j(query, "query");
        Intrinsics.j(params, "params");
        return (List) P1(new Function0() { // from class: hs.n
            public final Object invoke() {
                return d.x1(params, query);
            }
        });
    }

    public final List<c> u1(final WarehouseQuery query, final WarehouseQuery.LoadParams params) {
        Intrinsics.j(query, "query");
        Intrinsics.j(params, "params");
        return (List) P1(new Function0() { // from class: hs.P
            public final Object invoke() {
                return d.y1(params, query);
            }
        });
    }

    public final List<c> v1(final List<Long> chatRoomIdList, final List<? extends Op.c> typeList, final long userId, final long prevChatLogId, final long nextChatLogId, final int searchStart, final int searchEnd, final int limit) {
        Intrinsics.j(chatRoomIdList, "chatRoomIdList");
        Intrinsics.j(typeList, "typeList");
        return (List) P1(new Function0() { // from class: hs.Q
            public final Object invoke() {
                return d.w1(prevChatLogId, nextChatLogId, chatRoomIdList, typeList, userId, searchStart, searchEnd, limit);
            }
        });
    }

    public final Object w0(long j2, long j3, Continuation<? super Long> continuation) {
        return chatLogDao.o0(j2, j3, continuation);
    }

    public final long x0(final long chatRoomId, final long threadId) {
        return ((Number) P1(new Function0() { // from class: hs.m
            public final Object invoke() {
                return Long.valueOf(d.y0(chatRoomId, threadId));
            }
        })).longValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z0(long r5, java.util.List<java.lang.Long> r7, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.Long, java.lang.Long>> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.kakao.talk.db.model.chatlog.d.i
            if (r0 == 0) goto L13
            r0 = r8
            com.kakao.talk.db.model.chatlog.d$i r0 = (com.kakao.talk.db.model.chatlog.d.i) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            com.kakao.talk.db.model.chatlog.d$i r0 = new com.kakao.talk.db.model.chatlog.d$i
            r0.<init>(r8)
        L18:
            java.lang.Object r4 = r0.C
            java.lang.Object r8 = rx0.a.f()
            int r1 = r0.E
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.ResultKt.b(r4)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r4)
            as.k r4 = com.kakao.talk.db.model.chatlog.d.chatLogDao
            r0.E = r2
            java.lang.Object r4 = r4.q0(r5, r7, r0)
            if (r4 != r8) goto L3f
            return r8
        L3f:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r5 = 10
            int r5 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r4, r5)
            int r5 = kotlin.collections.v.e(r5)
            r6 = 16
            int r5 = kotlin.ranges.b.h(r5, r6)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>(r5)
            java.util.Iterator r4 = r4.iterator()
        L5a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L86
            java.lang.Object r5 = r4.next()
            as.P0 r5 = (as.ThreadCount) r5
            long r7 = r5.getThreadId()
            java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.e(r7)
            long r0 = r5.getCount()
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.e(r0)
            kotlin.Pair r5 = kotlin.TuplesKt.a(r7, r5)
            java.lang.Object r7 = r5.g()
            java.lang.Object r5 = r5.h()
            r6.put(r7, r5)
            goto L5a
        L86:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.z0(long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d4, code lost:
    
        if (r0 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z1(long r25, long r27, int r29, kotlin.coroutines.Continuation<? super java.util.List<? extends com.kakao.talk.db.model.chatlog.c>> r30) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.d.z1(long, long, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
