package Vq;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import com.kakao.talk.core.exception.NonCrashLogException;
import h3.f;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import r50.d;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.M;

/* JADX INFO: compiled from: LinkifyPreferences.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016R!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b \u0010\u0016R!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010\u0016R!\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u0014\u001a\u0004\b'\u0010(R!\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u0014\u001a\u0004\b,\u0010\u0016¨\u0006/"}, d2 = {"LVq/i;", "Lr50/d;", "<init>", "()V", "Landroid/content/Context;", "Lc3/h;", "Lh3/f;", "E", "Lkotlin/properties/ReadOnlyProperty;", "l", "(Landroid/content/Context;)Lc3/h;", "dataStore", "F", "Lc3/h;", "getDataStore", "()Lc3/h;", "getDataStore$annotations", "LZ40/a;", "", "G", "Lkotlin/Lazy;", "r", "()LZ40/a;", "revision", "", "H", "m", "events", "I", "p", "keywords", "J", "o", "ignoreKeywords", "K", "q", "properties", "LZ40/b;", "L", "n", "()LZ40/b;", "experiment", "", "M", "t", "isMigrated", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i implements r50.d {
    public static final i C;
    public static final /* synthetic */ KProperty<Object>[] D = {Reflection.m(new PropertyReference2Impl(i.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final ReadOnlyProperty dataStore;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final c3.h<h3.f> dataStore;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final Lazy revision;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public static final Lazy events;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public static final Lazy keywords;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Lazy ignoreKeywords;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final Lazy properties;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Lazy experiment;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public static final Lazy isMigrated;
    public static final int N;

    /* JADX INFO: compiled from: LinkifyPreferences.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00048F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0017"}, d2 = {"LVq/i$a;", "", "<init>", "()V", "Lh3/f$a;", "", "f", "()Lh3/f$a;", "linkifyRevision", "", "a", "linkifyEventList", "d", "linkifyKeywordList", "c", "linkifyIgnoreKeywordList", "e", "linkifyProperties", "b", "linkifyExperiment", "", "g", "isMigrated", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static final a a = new a();

        public final f.a<String> a() {
            return h3.i.g("linkify_event_list");
        }

        public final f.a<String> b() {
            return h3.i.g("linkify_experiment");
        }

        public final f.a<String> c() {
            return h3.i.g("linkify_ignore_keyword_list");
        }

        public final f.a<String> d() {
            return h3.i.g("linkify_keyword_list");
        }

        public final f.a<String> e() {
            return h3.i.g("linkify_properties");
        }

        public final f.a<Long> f() {
            return h3.i.f("linkify_revision");
        }

        public final f.a<Boolean> g() {
            return h3.i.a("is_migrated_from_talk_preferences");
        }
    }

    static {
        i iVar = new i();
        C = iVar;
        dataStore = d.b.P(iVar, "Linkify_DataStore.pref", iVar.defaultPreferencesCorruptionHandler(new Function1() { // from class: Vq.a
            public final Object invoke(Object obj) {
                return i.i((CorruptionException) obj);
            }
        }), (Function1) null, (M) null, 12, (Object) null);
        dataStore = iVar.l(Kp.c.b(Kp.b.a));
        revision = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vq.b
            public final Object invoke() {
                return i.x();
            }
        });
        events = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vq.c
            public final Object invoke() {
                return i.j();
            }
        });
        keywords = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vq.d
            public final Object invoke() {
                return i.v();
            }
        });
        ignoreKeywords = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vq.e
            public final Object invoke() {
                return i.s();
            }
        });
        properties = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vq.f
            public final Object invoke() {
                return i.w();
            }
        });
        experiment = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vq.g
            public final Object invoke() {
                return i.k();
            }
        });
        isMigrated = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vq.h
            public final Object invoke() {
                return i.u();
            }
        });
        N = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        InterfaceC1569i.a.a(C1560c.a.j(), new NonCrashLogException("Linkify_DataStore.pref has corrupted and then produce emptyPreferences.", corruptionException), null, 2, null);
        return Unit.a;
    }

    public static final Z40.a j() {
        return Z40.d.l(C.getDataStore(), a.a.a(), "");
    }

    public static final Z40.b k() {
        return Z40.d.m(C.getDataStore(), a.a.b());
    }

    private final c3.h<h3.f> l(Context context) {
        return (c3.h) dataStore.getValue(context, D[0]);
    }

    public static final Z40.a s() {
        return Z40.d.l(C.getDataStore(), a.a.c(), "");
    }

    public static final Z40.a u() {
        return Z40.d.a(C.getDataStore(), a.a.g(), false);
    }

    public static final Z40.a v() {
        return Z40.d.l(C.getDataStore(), a.a.d(), "");
    }

    public static final Z40.a w() {
        return Z40.d.l(C.getDataStore(), a.a.e(), "");
    }

    public static final Z40.a x() {
        return Z40.d.j(C.getDataStore(), a.a.f(), 0L);
    }

    public d3.b<h3.f> defaultPreferencesCorruptionHandler(Function1<? super CorruptionException, Unit> function1) {
        return d.b.r(this, function1);
    }

    public c3.h<h3.f> getDataStore() {
        return dataStore;
    }

    public final Z40.a<String> m() {
        return (Z40.a) events.getValue();
    }

    public final Z40.b<String> n() {
        return (Z40.b) experiment.getValue();
    }

    public final Z40.a<String> o() {
        return (Z40.a) ignoreKeywords.getValue();
    }

    public final Z40.a<String> p() {
        return (Z40.a) keywords.getValue();
    }

    public ReadOnlyProperty<Context, c3.h<h3.f>> preferencesDataStorable(String str, d3.b<h3.f> bVar, Function1<? super Context, ? extends List<? extends c3.f<h3.f>>> function1, M m) {
        return d.b.O(this, str, bVar, function1, m);
    }

    public final Z40.a<String> q() {
        return (Z40.a) properties.getValue();
    }

    public final Z40.a<Long> r() {
        return (Z40.a) revision.getValue();
    }

    public final Z40.a<Boolean> t() {
        return (Z40.a) isMigrated.getValue();
    }
}
