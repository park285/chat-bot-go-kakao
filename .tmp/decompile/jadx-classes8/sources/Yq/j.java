package Yq;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import com.kakao.talk.core.exception.NonCrashLogException;
import h3.f;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.A;
import kotlin.collections.B;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import r50.d;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.M;

/* JADX INFO: compiled from: UserPreferences.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001=B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\rR%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0010*\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R&\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b3\u00104R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u00107R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u00107¨\u0006>"}, d2 = {"LYq/j;", "Lr50/d;", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lf3/a;", "Lh3/f;", "s", "(Landroid/content/Context;)Ljava/util/List;", "", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "w", "Lc3/h;", "E", "Lkotlin/properties/ReadOnlyProperty;", "m", "(Landroid/content/Context;)Lc3/h;", "dataStorable", "F", "Lc3/h;", "getDataStore", "()Lc3/h;", "getDataStore$annotations", "dataStore", "", "", "G", "Ljava/util/Set;", "protectedKeySet", "LYq/a;", "H", "Lkotlin/Lazy;", "j", "()LYq/a;", "account", "LYq/b;", "I", "k", "()LYq/b;", "auth", "LYq/d;", "J", "o", "()LYq/d;", "legacyProfile", "LYq/c;", "K", "n", "()LYq/c;", "etc", "l", "()Ljava/util/Set;", "authProtectedKeySet", "q", "migrationKeySetFromTalkSharedPreferences", "p", "migrationKeySetFromAuthorizationPreferences", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j implements r50.d {
    public static final j C;
    public static final /* synthetic */ KProperty<Object>[] D = {Reflection.m(new PropertyReference2Impl(j.class, "dataStorable", "getDataStorable(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final ReadOnlyProperty dataStorable;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final c3.h<h3.f> dataStore;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final Set<String> protectedKeySet;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public static final Lazy account;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public static final Lazy auth;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Lazy legacyProfile;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final Lazy etc;
    public static final int L;

    /* JADX INFO: compiled from: UserPreferences.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\bu\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\b.\u0010\u0007R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\b0\u0010\u0007R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b2\u0010\u0007R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b4\u0010\u0007R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b6\u0010\u0007R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\b8\u0010\u0007R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\b:\u0010\u0007R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\b<\u0010\u0007R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b>\u0010\u0007R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\b@\u0010\u0007R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bB\u0010\u0007R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\bD\u0010\u0007R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\bF\u0010\u0007R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bH\u0010\u0007R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bJ\u0010\u0007R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bL\u0010\u0007R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bN\u0010\u0007R\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bP\u0010\u0007R\u0017\u0010S\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bR\u0010\u0007R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bT\u0010\u0007R\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\bV\u0010\u0007R\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bX\u0010\u0007R\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bZ\u0010\u0007R\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\b\\\u0010\u0007R\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\b^\u0010\u0007R\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\b`\u0010\u0007R\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\bb\u0010\u0007R\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bd\u0010\u0007R\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bf\u0010\u0007R\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\bh\u0010\u0007R\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bj\u0010\u0007R\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bl\u0010\u0007R\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bn\u0010\u0007R\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0006\u001a\u0004\bp\u0010\u0007R\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\br\u0010\u0007R\u0017\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\bt\u0010\u0007R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bv\u0010\u0007R\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bx\u0010\u0007R\u0017\u0010{\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\bz\u0010\u0007R\u0017\u0010}\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b|\u0010\u0007R\u0017\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b~\u0010\u0007R\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u0007R\u0019\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u0007R\u0019\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u0007R\u0019\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u0007R\u0019\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0007R\u0019\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0007R\u0019\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0007R\u0019\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u0007R\u0019\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010\u0007R\u0019\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010\u0007R\u0019\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u0007R\u0019\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010\u0007R\u0019\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010\u0007R\u0019\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020-0\u00048F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u0007R\u0019\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010\u0007R\u0019\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010\u0007R\u0019\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0007\u001a\u0005\b \u0001\u0010\u0007¨\u0006¢\u0001"}, d2 = {"LYq/j$a;", "", "<init>", "()V", "Lh3/f$a;", "", "D", "()Lh3/f$a;", "kaccountAlertType", "", "C", "kaccountAlertLocation", "m", "contactCountry", "n", "customCountry", "l0", "signupKaccountUrl", "k0", "signupKaccountInduceInterval", "", "n0", "signupShownTimeStamp", "X", "pch", "Y", "pchLongType", "S", "oldUserId", "v0", "uuid", "A", "identifiedPhoneNumber", "e0", "rawPhoneNumber", "u", "formattedPstnNumber", "Z", "phoneNumberStatus", "G", "kakaoAccountStatus", "H", "kakaoAccountStatusForSetting", "F", "kakaoAccountEmail", "", "I", "kakaoAccountVerified", "b", "accountId", "y", "hashedAccountId", "a", "accountDisplayId", "p", "dirtiedPhoneNumber", "M", "memorial", "o0", "simInfoChanged", "J", "lastCheckedTimeStamp", "E", "kakaoAccountAccessToken", "c", "agreeAdidTerms", "x", "googleAdidPair", "h0", "seenAccountNotice", "i0", "seenNewAccountNotice", "K", "mccmnc", "q", "encryptedAuthToken", "Q", "oldEncryptedAuthToken", "z", "hashedRefreshToken", "r", "encryptedAuthTokenV2", "R", "oldIdentifiedPhoneNumber", "f0", "requestedPhoneNumbers", "V", "passcodeTimeOut", "h", "authenticationStatus", "i", "authenticationViewData", "O", "needToReauthenticate", "s", "enterReauthentication", "t", "exceedRequestSms", "f", "authRequestRetryTime", "m0", "signupSession", "e", "authMethod", "W", "passcodeTimeoutAt", "p0", "smsRequestToken", "B", "invalidateAuthMessage", "b0", "pnChangedAuthMessage", "g", "authenticationAtInstall", "s0", "tryRestorationUserId", "r0", "tryRestorationAccountId", "P", "nickName", "d0", "profileImageUrl", "w", "fullProfileImageUrl", "U", "originalProfileImageUrl", "q0", "statusMessage", "g0", "screenToken", "o", "decoration", "v", "fullAnimatedProfileImageUrl", "T", "originalAnimatedProfileImageUrl", "c0", "profileImage", "w0", "isDatastoreMigrated", "k", "blockRevision", "a0", "plusBlockRevision", "j", "birthdayNotification", "N", "needCallApiForTodoDataBase", "x0", "isShowModifyVersionAlertOnce", "L", "memochatUserId", "d", "attestationNonce", "l", "cleanupServiceData", "j0", "signUpPostMessage", "u0", "userType", "t0", "userLocale", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static final a a = new a();

        public final f.a<String> A() {
            return h3.i.g("identifiedPhoneNumber");
        }

        public final f.a<String> B() {
            return h3.i.g("invalidate_auth_message");
        }

        public final f.a<String> C() {
            return h3.i.g("kaccountAlertLocation");
        }

        public final f.a<Integer> D() {
            return h3.i.e("kaccountAlertType");
        }

        public final f.a<String> E() {
            return h3.i.g("kakaoAccountAccessToken");
        }

        public final f.a<String> F() {
            return h3.i.g("kakao_account_email");
        }

        public final f.a<Integer> G() {
            return h3.i.e("kakao_account_status");
        }

        public final f.a<Integer> H() {
            return h3.i.e("kakao_account_status_for_setting");
        }

        public final f.a<Boolean> I() {
            return h3.i.a("kakao_account_verified");
        }

        public final f.a<Long> J() {
            return h3.i.f("lastCheckedTimeStamp");
        }

        public final f.a<String> K() {
            return h3.i.g("mccmnc");
        }

        public final f.a<Long> L() {
            return h3.i.f("memochat_user_id");
        }

        public final f.a<Boolean> M() {
            return h3.i.a("memorial");
        }

        public final f.a<Boolean> N() {
            return h3.i.a("needCallApiForTodoDataBase");
        }

        public final f.a<Boolean> O() {
            return h3.i.a("needToReauthenticate");
        }

        public final f.a<String> P() {
            return h3.i.g("nickName");
        }

        public final f.a<String> Q() {
            return h3.i.g("old_encrypted_auth_token");
        }

        public final f.a<String> R() {
            return h3.i.g("oldIdentifiedPhoneNumber");
        }

        public final f.a<Long> S() {
            return h3.i.f("old_user_id");
        }

        public final f.a<String> T() {
            return h3.i.g("originalAnimatedProfileImageUrl");
        }

        public final f.a<String> U() {
            return h3.i.g("originalProfileImageUrl");
        }

        public final f.a<Boolean> V() {
            return h3.i.a("passcodeTimeOut");
        }

        public final f.a<Long> W() {
            return h3.i.f("passcodeTimeoutAt");
        }

        public final f.a<String> X() {
            return h3.i.g("pch");
        }

        public final f.a<Long> Y() {
            return h3.i.f("pch");
        }

        public final f.a<Integer> Z() {
            return h3.i.e("phoneNumberStatus");
        }

        public final f.a<String> a() {
            return h3.i.g("accountDisplayId");
        }

        public final f.a<Integer> a0() {
            return h3.i.e("plusBlockRevision");
        }

        public final f.a<Long> b() {
            return h3.i.f("accountId");
        }

        public final f.a<String> b0() {
            return h3.i.g("pnChanged_auth_message");
        }

        public final f.a<Boolean> c() {
            return h3.i.a("agree_adid_terms");
        }

        public final f.a<String> c0() {
            return h3.i.g("profileImage");
        }

        public final f.a<String> d() {
            return h3.i.g("attestation_nonce");
        }

        public final f.a<String> d0() {
            return h3.i.g("profileImageUrl");
        }

        public final f.a<String> e() {
            return h3.i.g("authMethod");
        }

        public final f.a<String> e0() {
            return h3.i.g("rawPhoneNumber");
        }

        public final f.a<Integer> f() {
            return h3.i.e("authRequestRetryTime");
        }

        public final f.a<String> f0() {
            return h3.i.g("requestedPhoneNumbers");
        }

        public final f.a<Boolean> g() {
            return h3.i.a("authentication_at_install");
        }

        public final f.a<Long> g0() {
            return h3.i.f("screenToken");
        }

        public final f.a<String> h() {
            return h3.i.g("authenticationStatus");
        }

        public final f.a<Boolean> h0() {
            return h3.i.a("seenAccountNotice");
        }

        public final f.a<String> i() {
            return h3.i.g("authenticationViewData");
        }

        public final f.a<Boolean> i0() {
            return h3.i.a("seenNewAccountNotice");
        }

        public final f.a<Boolean> j() {
            return h3.i.a("birthdayNotification");
        }

        public final f.a<String> j0() {
            return h3.i.g("signUpPostMessage");
        }

        public final f.a<Integer> k() {
            return h3.i.e("blockRevision");
        }

        public final f.a<Integer> k0() {
            return h3.i.e("signupKaccountInduceInterval");
        }

        public final f.a<Boolean> l() {
            return h3.i.a("cleanup_service_data");
        }

        public final f.a<String> l0() {
            return h3.i.g("signupKaccountUrl");
        }

        public final f.a<String> m() {
            return h3.i.g("contactCountry");
        }

        public final f.a<String> m0() {
            return h3.i.g("signupSession");
        }

        public final f.a<String> n() {
            return h3.i.g("customCountry");
        }

        public final f.a<Long> n0() {
            return h3.i.f("signupShownTimeStamp");
        }

        public final f.a<String> o() {
            return h3.i.g("decoration");
        }

        public final f.a<Boolean> o0() {
            return h3.i.a("simInfoChanged");
        }

        public final f.a<Integer> p() {
            return h3.i.e("dirtiedPhoneNumber");
        }

        public final f.a<String> p0() {
            return h3.i.g("smsRequestToken");
        }

        public final f.a<String> q() {
            return h3.i.g("encrypted_auth_token");
        }

        public final f.a<String> q0() {
            return h3.i.g("statusMessage");
        }

        public final f.a<String> r() {
            return h3.i.g("encrypted_auth_token_v2");
        }

        public final f.a<Long> r0() {
            return h3.i.f("try_restoration_account_id");
        }

        public final f.a<Boolean> s() {
            return h3.i.a("enterReauthentication");
        }

        public final f.a<Long> s0() {
            return h3.i.f("try_restoration_user_id");
        }

        public final f.a<Boolean> t() {
            return h3.i.a("exceed_request_sms");
        }

        public final f.a<String> t0() {
            return h3.i.g("userLocale");
        }

        public final f.a<String> u() {
            return h3.i.g("formattedPstnNumber");
        }

        public final f.a<Integer> u0() {
            return h3.i.e("userType");
        }

        public final f.a<String> v() {
            return h3.i.g("fullAnimatedProfileImageUrl");
        }

        public final f.a<String> v0() {
            return h3.i.g("UUID");
        }

        public final f.a<String> w() {
            return h3.i.g("fullProfileImageUrl");
        }

        public final f.a<Boolean> w0() {
            return h3.i.a("is_datastore_migrated");
        }

        public final f.a<String> x() {
            return h3.i.g("googleAdidPair");
        }

        public final f.a<Boolean> x0() {
            return h3.i.a("isShowModifyVersionAlertOnce");
        }

        public final f.a<String> y() {
            return h3.i.g("hashedAccountId");
        }

        public final f.a<String> z() {
            return h3.i.g("hashedRefreshToken");
        }
    }

    /* JADX INFO: compiled from: UserPreferences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Context, List<? extends f3.a<h3.f>>> {
        public b(Object obj) {
            super(1, obj, j.class, "migrations", "migrations(Landroid/content/Context;)Ljava/util/List;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<f3.a<h3.f>> invoke(Context context) {
            Intrinsics.j(context, "p0");
            return ((j) ((CallableReference) this).receiver).s(context);
        }
    }

    /* JADX INFO: compiled from: UserPreferences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.user.UserPreferences", f = "UserPreferences.kt", l = {105, 106}, m = "removeAllPreferences")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return j.this.u(this);
        }
    }

    /* JADX INFO: compiled from: UserPreferences.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.user.UserPreferences", f = "UserPreferences.kt", l = {114, 115, 116}, m = "removeAuthTokenAndRefreshToken")
    public static final class d extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return j.this.w(this);
        }
    }

    static {
        j jVar = new j();
        C = jVar;
        dataStorable = d.b.P(jVar, "LocalUser_DataStore.pref", jVar.defaultPreferencesCorruptionHandler(new Function1() { // from class: Yq.e
            public final Object invoke(Object obj) {
                return j.h((CorruptionException) obj);
            }
        }), new b(jVar), (M) null, 8, (Object) null);
        dataStore = jVar.m(Kp.c.b(Kp.b.a));
        a aVar = a.a;
        protectedKeySet = A.j(new String[]{"install_referrer", aVar.g().a(), aVar.S().a()});
        account = LazyKt__LazyJVMKt.b(new Function0() { // from class: Yq.f
            public final Object invoke() {
                return j.f();
            }
        });
        auth = LazyKt__LazyJVMKt.b(new Function0() { // from class: Yq.g
            public final Object invoke() {
                return j.g();
            }
        });
        legacyProfile = LazyKt__LazyJVMKt.b(new Function0() { // from class: Yq.h
            public final Object invoke() {
                return j.r();
            }
        });
        etc = LazyKt__LazyJVMKt.b(new Function0() { // from class: Yq.i
            public final Object invoke() {
                return j.i();
            }
        });
        L = 8;
    }

    public static final Yq.a f() {
        return new Yq.a(C.getDataStore());
    }

    public static final Yq.b g() {
        return new Yq.b(C.getDataStore());
    }

    public static final Unit h(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("LocalUser_DataStore.pref has corrupted and then produce emptyPreferences.", corruptionException), null, 2, null);
        return Unit.a;
    }

    public static final Yq.c i() {
        return new Yq.c(C.getDataStore());
    }

    public static final Yq.d r() {
        return new Yq.d(C.getDataStore());
    }

    public d3.b<h3.f> defaultPreferencesCorruptionHandler(Function1<? super CorruptionException, Unit> function1) {
        return d.b.r(this, function1);
    }

    public c3.h<h3.f> getDataStore() {
        return dataStore;
    }

    public final Yq.a j() {
        return (Yq.a) account.getValue();
    }

    public final Yq.b k() {
        return (Yq.b) auth.getValue();
    }

    public final Set<String> l() {
        Set<String> set = protectedKeySet;
        a aVar = a.a;
        return B.n(set, A.j(new String[]{aVar.h().a(), aVar.n().a(), aVar.m().a(), aVar.p().a(), aVar.u().a(), aVar.w().a(), aVar.A().a(), aVar.O().a(), aVar.P().a(), aVar.e0().a(), aVar.Z().a(), aVar.d0().a(), aVar.R().a(), aVar.v0().a(), aVar.m0().a(), aVar.j0().a(), aVar.J().a()}));
    }

    public final c3.h<h3.f> m(Context context) {
        Intrinsics.j(context, "<this>");
        return (c3.h) dataStorable.getValue(context, D[0]);
    }

    public final Yq.c n() {
        return (Yq.c) etc.getValue();
    }

    public final Yq.d o() {
        return (Yq.d) legacyProfile.getValue();
    }

    public final Set<String> p() {
        a aVar = a.a;
        return A.j(new String[]{aVar.q().a(), aVar.Q().a(), aVar.z().a()});
    }

    public ReadOnlyProperty<Context, c3.h<h3.f>> preferencesDataStorable(String str, d3.b<h3.f> bVar, Function1<? super Context, ? extends List<? extends c3.f<h3.f>>> function1, M m) {
        return d.b.O(this, str, bVar, function1, m);
    }

    public final Set<String> q() {
        a aVar = a.a;
        return A.j(new String[]{aVar.D().a(), aVar.C().a(), aVar.m().a(), aVar.n().a(), aVar.X().a(), aVar.S().a(), aVar.v0().a(), aVar.q0().a(), aVar.u0().a(), aVar.d0().a(), aVar.P().a(), aVar.A().a(), aVar.R().a(), aVar.e0().a(), aVar.w().a(), aVar.U().a(), aVar.v().a(), aVar.T().a(), aVar.u().a(), aVar.Z().a(), aVar.G().a(), aVar.F().a(), aVar.I().a(), aVar.b().a(), aVar.y().a(), aVar.a().a(), aVar.c0().a(), aVar.p().a(), aVar.k().a(), aVar.a0().a(), aVar.f0().a(), aVar.V().a(), aVar.t0().a(), aVar.c().a(), aVar.x().a(), aVar.L().a(), aVar.h0().a(), aVar.i0().a(), aVar.K().a(), aVar.g0().a(), aVar.o().a(), aVar.d().a(), aVar.j().a(), aVar.h().a(), aVar.i().a(), aVar.O().a(), aVar.s().a(), aVar.m0().a(), aVar.t().a(), aVar.f().a(), aVar.e().a(), aVar.V().a(), aVar.p0().a(), aVar.B().a(), aVar.b0().a(), aVar.l().a(), aVar.j0().a(), aVar.g().a()});
    }

    public final List<f3.a<h3.f>> s(Context context) {
        Intrinsics.j(context, "context");
        return CollectionsKt.listOf(new f3.a[]{g3.i.a(context, "KakaoTalk.perferences", q()), g3.i.a(context, "KakaoTalk.authorization.preferences", p())});
    }

    public Object t(Set<String> set, Continuation<? super Unit> continuation) {
        return d.b.b0(this, set, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r5.f(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof Yq.j.c
            if (r0 == 0) goto L13
            r0 = r6
            Yq.j$c r0 = (Yq.j.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Yq.j$c r0 = new Yq.j$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r6)
            goto L55
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.b(r6)
            goto L46
        L38:
            kotlin.ResultKt.b(r6)
            java.util.Set<java.lang.String> r6 = Yq.j.protectedKeySet
            r0.E = r4
            java.lang.Object r5 = r5.t(r6, r0)
            if (r5 != r1) goto L46
            goto L54
        L46:
            Kp.b r5 = Kp.b.a
            Rq.b r5 = ry0.C0989d.a(r5)
            r0.E = r3
            java.lang.Object r5 = r5.f(r0)
            if (r5 != r1) goto L55
        L54:
            return r1
        L55:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Yq.j.u(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object v(Continuation<? super Unit> continuation) {
        Object objT = t(l(), continuation);
        return objT == rx0.a.f() ? objT : Unit.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0081, code lost:
    
        if (r6.b(r0) != r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof Yq.j.d
            if (r0 == 0) goto L13
            r0 = r7
            Yq.j$d r0 = (Yq.j.d) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Yq.j$d r0 = new Yq.j$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.b(r7)
            goto L84
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.C
            Yq.j r6 = (Yq.j) r6
            kotlin.ResultKt.b(r7)
            goto L70
        L3f:
            java.lang.Object r6 = r0.C
            Yq.j r6 = (Yq.j) r6
            kotlin.ResultKt.b(r7)
            goto L5d
        L47:
            kotlin.ResultKt.b(r7)
            Yq.a r7 = r6.j()
            Z40.b r7 = r7.e()
            r0.C = r6
            r0.F = r5
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L5d
            goto L83
        L5d:
            Yq.a r7 = r6.j()
            Z40.a r7 = r7.i()
            r0.C = r6
            r0.F = r4
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L70
            goto L83
        L70:
            Yq.a r6 = r6.j()
            Z40.b r6 = r6.f()
            r7 = 0
            r0.C = r7
            r0.F = r3
            java.lang.Object r6 = r6.b(r0)
            if (r6 != r1) goto L84
        L83:
            return r1
        L84:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Yq.j.w(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object x(Function1<? super d.c, Unit> function1, Continuation<? super Unit> continuation) {
        return d.b.l0(this, function1, continuation);
    }
}
