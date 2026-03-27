package ry0;

import HU.f;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.A;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import yM.t;
import z5.Column;
import z5.g;

/* JADX INFO: compiled from: SecondaryMigrations.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b\u009d\u0001\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010#\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010%\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0013R\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010)\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u0014\u0010+\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0013R\u0014\u0010-\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001cR\u0014\u0010/\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0013R\u0014\u00101\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u001cR\u0014\u00103\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0013R\u0014\u00105\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001cR\u0014\u00107\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0013R\u0014\u00109\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010\u001cR\u0014\u0010;\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010\u001cR\u0014\u0010=\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010\u001cR\u0014\u0010?\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010\u001cR\u0014\u0010A\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010\u001cR\u0014\u0010C\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010\u001cR\u0014\u0010E\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010\u001cR\u0014\u0010G\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010\u001cR\u0014\u0010I\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010\u001cR\u0014\u0010K\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010\u001cR\u0014\u0010M\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0013R\u0014\u0010O\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\u001cR\u0014\u0010Q\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010\u001cR\u0014\u0010S\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010\u001cR\u0014\u0010U\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010\u001cR\u0014\u0010W\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010\u001cR\u0014\u0010Y\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010\u001cR\u0014\u0010[\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010\u001cR\u0014\u0010]\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010\u001cR\u0014\u0010_\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010\u001cR\u0014\u0010a\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010\u001cR\u0014\u0010c\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010\u001cR\u0014\u0010e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0013R\u0014\u0010g\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010\u001cR\u0014\u0010i\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010\u001cR\u0014\u0010k\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010\u001cR\u0014\u0010m\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010\u001cR\u0014\u0010o\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010\u001cR\u0014\u0010q\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010\u001cR\u0014\u0010s\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010\u001cR\u0014\u0010u\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010\u001cR\u0014\u0010w\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010\u001cR\u0014\u0010y\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010\u001cR\u0014\u0010{\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010\u001cR\u0014\u0010}\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010\u001cR\u0014\u0010\u007f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u001cR\u0016\u0010\u0081\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u001cR\u0016\u0010\u0083\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u001cR\u0016\u0010\u0085\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\u001cR\u0016\u0010\u0087\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u001cR\u0016\u0010\u0089\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\u001cR\u0016\u0010\u008b\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010\u001cR\u0016\u0010\u008d\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\u001cR\u0016\u0010\u008f\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\u001cR\u0016\u0010\u0091\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010\u001cR\u0016\u0010\u0093\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\u001cR\u0016\u0010\u0095\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010\u001cR\u0016\u0010\u0097\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010\u001cR\u0016\u0010\u0099\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010\u001cR\u0016\u0010\u009b\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010\u001cR\u0016\u0010\u009d\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010\u001cR\u0016\u0010\u009f\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010\u001cR\u0016\u0010¡\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010\u001cR\u0016\u0010£\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¢\u0001\u0010\u001cR\u0016\u0010¥\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¤\u0001\u0010\u001cR\u0016\u0010§\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010\u001cR\u0016\u0010©\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¨\u0001\u0010\u001cR\u0016\u0010«\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bª\u0001\u0010\u001cR\u0016\u0010\u00ad\u0001\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¬\u0001\u0010\u001c¨\u0006®\u0001"}, d2 = {"LYr/q2;", "", "<init>", "()V", "Lz5/g;", "database", "", "B1", "(Lz5/g;)V", "Landroid/content/Context;", "context", "", "masterDatabaseName", "", "Lt5/b;", "C1", "(Landroid/content/Context;Ljava/lang/String;)[Lt5/b;", "LYr/B;", "b", "LYr/B;", "MIGRATION_1_2", "c", "MIGRATION_2_3", "d", "MIGRATION_4_5", "e", "MIGRATION_5_6", "f", "Lt5/b;", "MIGRATION_6_7", "g", "MIGRATION_7_8", "h", "MIGRATION_8_9", "i", "MIGRATION_9_10", "j", "MIGRATION_10_11", "k", "MIGRATION_11_12", "l", "MIGRATION_12_13", "m", "MIGRATION_13_14", "n", "MIGRATION_14_15", "o", "MIGRATION_15_16", "p", "MIGRATION_16_17", "q", "MIGRATION_17_18", "r", "MIGRATION_18_19", "s", "MIGRATION_19_20", "t", "MIGRATION_20_21", "u", "MIGRATION_21_22", "v", "MIGRATION_22_23", "w", "MIGRATION_23_24", "x", "MIGRATION_24_25", "y", "MIGRATION_25_26", "z", "MIGRATION_26_27", "A", "MIGRATION_27_28", "B", "MIGRATION_28_29", "C", "MIGRATION_29_30", "D", "MIGRATION_30_31", "E", "MIGRATION_31_32", "F", "MIGRATION_32_33", "G", "MIGRATION_33_34", "H", "MIGRATION_34_35", "I", "MIGRATION_35_36", "J", "MIGRATION_36_37", "K", "MIGRATION_37_38", "L", "MIGRATION_38_39", "M", "MIGRATION_39_40", "N", "MIGRATION_40_41", "O", "MIGRATION_41_42", "P", "MIGRATION_42_43", "Q", "MIGRATION_43_44", "R", "MIGRATION_44_45", "S", "MIGRATION_45_46", "T", "MIGRATION_46_47", "U", "MIGRATION_47_48", "V", "MIGRATION_48_49", "W", "MIGRATION_49_50", "X", "MIGRATION_50_51", "Y", "MIGRATION_51_52", "Z", "MIGRATION_52_53", "a0", "MIGRATION_53_54", "b0", "MIGRATION_54_55", "c0", "MIGRATION_55_56", "d0", "MIGRATION_56_57", "e0", "MIGRATION_57_58", "f0", "MIGRATION_58_59", "g0", "MIGRATION_59_60", "h0", "MIGRATION_60_61", "i0", "MIGRATION_61_62", "j0", "MIGRATION_62_63", "k0", "MIGRATION_63_64", "l0", "MIGRATION_64_65", "m0", "MIGRATION_65_66", "n0", "MIGRATION_66_67", "o0", "MIGRATION_67_68", "p0", "MIGRATION_68_69", "q0", "MIGRATION_69_70", "r0", "MIGRATION_70_71", "s0", "MIGRATION_71_72", "t0", "MIGRATION_72_73", "u0", "MIGRATION_73_74", "v0", "MIGRATION_74_75", "w0", "MIGRATION_75_76", "x0", "MIGRATION_76_77", "y0", "MIGRATION_77_78", "z0", "MIGRATION_78_79", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class q2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final t5.b MIGRATION_27_28;
    public static final int A0;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final t5.b MIGRATION_28_29;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public static final t5.b MIGRATION_29_30;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final C1403B MIGRATION_30_31;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final t5.b MIGRATION_31_32;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final t5.b MIGRATION_32_33;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final t5.b MIGRATION_33_34;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public static final t5.b MIGRATION_34_35;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public static final t5.b MIGRATION_35_36;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final t5.b MIGRATION_36_37;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final t5.b MIGRATION_37_38;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final t5.b MIGRATION_38_39;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public static final t5.b MIGRATION_39_40;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public static final t5.b MIGRATION_40_41;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public static final t5.b MIGRATION_41_42;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public static final C1403B MIGRATION_42_43;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public static final t5.b MIGRATION_43_44;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public static final t5.b MIGRATION_44_45;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public static final t5.b MIGRATION_45_46;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public static final t5.b MIGRATION_46_47;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public static final t5.b MIGRATION_47_48;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public static final t5.b MIGRATION_48_49;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public static final t5.b MIGRATION_49_50;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public static final t5.b MIGRATION_50_51;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final t5.b MIGRATION_51_52;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public static final t5.b MIGRATION_52_53;
    public static final q2 a;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_53_54;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final C1403B MIGRATION_1_2;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_54_55;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final C1403B MIGRATION_2_3;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_55_56;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final C1403B MIGRATION_4_5;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_56_57;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final C1403B MIGRATION_5_6;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_57_58;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final t5.b MIGRATION_6_7;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_58_59;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final t5.b MIGRATION_7_8;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_59_60;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final t5.b MIGRATION_8_9;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_60_61;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final t5.b MIGRATION_9_10;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_61_62;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final C1403B MIGRATION_10_11;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_62_63;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final t5.b MIGRATION_11_12;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_63_64;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final t5.b MIGRATION_12_13;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_64_65;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final C1403B MIGRATION_13_14;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_65_66;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final t5.b MIGRATION_14_15;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_66_67;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final C1403B MIGRATION_15_16;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_67_68;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final t5.b MIGRATION_16_17;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_68_69;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final C1403B MIGRATION_17_18;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_69_70;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final t5.b MIGRATION_18_19;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_70_71;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public static final C1403B MIGRATION_19_20;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_71_72;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final t5.b MIGRATION_20_21;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_72_73;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final t5.b MIGRATION_21_22;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_73_74;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public static final t5.b MIGRATION_22_23;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_74_75;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public static final t5.b MIGRATION_23_24;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_75_76;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public static final t5.b MIGRATION_24_25;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_76_77;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public static final t5.b MIGRATION_25_26;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_77_78;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final t5.b MIGRATION_26_27;

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    public static final t5.b MIGRATION_78_79;

    /* JADX INFO: compiled from: SecondaryMigrations.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<g, Unit> {
        public a(Object obj) {
            super(1, obj, q2.class, "createTablesFromMaster3Between7", "createTablesFromMaster3Between7(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", 0);
        }

        public final void a(g gVar) {
            Intrinsics.j(gVar, "p0");
            ((q2) ((CallableReference) this).receiver).B1(gVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: SecondaryMigrations.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LYr/q2$b;", "Lt5/b;", "Landroid/content/Context;", "context", "", "masterDatabaseName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Lz5/g;", "database", "", "a", "(Lz5/g;)V", "c", "Landroid/content/Context;", "d", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b extends t5.b {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String masterDatabaseName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, String str) {
            super(3, 4);
            Intrinsics.j(context, "context");
            Intrinsics.j(str, "masterDatabaseName");
            this.context = context;
            this.masterDatabaseName = str;
        }

        public void a(g database) {
            Intrinsics.j(database, "database");
            File databasePath = this.context.getDatabasePath(this.masterDatabaseName);
            if (!databasePath.exists()) {
                throw new SQLiteException("Master database not exists.");
            }
            database.q3(((t5.b) this).a);
            database.D2();
            database.P2();
            database.j2("ATTACH DATABASE '" + databasePath.getAbsolutePath() + "' AS master");
            database.M();
            try {
                q2.a.B1(database);
                Long lValueOf = Long.valueOf(database.x3("PRAGMA master.user_version").Q0());
                if (lValueOf.longValue() >= 85) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    throw new SQLException("Master database version must be at least 85. current version: " + lValueOf.longValue());
                }
                String str = "master.";
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                if (database.x3("SELECT count(*) FROM " + str + "sqlite_master WHERE type = 'table' AND name = 'friends'").Q0() > 0) {
                    database.j2("INSERT INTO main.friends (_id, contact_id, id, type, uuid, phone_number, raw_phone_number, name, phonetic_name, profile_image_url, full_profile_image_url, original_profile_image_url, status_message, chat_id, brand_new, blocked, favorite, position, v, board_v, ext, nick_name, user_type, story_user_id, account_id, linked_services, hidden, member_type, involved_chat_ids, contact_name, enc, created_at, new_badge_updated_at, new_badge_seen_at) SELECT _id, contact_id, id, type, uuid, phone_number, raw_phone_number, name, phonetic_name, profile_image_url, full_profile_image_url, original_profile_image_url, status_message, chat_id, brand_new, blocked, favorite, position, v, board_v, ext, nick_name, user_type, story_user_id, account_id, linked_services, hidden, member_type, involved_chat_ids, contact_name, enc, created_at, new_badge_updated_at, new_badge_seen_at FROM master.friends");
                    database.j2("DROP TABLE IF EXISTS master.friends");
                }
                String str3 = "master.";
                if (str3 != null) {
                    str2 = str3;
                }
                if (database.x3("SELECT count(*) FROM " + str2 + "sqlite_master WHERE type = 'table' AND name = 'recently_emoticons'").Q0() > 0) {
                    database.j2("INSERT INTO main.recently_emoticons (emoticon_id, last_used_at, count_used, v, item_id) SELECT emoticon_id, last_used_at, count_used, v, item_id FROM master.recently_emoticons");
                    database.j2("DROP TABLE IF EXISTS master.recently_emoticons");
                }
                database.j2("DROP TABLE IF EXISTS master.track_logs");
                database.j2("DROP TABLE IF EXISTS master.item");
                database.j2("DROP TABLE IF EXISTS master.item_resource");
                database.j2("DROP TABLE IF EXISTS master.wifi_cache");
                database.j2("DROP TABLE IF EXISTS master.wifi_cache_bssid");
                database.j2("DROP TABLE IF EXISTS master.friend_board_contents");
                database.q3(((t5.b) this).b);
                database.D2();
                database.P2();
                database.j2("DETACH DATABASE master");
                database.M();
            } catch (Throwable th) {
                database.P2();
                database.j2("DETACH DATABASE master");
                database.M();
                throw th;
            }
        }
    }

    static {
        q2 q2Var = new q2();
        a = q2Var;
        MIGRATION_1_2 = new C1403B(1, 2);
        MIGRATION_2_3 = new C1403B(2, 3);
        MIGRATION_4_5 = new C1403B(4, 5);
        MIGRATION_5_6 = new C1403B(5, 6);
        MIGRATION_6_7 = C1400A.a(6, 7, new a(q2Var));
        MIGRATION_7_8 = C1400A.a(7, 8, new Function1() { // from class: Yr.d1
            public final Object invoke(Object obj) {
                return q2.x1((g) obj);
            }
        });
        MIGRATION_8_9 = C1400A.a(8, 9, new Function1() { // from class: Yr.f1
            public final Object invoke(Object obj) {
                return q2.y1((g) obj);
            }
        });
        MIGRATION_9_10 = C1400A.a(9, 10, new Function1() { // from class: Yr.r1
            public final Object invoke(Object obj) {
                return q2.z1((g) obj);
            }
        });
        MIGRATION_10_11 = new C1403B(10, 11);
        MIGRATION_11_12 = C1400A.a(11, 12, new Function1() { // from class: Yr.D1
            public final Object invoke(Object obj) {
                return q2.n0((g) obj);
            }
        });
        MIGRATION_12_13 = C1400A.a(12, 13, new Function1() { // from class: Yr.P1
            public final Object invoke(Object obj) {
                return q2.o0((g) obj);
            }
        });
        MIGRATION_13_14 = new C1403B(13, 14);
        MIGRATION_14_15 = C1400A.a(14, 15, new Function1() { // from class: Yr.b2
            public final Object invoke(Object obj) {
                return q2.p0((g) obj);
            }
        });
        MIGRATION_15_16 = new C1403B(15, 16);
        MIGRATION_16_17 = C1400A.a(16, 17, new Function1() { // from class: Yr.i2
            public final Object invoke(Object obj) {
                return q2.q0((g) obj);
            }
        });
        MIGRATION_17_18 = new C1403B(17, 18);
        MIGRATION_18_19 = C1400A.a(18, 19, new Function1() { // from class: Yr.j2
            public final Object invoke(Object obj) {
                return q2.r0((g) obj);
            }
        });
        MIGRATION_19_20 = new C1403B(19, 20);
        MIGRATION_20_21 = C1400A.a(20, 21, new Function1() { // from class: Yr.k2
            public final Object invoke(Object obj) {
                return q2.s0((g) obj);
            }
        });
        MIGRATION_21_22 = C1400A.a(21, 22, new Function1() { // from class: Yr.l2
            public final Object invoke(Object obj) {
                return q2.t0((g) obj);
            }
        });
        MIGRATION_22_23 = C1400A.a(22, 23, new Function1() { // from class: Yr.o1
            public final Object invoke(Object obj) {
                return q2.u0((g) obj);
            }
        });
        MIGRATION_23_24 = C1400A.a(23, 24, new Function1() { // from class: Yr.z1
            public final Object invoke(Object obj) {
                return q2.v0((g) obj);
            }
        });
        MIGRATION_24_25 = C1400A.a(24, 25, new Function1() { // from class: Yr.K1
            public final Object invoke(Object obj) {
                return q2.w0((g) obj);
            }
        });
        MIGRATION_25_26 = C1400A.a(25, 26, new Function1() { // from class: Yr.V1
            public final Object invoke(Object obj) {
                return q2.x0((g) obj);
            }
        });
        MIGRATION_26_27 = C1400A.a(26, 27, new Function1() { // from class: Yr.g2
            public final Object invoke(Object obj) {
                return q2.y0((g) obj);
            }
        });
        MIGRATION_27_28 = C1400A.a(27, 28, new Function1() { // from class: Yr.m2
            public final Object invoke(Object obj) {
                return q2.z0((g) obj);
            }
        });
        MIGRATION_28_29 = C1400A.a(28, 29, new Function1() { // from class: Yr.n2
            public final Object invoke(Object obj) {
                return q2.A0((g) obj);
            }
        });
        MIGRATION_29_30 = C1400A.a(29, 30, new Function1() { // from class: Yr.o2
            public final Object invoke(Object obj) {
                return q2.B0((g) obj);
            }
        });
        MIGRATION_30_31 = new C1403B(30, 31);
        MIGRATION_31_32 = C1400A.a(31, 32, new Function1() { // from class: Yr.p2
            public final Object invoke(Object obj) {
                return q2.C0((g) obj);
            }
        });
        MIGRATION_32_33 = C1400A.a(32, 33, new Function1() { // from class: Yr.e1
            public final Object invoke(Object obj) {
                return q2.D0((g) obj);
            }
        });
        MIGRATION_33_34 = C1400A.a(33, 34, new Function1() { // from class: Yr.g1
            public final Object invoke(Object obj) {
                return q2.E0((g) obj);
            }
        });
        MIGRATION_34_35 = C1400A.a(34, 35, new Function1() { // from class: Yr.h1
            public final Object invoke(Object obj) {
                return q2.F0((g) obj);
            }
        });
        MIGRATION_35_36 = C1400A.a(35, 36, new Function1() { // from class: Yr.i1
            public final Object invoke(Object obj) {
                return q2.G0((g) obj);
            }
        });
        MIGRATION_36_37 = C1400A.a(36, 37, new Function1() { // from class: Yr.j1
            public final Object invoke(Object obj) {
                return q2.H0((g) obj);
            }
        });
        MIGRATION_37_38 = C1400A.a(37, 38, new Function1() { // from class: Yr.k1
            public final Object invoke(Object obj) {
                return q2.I0((g) obj);
            }
        });
        MIGRATION_38_39 = C1400A.a(38, 39, new Function1() { // from class: Yr.l1
            public final Object invoke(Object obj) {
                return q2.J0((g) obj);
            }
        });
        MIGRATION_39_40 = C1400A.a(39, 40, new Function1() { // from class: Yr.m1
            public final Object invoke(Object obj) {
                return q2.K0((g) obj);
            }
        });
        MIGRATION_40_41 = C1400A.a(40, 41, new Function1() { // from class: Yr.n1
            public final Object invoke(Object obj) {
                return q2.L0((g) obj);
            }
        });
        MIGRATION_41_42 = C1400A.a(41, 42, new Function1() { // from class: Yr.p1
            public final Object invoke(Object obj) {
                return q2.M0((g) obj);
            }
        });
        MIGRATION_42_43 = new C1403B(42, 43);
        MIGRATION_43_44 = C1400A.a(43, 44, new Function1() { // from class: Yr.q1
            public final Object invoke(Object obj) {
                return q2.N0((g) obj);
            }
        });
        MIGRATION_44_45 = C1400A.a(44, 45, new Function1() { // from class: Yr.s1
            public final Object invoke(Object obj) {
                return q2.O0((g) obj);
            }
        });
        MIGRATION_45_46 = C1400A.a(45, 46, new Function1() { // from class: Yr.t1
            public final Object invoke(Object obj) {
                return q2.P0((g) obj);
            }
        });
        MIGRATION_46_47 = C1400A.a(46, 47, new Function1() { // from class: Yr.u1
            public final Object invoke(Object obj) {
                return q2.Q0((g) obj);
            }
        });
        MIGRATION_47_48 = C1400A.a(47, 48, new Function1() { // from class: Yr.v1
            public final Object invoke(Object obj) {
                return q2.R0((g) obj);
            }
        });
        MIGRATION_48_49 = C1400A.a(48, 49, new Function1() { // from class: Yr.w1
            public final Object invoke(Object obj) {
                return q2.S0((g) obj);
            }
        });
        MIGRATION_49_50 = C1400A.a(49, 50, new Function1() { // from class: Yr.x1
            public final Object invoke(Object obj) {
                return q2.T0((g) obj);
            }
        });
        MIGRATION_50_51 = C1400A.a(50, 51, new Function1() { // from class: Yr.y1
            public final Object invoke(Object obj) {
                return q2.U0((g) obj);
            }
        });
        MIGRATION_51_52 = C1400A.a(51, 52, new Function1() { // from class: Yr.A1
            public final Object invoke(Object obj) {
                return q2.V0((g) obj);
            }
        });
        MIGRATION_52_53 = C1400A.a(52, 53, new Function1() { // from class: Yr.B1
            public final Object invoke(Object obj) {
                return q2.W0((g) obj);
            }
        });
        MIGRATION_53_54 = C1400A.a(53, 54, new Function1() { // from class: Yr.C1
            public final Object invoke(Object obj) {
                return q2.X0((g) obj);
            }
        });
        MIGRATION_54_55 = C1400A.a(54, 55, new Function1() { // from class: Yr.E1
            public final Object invoke(Object obj) {
                return q2.Y0((g) obj);
            }
        });
        MIGRATION_55_56 = C1400A.a(55, 56, new Function1() { // from class: Yr.F1
            public final Object invoke(Object obj) {
                return q2.Z0((g) obj);
            }
        });
        MIGRATION_56_57 = C1400A.a(56, 57, new Function1() { // from class: Yr.G1
            public final Object invoke(Object obj) {
                return q2.a1((g) obj);
            }
        });
        MIGRATION_57_58 = C1400A.a(57, 58, new Function1() { // from class: Yr.H1
            public final Object invoke(Object obj) {
                return q2.b1((g) obj);
            }
        });
        MIGRATION_58_59 = C1400A.a(58, 59, new Function1() { // from class: Yr.I1
            public final Object invoke(Object obj) {
                return q2.c1((g) obj);
            }
        });
        MIGRATION_59_60 = C1400A.a(59, 60, new Function1() { // from class: Yr.J1
            public final Object invoke(Object obj) {
                return q2.d1((g) obj);
            }
        });
        MIGRATION_60_61 = C1400A.a(60, 61, new Function1() { // from class: Yr.L1
            public final Object invoke(Object obj) {
                return q2.e1((g) obj);
            }
        });
        MIGRATION_61_62 = C1400A.a(61, 62, new Function1() { // from class: Yr.M1
            public final Object invoke(Object obj) {
                return q2.f1((g) obj);
            }
        });
        MIGRATION_62_63 = C1400A.a(62, 63, new Function1() { // from class: Yr.N1
            public final Object invoke(Object obj) {
                return q2.g1((g) obj);
            }
        });
        MIGRATION_63_64 = C1400A.a(63, 64, new Function1() { // from class: Yr.O1
            public final Object invoke(Object obj) {
                return q2.h1((g) obj);
            }
        });
        MIGRATION_64_65 = C1400A.a(64, 65, new Function1() { // from class: Yr.Q1
            public final Object invoke(Object obj) {
                return q2.i1((g) obj);
            }
        });
        MIGRATION_65_66 = C1400A.a(65, 66, new Function1() { // from class: Yr.R1
            public final Object invoke(Object obj) {
                return q2.j1((g) obj);
            }
        });
        MIGRATION_66_67 = C1400A.a(66, 67, new Function1() { // from class: Yr.S1
            public final Object invoke(Object obj) {
                return q2.k1((g) obj);
            }
        });
        MIGRATION_67_68 = C1400A.a(67, 68, new Function1() { // from class: Yr.T1
            public final Object invoke(Object obj) {
                return q2.l1((g) obj);
            }
        });
        MIGRATION_68_69 = C1400A.a(68, 69, new Function1() { // from class: Yr.U1
            public final Object invoke(Object obj) {
                return q2.m1((g) obj);
            }
        });
        MIGRATION_69_70 = C1400A.a(69, 70, new Function1() { // from class: Yr.W1
            public final Object invoke(Object obj) {
                return q2.n1((g) obj);
            }
        });
        MIGRATION_70_71 = C1400A.a(70, 71, new Function1() { // from class: Yr.X1
            public final Object invoke(Object obj) {
                return q2.o1((g) obj);
            }
        });
        MIGRATION_71_72 = C1400A.a(71, 72, new Function1() { // from class: Yr.Y1
            public final Object invoke(Object obj) {
                return q2.p1((g) obj);
            }
        });
        MIGRATION_72_73 = C1400A.a(72, 73, new Function1() { // from class: Yr.Z1
            public final Object invoke(Object obj) {
                return q2.q1((g) obj);
            }
        });
        MIGRATION_73_74 = C1400A.a(73, 74, new Function1() { // from class: Yr.a2
            public final Object invoke(Object obj) {
                return q2.r1((g) obj);
            }
        });
        MIGRATION_74_75 = C1400A.a(74, 75, new Function1() { // from class: Yr.c2
            public final Object invoke(Object obj) {
                return q2.s1((g) obj);
            }
        });
        MIGRATION_75_76 = C1400A.a(75, 76, new Function1() { // from class: Yr.d2
            public final Object invoke(Object obj) {
                return q2.t1((g) obj);
            }
        });
        MIGRATION_76_77 = C1400A.a(76, 77, new Function1() { // from class: Yr.e2
            public final Object invoke(Object obj) {
                return q2.u1((g) obj);
            }
        });
        MIGRATION_77_78 = C1400A.a(77, 78, new Function1() { // from class: Yr.f2
            public final Object invoke(Object obj) {
                return q2.v1((g) obj);
            }
        });
        MIGRATION_78_79 = C1400A.a(78, 79, new Function1() { // from class: Yr.h2
            public final Object invoke(Object obj) {
                return q2.w1((g) obj);
            }
        });
        A0 = 8;
    }

    public static final Unit A0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD suspended INTEGER NOT NULL DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "suspended")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit B0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        if (gVar.getVersion() <= 26) {
            gVar.j2("DELETE FROM friends WHERE type = 9");
        }
        return Unit.a;
    }

    public static final Unit C0(g gVar) {
        Column column;
        Column column2;
        Column column3;
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS friends_board_contents");
        gVar.j2("DROP TABLE IF EXISTS time_spent_logs");
        gVar.j2("DROP TABLE IF EXISTS track_logs");
        gVar.j2("DROP TABLE IF EXISTS wifi_cache");
        gVar.j2("DROP TABLE IF EXISTS wifi_cache_bssid");
        gVar.j2("DROP TABLE IF EXISTS cover_feeds");
        gVar.j2("DROP TABLE IF EXISTS channel_history");
        gVar.j2("DROP TABLE IF EXISTS channel_cards");
        gVar.j2("DROP TABLE IF EXISTS schema_migrations");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD purged INTEGER NOT NULL DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "purged")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(friends)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE friends ADD status_action_token INTEGER");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "status_action_token")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                cursorX3 = gVar.X3("PRAGMA table_info(friends)");
                try {
                    int columnIndex3 = cursorX3.getColumnIndex("name");
                    while (true) {
                        if (!cursorX3.moveToNext()) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            gVar.j2("ALTER TABLE friends ADD suspended INTEGER NOT NULL DEFAULT 0");
                            break;
                        }
                        if (Intrinsics.e(cursorX3.getString(columnIndex3), "suspended")) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            break;
                        }
                    }
                    gVar.j2("DROP INDEX IF EXISTS friends_index1");
                    gVar.j2("DROP INDEX IF EXISTS friends_index2");
                    gVar.j2("DROP INDEX IF EXISTS friends_index3");
                    gVar.j2("DROP INDEX IF EXISTS friends_index4");
                    gVar.j2("DROP INDEX IF EXISTS friends_index5");
                    gVar.j2("DROP INDEX IF EXISTS friends_index6");
                    gVar.j2("DROP INDEX IF EXISTS friends_index7");
                    gVar.j2("ALTER TABLE friends RENAME TO friends_old");
                    gVar.j2("CREATE TABLE friends (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    contact_id INTEGER,\n    id INTEGER,\n    type INTEGER NOT NULL,\n    uuid TEXT,\n    phone_number TEXT NOT NULL,\n    raw_phone_number TEXT,\n    name TEXT NOT NULL,\n    phonetic_name TEXT,\n    profile_image_url TEXT,\n    full_profile_image_url TEXT,\n    original_profile_image_url TEXT,\n    status_message TEXT,\n    chat_id INTEGER NOT NULL,\n    brand_new INTEGER NOT NULL,\n    blocked INTEGER NOT NULL,\n    favorite INTEGER NOT NULL,\n    position INTEGER NOT NULL,\n    v TEXT,\n    board_v TEXT,\n    ext TEXT,\n    nick_name TEXT,\n    user_type INTEGER NOT NULL,\n    story_user_id INTEGER,\n    account_id INTEGER,\n    linked_services TEXT,\n    hidden INTEGER NOT NULL,\n    purged INTEGER DEFAULT 0 NOT NULL,\n    suspended INTEGER DEFAULT 0 NOT NULL,\n    member_type INTEGER DEFAULT 0 NOT NULL,\n    involved_chat_ids TEXT,\n    contact_name TEXT,\n    enc INTEGER,\n    created_at INTEGER,\n    new_badge_updated_at INTEGER,\n    new_badge_seen_at INTEGER,\n    status_action_token INTEGER DEFAULT 0\n)");
                    gVar.j2("CREATE UNIQUE INDEX friends_index1 ON friends(id)");
                    gVar.j2("CREATE INDEX friends_index2 ON friends(name)");
                    gVar.j2("CREATE INDEX friends_index3 ON friends(phone_number)");
                    gVar.j2("CREATE INDEX friends_index4 ON friends(contact_id)");
                    gVar.j2("CREATE INDEX friends_index5 ON friends(brand_new)");
                    gVar.j2("CREATE INDEX friends_index6 ON friends(position)");
                    gVar.j2("CREATE INDEX friends_index7 ON friends(member_type)");
                    gVar.j2("INSERT OR REPLACE INTO friends (_id, contact_id, id, type, uuid, phone_number, raw_phone_number, name, phonetic_name, profile_image_url, full_profile_image_url, original_profile_image_url, status_message, chat_id, brand_new, blocked, favorite, position, v, board_v, ext, nick_name, user_type, story_user_id, account_id, linked_services, hidden, purged, suspended, member_type, involved_chat_ids, contact_name, enc, created_at, new_badge_updated_at, new_badge_seen_at, status_action_token) SELECT _id, contact_id, id, type, uuid, phone_number, raw_phone_number, name, phonetic_name, profile_image_url, full_profile_image_url, original_profile_image_url, status_message, chat_id, brand_new, blocked, favorite, position, v, board_v, ext, nick_name, user_type, story_user_id, account_id, linked_services, hidden, purged, suspended, member_type, involved_chat_ids, contact_name, enc, created_at, new_badge_updated_at, new_badge_seen_at, status_action_token FROM friends_old");
                    gVar.j2("DROP TABLE friends_old");
                    gVar.j2("ALTER TABLE block_friends RENAME TO block_friends_old");
                    gVar.j2("CREATE TABLE block_friends (\n    user_id INTEGER PRIMARY KEY NOT NULL,\n    nickname TEXT,\n    profile_image_url TEXT,\n    block_type INTEGER,\n    friend_type INTEGER\n)");
                    gVar.j2("INSERT INTO block_friends (user_id, nickname, profile_image_url, block_type, friend_type) SELECT id, nickname, profile_image_url, block_type, friend_type FROM block_friends_old");
                    gVar.j2("DROP TABLE block_friends_old");
                    gVar.j2("DROP INDEX IF EXISTS s2_event_index1");
                    Map<String, Column> mapA = z5.g.a(gVar, "s2_events");
                    Column column4 = mapA.get("page_id");
                    if (column4 == null || column4.getAffinity() != 2 || (column3 = mapA.get("action_id")) == null || column3.getAffinity() != 3) {
                        gVar.j2("ALTER TABLE s2_events RENAME TO s2_events_old");
                        gVar.j2("CREATE TABLE s2_events (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    date TEXT,\n    page_id TEXT,\n    action_id INTEGER,\n    metadata TEXT,\n    time_stamp INTEGER NOT NULL DEFAULT 0\n)");
                        gVar.j2("INSERT INTO s2_events (_id, date, page_id, action_id, metadata, time_stamp) SELECT _id, date, page_id, action_id, metadata, time_stamp FROM s2_events_old");
                        gVar.j2("DROP TABLE s2_events_old");
                    }
                    Map<String, Column> mapA2 = z5.g.a(gVar, "music_playlist");
                    Column column5 = mapA2.get("song_order");
                    if ((column5 != null && !column5.getNotNull()) || ((column = mapA2.get("create_at")) != null && !column.getNotNull())) {
                        gVar.j2("ALTER TABLE music_playlist RENAME TO music_playlist_old");
                        gVar.j2("CREATE TABLE music_playlist (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    song_id TEXT NOT NULL,\n    song_name TEXT,\n    song_url TEXT,\n    duration INTEGER,\n    album_id TEXT,\n    album_name TEXT,\n    album_thumbnail_url TEXT,\n    album_url TEXT,\n    artist_id TEXT,\n    artist_name TEXT,\n    adult INTEGER,\n    song_cache TEXT,\n    song_file_length INTEGER,\n    song_order INTEGER NOT NULL,\n    create_at INTEGER NOT NULL DEFAULT 0,\n    play_count INTEGER,\n    menu_id TEXT,\n    v TEXT\n)");
                        gVar.j2("INSERT INTO music_playlist (_id, song_id, song_name, song_url, duration, album_id, album_name, album_thumbnail_url, album_url, artist_id, artist_name, adult, song_cache, song_file_length, song_order, create_at, play_count, menu_id, v) SELECT _id, song_id, song_name, song_url, duration, album_id, album_name, album_thumbnail_url, album_url, artist_id, artist_name, adult, song_cache, song_file_length, song_order, create_at, play_count, menu_id, v FROM music_playlist_old");
                        gVar.j2("DROP TABLE music_playlist_old");
                    }
                    Map<String, Column> mapA3 = z5.g.a(gVar, "music_media_archive");
                    Column column6 = mapA3.get("chat_room_id");
                    if ((column6 != null && !column6.getNotNull()) || ((column2 = mapA3.get("create_at")) != null && !column2.getNotNull())) {
                        gVar.j2("DROP INDEX IF EXISTS music_media_archive_index1");
                        gVar.j2("ALTER TABLE music_media_archive RENAME TO music_media_archive_old");
                        gVar.j2("CREATE TABLE music_media_archive (\n    chat_id INTEGER PRIMARY KEY,\n    chat_room_id INTEGER NOT NULL,\n    type INTEGER,\n    create_at INTEGER NOT NULL DEFAULT 0,\n    content_type TEXT,\n    content_id TEXT,\n    title TEXT,\n    description TEXT,\n    image_url TEXT,\n    v TEXT\n)");
                        gVar.j2("CREATE UNIQUE INDEX music_media_archive_index1 ON music_media_archive(chat_room_id, chat_id)");
                        gVar.j2("INSERT OR REPLACE INTO music_media_archive (chat_id, chat_room_id, type, create_at, content_type, content_id, title, description, image_url, v) SELECT chat_id, chat_room_id, type, create_at, content_type, content_id, title, description, image_url, v FROM music_media_archive_old");
                        gVar.j2("DROP TABLE music_media_archive_old");
                    }
                    Column column7 = z5.g.a(gVar, "plusfriend_add_info").get("uuid");
                    if (column7 != null && !column7.getNotNull()) {
                        gVar.j2("ALTER TABLE plusfriend_add_info RENAME TO plusfriend_add_info_old");
                        gVar.j2("CREATE TABLE plusfriend_add_info (\n    uuid TEXT PRIMARY KEY NOT NULL,\n\tprofile_id TEXT,\n\tclick_id TEXT,\n\tad_service_id TEXT,\n\ttime_stamp INTEGER NOT NULL DEFAULT 0,\n\tv TEXT\n)");
                        gVar.j2("INSERT INTO plusfriend_add_info (uuid, profile_id, click_id, ad_service_id, time_stamp, v) SELECT uuid, profile_id, click_id, ad_service_id, time_stamp, v FROM plusfriend_add_info_old WHERE uuid IS NOT NULL");
                        gVar.j2("DROP TABLE plusfriend_add_info_old");
                    }
                    Map<String, Column> mapA4 = z5.g.a(gVar, "item");
                    Set setJ = A.j(new String[]{"id", "category", "set_order", "enc", "v"});
                    if (Intrinsics.e(mapA4.keySet(), setJ)) {
                        Column column8 = mapA4.get("id");
                        if (column8 != null && !column8.getNotNull()) {
                            gVar.j2("ALTER TABLE item RENAME TO item_old");
                            gVar.j2("CREATE TABLE item (\n    id TEXT PRIMARY KEY NOT NULL,\n    category INTEGER NOT NULL,\n    set_order INTEGER,\n    enc INTEGER,\n    v TEXT\n)");
                            Set set = setJ;
                            gVar.j2("INSERT INTO item (" + CollectionsKt.joinToString$default(set, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + ") SELECT " + CollectionsKt.joinToString$default(set, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + " FROM item_old WHERE id IS NOT NULL");
                            gVar.j2("DROP TABLE item_old");
                        }
                    } else {
                        gVar.j2("DROP TABLE item");
                        gVar.j2("CREATE TABLE item (\n    id TEXT PRIMARY KEY NOT NULL,\n    category INTEGER NOT NULL,\n    set_order INTEGER,\n    enc INTEGER,\n    v TEXT\n)");
                    }
                    if (!Intrinsics.e(z5.g.a(gVar, "item_resource").keySet(), A.j(new String[]{"_id", "item_category", "item_id", "enc", "v"}))) {
                        gVar.j2("DROP TABLE item_resource");
                        gVar.j2("CREATE TABLE item_resource (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    item_category INTEGER NOT NULL,\n    item_id TEXT NOT NULL,\n    enc INTEGER,\n    v TEXT\n)");
                    }
                    Column column9 = z5.g.a(gVar, "open_profile").get("link_member_type");
                    if (column9 != null && !column9.getNotNull()) {
                        gVar.j2("DROP INDEX IF EXISTS open_profile_index1");
                        gVar.j2("ALTER TABLE open_profile RENAME TO open_profile_old");
                        gVar.j2("CREATE TABLE open_profile (\n    link_id INTEGER PRIMARY KEY,\n    user_id INTEGER NOT NULL,\n    profile_type INTEGER NOT NULL,\n    link_member_type INTEGER NOT NULL,\n    nickname TEXT,\n    profile_image_url TEXT,\n    f_profile_image_url TEXT,\n    o_profile_image_url TEXT,\n    token INTEGER DEFAULT 0,\n    profile_link_id INTEGER DEFAULT 0,\n    privilege INTEGER DEFAULT 0,\n    v TEXT\n)");
                        gVar.j2("CREATE INDEX open_profile_index1 ON open_profile(link_id)");
                        gVar.j2("INSERT INTO open_profile (link_id, user_id, profile_type, link_member_type, nickname, profile_image_url, f_profile_image_url, o_profile_image_url, token, profile_link_id, privilege, v) SELECT link_id, user_id, profile_type, link_member_type, nickname, profile_image_url, f_profile_image_url, o_profile_image_url, token, profile_link_id, privilege, v FROM open_profile_old");
                        gVar.j2("DROP TABLE open_profile_old");
                    }
                    return Unit.a;
                } finally {
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit D0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(music_media_archive)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE music_media_archive ADD adult INTEGER DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "adult")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(music_media_archive)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE music_media_archive ADD thumbnails TEXT");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "thumbnails")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                cursorX3 = gVar.X3("PRAGMA table_info(music_media_archive)");
                try {
                    int columnIndex3 = cursorX3.getColumnIndex("name");
                    while (true) {
                        if (!cursorX3.moveToNext()) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            gVar.j2("ALTER TABLE music_media_archive ADD song_count INTEGER DEFAULT 0");
                            break;
                        }
                        if (Intrinsics.e(cursorX3.getString(columnIndex3), "song_count")) {
                            CloseableKt.a(cursorX3, (Throwable) null);
                            break;
                        }
                    }
                    cursorX3 = gVar.X3("PRAGMA table_info(music_media_archive)");
                    try {
                        int columnIndex4 = cursorX3.getColumnIndex("name");
                        while (true) {
                            if (!cursorX3.moveToNext()) {
                                CloseableKt.a(cursorX3, (Throwable) null);
                                gVar.j2("ALTER TABLE music_media_archive ADD release_date TEXT");
                                break;
                            }
                            if (Intrinsics.e(cursorX3.getString(columnIndex4), "release_date")) {
                                CloseableKt.a(cursorX3, (Throwable) null);
                                break;
                            }
                        }
                        return Unit.a;
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit E0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS chat_logs_favorite");
        gVar.j2("DROP INDEX IF EXISTS chat_logs_favorite_index1");
        gVar.j2("DROP INDEX IF EXISTS chat_logs_favorite_index2");
        gVar.j2("CREATE TABLE chat_logs_favorite (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    id INTEGER NOT NULL,\n    type INTEGER,\n    chat_id INTEGER NOT NULL,\n    user_id INTEGER,\n    created_at INTEGER\n)");
        gVar.j2("CREATE UNIQUE INDEX chat_logs_favorite_index1 ON chat_logs_favorite(chat_id, id)");
        gVar.j2("CREATE INDEX chat_logs_favorite_index2 ON chat_logs_favorite(chat_id, type)");
        return Unit.a;
    }

    public static final Unit F0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS music_history");
        gVar.j2("CREATE TABLE music_history (\n    song_id TEXT PRIMARY KEY NOT NULL,\n    song_name TEXT,\n    song_url TEXT,\n    duration INTEGER,\n    album_id TEXT,\n    album_name TEXT,\n    album_thumbnail_url TEXT,\n    album_url TEXT,\n    artist_id TEXT,\n    artist_name TEXT,\n    adult INTEGER,\n    song_cache TEXT,\n    song_file_length INTEGER,\n    song_order INTEGER NOT NULL,\n    create_at INTEGER NOT NULL DEFAULT 0,\n    play_count INTEGER,\n    menu_id TEXT,\n    v TEXT,\n    _id INTEGER DEFAULT 0\n)");
        gVar.j2("DROP TABLE IF EXISTS keyword_log");
        gVar.j2("CREATE TABLE keyword_log (\n    id INTEGER PRIMARY KEY NOT NULL,\n    chat_id INTEGER NOT NULL,\n    created_at INTEGER NOT NULL,\n    protected INTEGER NOT NULL DEFAULT 0\n)");
        return Unit.a;
    }

    public static final Unit G0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS inapp_browser_url");
        gVar.j2("CREATE TABLE inapp_browser_url (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    title TEXT,\n    url TEXT NOT NULL,\n    created_at INTEGER,\n    v TEXT\n)");
        gVar.j2("CREATE INDEX IF NOT EXISTS inapp_browser_url_index1 ON inapp_browser_url(created_at)");
        return Unit.a;
    }

    public static final Unit H0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS openlink_post_chatlog");
        gVar.j2("DROP INDEX IF EXISTS openlink_post_chatlog_index1");
        gVar.j2("DROP INDEX IF EXISTS openlink_post_chatlog_index2");
        gVar.j2("CREATE TABLE openlink_post_chatlog (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    id INTEGER NOT NULL,\n    chat_id INTEGER NOT NULL,\n    created_at INTEGER,\n    deleted_at INTEGER DEFAULT 0\n)");
        gVar.j2("CREATE UNIQUE INDEX openlink_post_chatlog_index1 ON openlink_post_chatlog(chat_id, id)");
        gVar.j2("CREATE INDEX openlink_post_chatlog_index2 ON openlink_post_chatlog(chat_id, created_at)");
        f.a.y4(0);
        return Unit.a;
    }

    public static final Unit I0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS music_recently_playlist");
        gVar.j2("CREATE TABLE music_recent_playlist (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    title TEXT NOT NULL,\n    writer TEXT NOT NULL,\n    thumbnails TEXT NOT NULL,\n    song_count INTEGER NOT NULL,\n    song_ids TEXT NOT NULL,\n    created_at INTEGER NOT NULL\n)");
        return Unit.a;
    }

    public static final Unit J0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS file_path");
        gVar.j2("CREATE TABLE file_path (\n    token TEXT PRIMARY KEY NOT NULL,\n    name TEXT NOT NULL,\n    path TEXT NOT NULL,\n    v TEXT\n)");
        return Unit.a;
    }

    public static final Unit K0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS grouping");
        return Unit.a;
    }

    public static final Unit L0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS emoticon_keyword_dictionary");
        gVar.j2("CREATE TABLE emoticon_keyword_dictionary (\n   keyword_id INTEGER PRIMARY KEY NOT NULL,\n   matching_texts TEXT NOT NULL,\n   hint_icon TEXT,\n   v TEXT\n)");
        return Unit.a;
    }

    public static final Unit M0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS favorite_emoticons");
        gVar.j2("CREATE TABLE favorite_emoticons (\n    item_id TEXT NOT NULL,\n    emot_idx INTEGER NOT NULL,\n    item_resource TEXT,\n    v TEXT,\n    PRIMARY KEY (item_id, emot_idx)\n)");
        gVar.j2("CREATE TABLE openchat_bot_command (\n    id TEXT PRIMARY KEY NOT NULL,\n    bot_id INTEGER NOT NULL,\n    chat_id INTEGER NOT NULL,\n    link_id INTEGER NOT NULL,\n    name TEXT NOT NULL,\n    description TEXT,\n    revision INTEGER NOT NULL,\n    updated_at INTEGER NOT NULL\n)");
        gVar.j2("CREATE INDEX openchat_bot_command_index1 ON openchat_bot_command(chat_id, bot_id)");
        return Unit.a;
    }

    public static final Unit N0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS chat_log_bookmark");
        gVar.j2("CREATE TABLE chat_log_bookmark (\n    chat_id INTEGER PRIMARY KEY NOT NULL,\n    chat_log_id INTEGER NOT NULL,\n    chat_message_type INTEGER NOT NULL\n)");
        return Unit.a;
    }

    public static final Unit O0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS chat_log_meta (\n    log_id INTEGER PRIMARY KEY NOT NULL DEFAULT 0,\n    chat_id INTEGER NOT NULL DEFAULT 0,\n    link_id INTEGER NOT NULL DEFAULT 0,\n    content TEXT NOT NULL,\n    revision INTEGER NOT NULL DEFAULT 0\n)");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS chat_log_meta_index1 ON chat_log_meta(chat_id, log_id)");
        gVar.j2("CREATE INDEX IF NOT EXISTS chat_log_meta_index2 ON chat_log_meta(chat_id, revision)");
        return Unit.a;
    }

    public static final Unit P0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP INDEX IF EXISTS friends_index8");
        gVar.j2("CREATE INDEX friends_index8 ON friends(account_id)");
        return Unit.a;
    }

    public static final Unit Q0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("ALTER TABLE emoticon_keyword_dictionary ADD keyword TEXT NOT NULL DEFAULT \"\"");
        t.C().getStoreManager().l();
        return Unit.a;
    }

    public static final Unit R0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("ALTER TABLE chat_log_bookmark RENAME TO chat_logs_bookmark_old");
        gVar.j2("    CREATE TABLE IF NOT EXISTS chat_log_bookmarks (\n        bookmark_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n        chat_id INTEGER NOT NULL,\n        chat_log_id INTEGER NOT NULL,\n        chat_message_type INTEGER NOT NULL,\n        bookmark_memo TEXT DEFAULT NULL\n)");
        gVar.j2("INSERT INTO chat_log_bookmarks (chat_id, chat_log_id, chat_message_type)  \nSELECT * FROM chat_logs_bookmark_old");
        gVar.j2("DROP TABLE IF EXISTS chat_logs_bookmark_old");
        return Unit.a;
    }

    public static final Unit S0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS call_log");
        gVar.j2("    CREATE TABLE IF NOT EXISTS call_log (\n        call_log_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n        chat_room_id INTEGER NOT NULL,\n        call_nested_count INTEGER NOT NULL,\n        last_call_type TEXT NOT NULL,\n        is_my_chat_log INTEGER NOT NULL,\n        last_call_time INTEGER NOT NULL\n)");
        return Unit.a;
    }

    public static final Unit T0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS handy_keyword_dictionary");
        gVar.j2("CREATE TABLE handy_keyword_dictionary (\n   id INTEGER PRIMARY KEY NOT NULL,\n   keyword TEXT NOT NULL,\n   category TEXT NOT NULL\n)");
        gVar.j2("DROP TABLE IF EXISTS handy_keyword_boosting_collection");
        gVar.j2("CREATE TABLE handy_keyword_boosting_collection (\n   category TEXT PRIMARY KEY NOT NULL,\n   boosting_collection TEXT NOT NULL\n)");
        gVar.j2("DROP TABLE IF EXISTS handy_keyword_log");
        gVar.j2("CREATE TABLE handy_keyword_log (\n   _id INTEGER PRIMARY KEY NOT NULL,\n   timestamp INTEGER NOT NULL,\n   keyword TEXT NOT NULL,\n   boostingCollection TEXT NOT NULL,\n   metadata TEXT NOT NULL\n)");
        return Unit.a;
    }

    public static final Unit U0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE INDEX IF NOT EXISTS handy_keyword_dictionary_index1 ON handy_keyword_dictionary(keyword)");
        return Unit.a;
    }

    public static final Unit V0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS geo_location_log");
        gVar.j2("CREATE TABLE geo_location_log (\n   _id INTEGER PRIMARY KEY NOT NULL,\n   usedAt INTEGER NOT NULL,\n   osVersion TEXT NOT NULL,\n   purpose TEXT NOT NULL\n)");
        return Unit.a;
    }

    public static final Unit W0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("ALTER TABLE emoticon_keyword_dictionary ADD related_ids TEXT NOT NULL DEFAULT \"\"");
        t.C().getStoreManager().l();
        return Unit.a;
    }

    public static final Unit X0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS openlink_post_chatlog");
        gVar.j2("DROP INDEX IF EXISTS openlink_post_chatlog_index1");
        gVar.j2("DROP INDEX IF EXISTS openlink_post_chatlog_index2");
        return Unit.a;
    }

    public static final Unit Y0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS handy_keyword_dictionary");
        gVar.j2("DROP TABLE IF EXISTS handy_keyword_boosting_collection");
        gVar.j2("DROP TABLE IF EXISTS handy_keyword_log");
        return Unit.a;
    }

    public static final Unit Z0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS music_media_archive");
        return Unit.a;
    }

    public static final Unit a1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD access_permit TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "access_permit")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit b1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS chat_logs_favorite");
        gVar.j2("CREATE TABLE IF NOT EXISTS recent_sent_file (\n                messageId INTEGER NOT NULL,  \n                thumbnail BLOB NOT NULL,\n                chat_log__id INTEGER,\n                chat_log_id INTEGER NOT NULL,\n                chat_log_type INTEGER,\n                chat_log_chat_id INTEGER NOT NULL,\n                chat_log_user_id INTEGER ,\n                chat_log_message TEXT ,\n                chat_log_attachment TEXT ,\n                chat_log_created_at INTEGER,\n                chat_log_deleted_at INTEGER,\n                chat_log_client_message_id INTEGER,\n                chat_log_prev_id INTEGER,\n                chat_log_referer INTEGER,\n                chat_log_supplement TEXT,\n                chat_log_v TEXT,\n                PRIMARY KEY(`messageId`)\n            )");
        return Unit.a;
    }

    public static final Unit c1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS recent_sent_file");
        gVar.j2("CREATE TABLE IF NOT EXISTS recent_sent_file (\n                messageId INTEGER NOT NULL,  \n                thumbnail BLOB,\n                chat_log__id INTEGER,\n                chat_log_id INTEGER NOT NULL,\n                chat_log_type INTEGER,\n                chat_log_chat_id INTEGER NOT NULL,\n                chat_log_user_id INTEGER ,\n                chat_log_message TEXT ,\n                chat_log_attachment TEXT ,\n                chat_log_created_at INTEGER,\n                chat_log_deleted_at INTEGER,\n                chat_log_client_message_id INTEGER,\n                chat_log_prev_id INTEGER,\n                chat_log_referer INTEGER,\n                chat_log_supplement TEXT,\n                chat_log_v TEXT,\n                PRIMARY KEY(`messageId`)\n            )");
        return Unit.a;
    }

    public static final Unit d1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("ALTER TABLE recently_emoticons ADD item_category INTEGER NOT NULL DEFAULT 0");
        return Unit.a;
    }

    public static final Unit e1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS recent_sent_file_new (\n                messageId INTEGER NOT NULL,  \n                chat_log__id INTEGER,\n                chat_log_id INTEGER NOT NULL,\n                chat_log_type INTEGER,\n                chat_log_chat_id INTEGER NOT NULL,\n                chat_log_user_id INTEGER ,\n                chat_log_message TEXT ,\n                chat_log_attachment TEXT ,\n                chat_log_created_at INTEGER,\n                chat_log_deleted_at INTEGER,\n                chat_log_client_message_id INTEGER,\n                chat_log_prev_id INTEGER,\n                chat_log_referer INTEGER,\n                chat_log_supplement TEXT,\n                chat_log_v TEXT,\n                PRIMARY KEY(`messageId`)\n            )");
        gVar.j2("INSERT INTO recent_sent_file_new (\n                messageId,  \n                chat_log__id,\n                chat_log_id,\n                chat_log_type,\n                chat_log_chat_id,\n                chat_log_user_id,\n                chat_log_message,\n                chat_log_attachment,\n                chat_log_created_at,\n                chat_log_deleted_at,\n                chat_log_client_message_id,\n                chat_log_prev_id,\n                chat_log_referer,\n                chat_log_supplement,\n                chat_log_v)\n                SELECT messageId,  \n                chat_log__id,\n                chat_log_id,\n                chat_log_type,\n                chat_log_chat_id,\n                chat_log_user_id,\n                chat_log_message,\n                chat_log_attachment,\n                chat_log_created_at,\n                chat_log_deleted_at,\n                chat_log_client_message_id,\n                chat_log_prev_id,\n                chat_log_referer,\n                chat_log_supplement,\n                chat_log_v FROM recent_sent_file");
        gVar.j2("DROP TABLE recent_sent_file");
        gVar.j2("ALTER TABLE recent_sent_file_new RENAME TO recent_sent_file");
        return Unit.a;
    }

    public static final Unit f1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("UPDATE friends SET access_permit = NULL");
        return Unit.a;
    }

    public static final Unit g1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS tch_chat_log_meta (\n                chat_log_id INTEGER PRIMARY KEY NOT NULL DEFAULT 0,\n                type TEXT NOT NULL DEFAULT '',\n                service_id TEXT NOT NULL DEFAULT '',\n                message_id INTEGER NOT NULL DEFAULT 0,\n                need_refresh INTEGER NOT NULL DEFAULT 1,\n                value TEXT NOT NULL\n            )");
        return Unit.a;
    }

    public static final Unit h1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD suspected_impostor INTEGER DEFAULT 0 NOT NULL");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "suspected_impostor")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(block_friends)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE block_friends ADD suspected_impostor INTEGER");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "suspected_impostor")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit i1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS open_chat_member (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    link_id INTEGER NOT NULL,\n    user_id INTEGER NOT NULL,\n    type INTEGER NOT NULL,\n    profile_type INTEGER,\n    link_member_type INTEGER NOT NULL,\n    nickname TEXT,\n    profile_image_url TEXT,\n    full_profile_image_url TEXT,\n    original_profile_image_url TEXT,\n    involved_chat_id INTEGER NOT NULL,\n    profile_link_id INTEGER,\n    privilege INTEGER,\n    report INTEGER NOT NULL,\n    enc INTEGER NOT NULL DEFAULT 0\n);");
        gVar.j2("CREATE INDEX IF NOT EXISTS open_chat_member_index1 ON open_chat_member(user_id);");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS open_chat_member_index2 ON open_chat_member(user_id, link_id);");
        gVar.j2("CREATE INDEX IF NOT EXISTS open_chat_member_index3 ON open_chat_member(involved_chat_id);");
        return Unit.a;
    }

    public static final Unit j1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS recommended_friends (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    user_id INTEGER NOT NULL,\n    nick_name TEXT,\n    profile_image_url TEXT,\n    full_profile_image_url TEXT,\n    original_profile_image_url TEXT,\n    type INTEGER NOT NULL,\n    phone_number TEXT,\n    status_message TEXT,\n    uuid TEXT,\n    account_id INTEGER,\n    user_type INTEGER NOT NULL,\n    ext TEXT,\n    screen_token INTEGER NOT NULL,\n    suspended INTEGER,\n    direct_chat_id INTEGER NOT NULL,\n    access_permit TEXT,\n    hidden INTEGER,\n    suspected_impostor INTEGER NOT NULL,\n    enc INTEGER DEFAULT 0\n);");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS recommended_friends_index1 ON recommended_friends(user_id);");
        return Unit.a;
    }

    public static final Unit k1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS tch_chat_log_side (\n    chat_id INTEGER NOT NULL,\n    chat_log_id INTEGER NOT NULL,\n    type TEXT NOT NULL,\n    seq INTEGER DEFAULT 0 NOT NULL,\n    contents TEXT NOT NULL,\n    major_version INTEGER DEFAULT 0 NOT NULL,\n    minor_version INTEGER DEFAULT 0 NOT NULL,\n    patch_version INTEGER DEFAULT 0 NOT NULL,\n    created_at INTEGER NOT NULL,\n    PRIMARY KEY(`chat_id`, `chat_log_id`, `type`, `seq`)\n);");
        gVar.j2("CREATE INDEX IF NOT EXISTS tch_chat_log_side_index1 ON tch_chat_log_side(chat_id, created_at, major_version, minor_version, patch_version);");
        return Unit.a;
    }

    public static final Unit l1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(tch_chat_log_side)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE tch_chat_log_side ADD is_adult INTEGER DEFAULT 0 NOT NULL");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "is_adult")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit m1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(plusfriend_add_info)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE plusfriend_add_info ADD track_id TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "track_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit n0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS url_log (\n    chat_id INTEGER PRIMARY KEY,\n    chat_room_id INTEGER,\n    type INTEGER,\n    url TEXT,\n    title TEXT,\n    description TEXT,\n    image_url TEXT,\n    created_at INTEGER,\n    suspected INTEGER DEFAULT 0,\n    user_id INTEGER,\n    scrap_status INTEGER DEFAULT 0\n)");
        gVar.j2("CREATE INDEX url_log_index1 ON url_log(chat_room_id)");
        return Unit.a;
    }

    public static final Unit n1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS quick_view");
        gVar.j2("CREATE TABLE quick_view (\n    id INTEGER PRIMARY KEY NOT NULL,\n    chat_room_id INTEGER NOT NULL,\n    created_at INTEGER NOT NULL,\n    deleted_at INTEGER NOT NULL,\n    read_at INTEGER NOT NULL,\n    is_all_deleted INTEGER NOT NULL DEFAULT 0\n)");
        return Unit.a;
    }

    public static final Unit o0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS item");
        gVar.j2("DROP TABLE IF EXISTS item_resource");
        gVar.j2("CREATE TABLE IF NOT EXISTS item (\n    id TEXT PRIMARY KEY,\n    category INTEGER NOT NULL,\n    set_order INTEGER,\n    enc INTEGER,\n    v TEXT\n)");
        gVar.j2("CREATE TABLE IF NOT EXISTS item_resource (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    item_category INTEGER NOT NULL,\n    item_id TEXT NOT NULL,\n    enc INTEGER,\n    v TEXT\n)");
        return Unit.a;
    }

    public static final Unit o1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS emoticon_instant_keyword (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    kid INTEGER NOT NULL,\n    last_used_at INTEGER NOT NULL,\n    use_count INTEGER NOT NULL DEFAULT 1,\n    v TEXT\n)");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS emoticon_instant_keyword_index1 ON emoticon_instant_keyword(kid)");
        return Unit.a;
    }

    public static final Unit p0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("UPDATE friends SET user_type = 0 WHERE user_type = 3");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(open_link)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE open_link ADD searchable INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "searchable")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(open_link)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE open_link ADD description TEXT");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "description")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                gVar.j2("UPDATE open_link SET token = 0");
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit p1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS expiring_media_alarm_logs (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    control_policy_n INTEGER NOT NULL,\n    control_policy_d INTEGER NOT NULL,\n    control_policy_e INTEGER NOT NULL,\n    control_policy_h INTEGER NOT NULL,\n    control_policy_m INTEGER NOT NULL,\n    created_at INTEGER NOT NULL,\n    is_read INTEGER NOT NULL DEFAULT 0\n)");
        gVar.j2("CREATE INDEX IF NOT EXISTS index_expiring_media_alarm_logs_created_at \nON expiring_media_alarm_logs (created_at DESC)");
        gVar.j2("CREATE TABLE IF NOT EXISTS expiring_media_alarm_log_chat_log_mapper (\n    alarm_log_id INTEGER NOT NULL,\n    chat_log_id INTEGER NOT NULL,\n    kage_token TEXT NOT NULL,\n    type TEXT NOT NULL,\n    chat_log_created_at INTEGER NOT NULL,\n    PRIMARY KEY(alarm_log_id, chat_log_id, kage_token),\n    FOREIGN KEY(alarm_log_id) REFERENCES expiring_media_alarm_logs(_id) \n        ON UPDATE NO ACTION ON DELETE CASCADE\n)");
        return Unit.a;
    }

    public static final Unit q0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD status_action_token INTEGER DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "status_action_token")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit q1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Set setJ = A.j(new String[]{"messageId", "chat_log__id", "chat_log_id", "chat_log_type", "chat_log_chat_id", "chat_log_user_id", "chat_log_message", "chat_log_attachment", "chat_log_created_at", "chat_log_deleted_at", "chat_log_client_message_id", "chat_log_prev_id", "chat_log_referer", "chat_log_supplement", "chat_log_v"});
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(recent_sent_file)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (cursorX3.moveToNext()) {
                String string = cursorX3.getString(columnIndex);
                Intrinsics.i(string, "getString(...)");
                linkedHashSet.add(string);
            }
            Set set = setJ;
            boolean z = true;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!linkedHashSet.contains((String) it.next())) {
                        z = false;
                        break;
                    }
                }
            }
            CloseableKt.a(cursorX3, (Throwable) null);
            if (!z) {
                gVar.j2("DROP TABLE IF EXISTS recent_sent_file");
                gVar.j2("CREATE TABLE IF NOT EXISTS recent_sent_file (\n                messageId INTEGER NOT NULL,  \n                chat_log__id INTEGER,\n                chat_log_id INTEGER NOT NULL,\n                chat_log_type INTEGER,\n                chat_log_chat_id INTEGER NOT NULL,\n                chat_log_user_id INTEGER,\n                chat_log_message TEXT,\n                chat_log_attachment TEXT,\n                chat_log_created_at INTEGER,\n                chat_log_deleted_at INTEGER,\n                chat_log_client_message_id INTEGER,\n                chat_log_prev_id INTEGER,\n                chat_log_referer INTEGER,\n                chat_log_supplement TEXT,\n                chat_log_v TEXT,\n                PRIMARY KEY(`messageId`)\n            )");
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit r0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS s2_events");
        gVar.j2("DROP INDEX IF EXISTS s2_event_index1");
        gVar.j2("CREATE TABLE s2_events (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    date TEXT,\n    page_id TEXT,\n    action_id INTEGER,\n    metadata TEXT,\n    time_stamp INTEGER NOT NULL DEFAULT 0\n)");
        return Unit.a;
    }

    public static final Unit r1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("ALTER TABLE recommended_friends ADD verified_creator INTEGER NOT NULL DEFAULT 0");
        return Unit.a;
    }

    public static final Unit s0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS plusfriend_add_info");
        gVar.j2("CREATE TABLE IF NOT EXISTS plusfriend_add_info (\n    uuid TEXT PRIMARY KEY NOT NULL,\n    profile_id TEXT,\n    click_id TEXT,\n    ad_service_id TEXT,\n    time_stamp INTEGER NOT NULL DEFAULT 0,\n    v TEXT\n)");
        return Unit.a;
    }

    public static final Unit s1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS keyword_log");
        return Unit.a;
    }

    public static final Unit t0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(block_friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE block_friends ADD block_type INTEGER DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "block_type")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit t1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("     CREATE TABLE IF NOT EXISTS url_log (\n         chat_id INTEGER,\n         chat_room_id INTEGER,\n         type INTEGER,\n         url TEXT,\n         title TEXT,\n         description TEXT,\n         image_url TEXT,\n         created_at INTEGER,\n         suspected INTEGER,\n         user_id INTEGER,\n         scrap_status INTEGER,\n         PRIMARY KEY(`chat_id`)\n)");
        return Unit.a;
    }

    public static final Unit u0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(open_profile)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE open_profile ADD profile_link_id INTEGER DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "profile_link_id")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit u1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS quick_view");
        return Unit.a;
    }

    public static final Unit v0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(open_profile)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE open_profile ADD link_member_type INTEGER NOT NULL DEFAULT 0");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "link_member_type")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            cursorX3 = gVar.X3("PRAGMA table_info(open_profile)");
            try {
                int columnIndex2 = cursorX3.getColumnIndex("name");
                while (true) {
                    if (!cursorX3.moveToNext()) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        gVar.j2("ALTER TABLE open_profile ADD privilege INTEGER DEFAULT 0");
                        break;
                    }
                    if (Intrinsics.e(cursorX3.getString(columnIndex2), "privilege")) {
                        CloseableKt.a(cursorX3, (Throwable) null);
                        break;
                    }
                }
                return Unit.a;
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final Unit v1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS tch_chat_log_side");
        return Unit.a;
    }

    public static final Unit w0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP TABLE IF EXISTS music_playlist");
        gVar.j2("CREATE TABLE music_playlist (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    song_id TEXT NOT NULL,\n    song_name TEXT,\n    song_url TEXT,\n    duration INTEGER,\n    album_id TEXT,\n    album_name TEXT,\n    album_thumbnail_url TEXT,\n    album_url TEXT,\n    artist_id TEXT,\n    artist_name TEXT,\n    adult INTEGER,\n    song_cache TEXT,\n    song_file_length INTEGER,\n    song_order INTEGER NOT NULL,\n    create_at INTEGER NOT NULL DEFAULT 0,\n    play_count INTEGER,\n    menu_id TEXT,\n    v TEXT\n)");
        gVar.j2("DROP TABLE IF EXISTS music_media_archive");
        gVar.j2("CREATE TABLE music_media_archive (\n    chat_id INTEGER PRIMARY KEY,\n    chat_room_id INTEGER NOT NULL,\n    type INTEGER,\n    create_at INTEGER NOT NULL DEFAULT 0,\n    content_type TEXT,\n    content_id TEXT,\n    title TEXT,\n    description TEXT,\n    image_url TEXT,\n    v TEXT\n)");
        return Unit.a;
    }

    public static final Unit w1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS chat_log_meta_new (\n    chat_id INTEGER NOT NULL DEFAULT 0,\n    log_id INTEGER NOT NULL DEFAULT 0,\n    type INTEGER NOT NULL DEFAULT 0,\n    link_id INTEGER NOT NULL DEFAULT 0,\n    content TEXT NOT NULL,\n    extra TEXT,\n    revision INTEGER NOT NULL DEFAULT 0,\n    extra_revision INTEGER NOT NULL DEFAULT 0,\n    PRIMARY KEY(chat_id, log_id, type)\n)");
        gVar.j2("INSERT INTO chat_log_meta_new (chat_id, log_id, type, link_id, content, extra, revision, extra_revision)\nSELECT chat_id, log_id, 0, link_id, content, NULL, revision, 0\nFROM chat_log_meta");
        gVar.j2("DROP INDEX IF EXISTS chat_log_meta_index1");
        gVar.j2("DROP INDEX IF EXISTS chat_log_meta_index2");
        gVar.j2("DROP TABLE IF EXISTS chat_log_meta");
        gVar.j2("ALTER TABLE chat_log_meta_new RENAME TO chat_log_meta");
        gVar.j2("CREATE INDEX chat_log_meta_index2 ON chat_log_meta(chat_id, revision)");
        return Unit.a;
    }

    public static final Unit x0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("DROP INDEX IF EXISTS music_media_archive_index");
        gVar.j2("CREATE UNIQUE INDEX IF NOT EXISTS music_media_archive_index1 on music_media_archive(chat_room_id, chat_id)");
        return Unit.a;
    }

    public static final Unit x1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS open_link (\n    id INTEGER PRIMARY KEY,\n    user_id INTEGER NOT NULL,\n    token INTEGER,\n    name TEXT,\n    url TEXT,\n    image_url TEXT,\n    type INTEGER DEFAULT 1,\n    member_limit INTEGER,\n    direct_chat_limit INTEGER,\n    active INTEGER DEFAULT 1,\n    expired INTEGER DEFAULT 0,\n    created_at INTEGER,\n    view_type INTEGER,\n    push_alert INTEGER DEFAULT 1,\n    icon_url TEXT,\n    v TEXT\n)");
        gVar.j2("CREATE INDEX IF NOT EXISTS open_link_index1 ON open_link(id)");
        gVar.j2("CREATE TABLE IF NOT EXISTS open_profile (\n    link_id INTEGER PRIMARY KEY,\n    user_id INTEGER NOT NULL,\n    profile_type INTEGER NOT NULL,\n    nickname TEXT,\n    profile_image_url TEXT,\n    f_profile_image_url TEXT,\n    o_profile_image_url TEXT,\n    token INTEGER DEFAULT 0,\n    v TEXT\n)");
        gVar.j2("CREATE INDEX IF NOT EXISTS open_profile_index1 ON open_profile(link_id)");
        return Unit.a;
    }

    public static final Unit y0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(music_media_archive)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE music_media_archive ADD v TEXT");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "v")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit y1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        gVar.j2("CREATE TABLE IF NOT EXISTS grouping (\n    grouping_id INTEGER PRIMARY KEY,\n    name TEXT,\n    image_url TEXT,\n    user_ids TEXT,\n    pos INTEGER,\n    v TEXT\n)");
        gVar.j2("CREATE INDEX IF NOT EXISTS grouping_index1 ON grouping(grouping_id)");
        return Unit.a;
    }

    public static final Unit z0(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(block_friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE block_friends ADD friend_type INTEGER");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "friend_type")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public static final Unit z1(g gVar) {
        Intrinsics.j(gVar, "$this$migration");
        Cursor cursorX3 = gVar.X3("PRAGMA table_info(friends)");
        try {
            int columnIndex = cursorX3.getColumnIndex("name");
            while (true) {
                if (!cursorX3.moveToNext()) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    gVar.j2("ALTER TABLE friends ADD purged INTEGER DEFAULT 0 NOT NULL");
                    break;
                }
                if (Intrinsics.e(cursorX3.getString(columnIndex), "purged")) {
                    CloseableKt.a(cursorX3, (Throwable) null);
                    break;
                }
            }
            return Unit.a;
        } finally {
        }
    }

    public final void B1(g database) {
        database.j2("CREATE TABLE IF NOT EXISTS friends (\n    _id INTEGER PRIMARY KEY AUTOINCREMENT,\n    contact_id INTEGER,\n    id INTEGER,\n    type INTEGER NOT NULL,\n    uuid TEXT,\n    phone_number TEXT NOT NULL,\n    raw_phone_number TEXT,\n    name TEXT NOT NULL,\n    phonetic_name TEXT,\n    profile_image_url TEXT,\n    full_profile_image_url TEXT,\n    original_profile_image_url TEXT,\n    status_message TEXT,\n    chat_id INTEGER NOT NULL,\n    brand_new INTEGER NOT NULL,\n    blocked INTEGER NOT NULL,\n    favorite INTEGER NOT NULL,\n    position INTEGER NOT NULL,\n    v TEXT,\n    board_v TEXT,\n    ext TEXT,\n    nick_name TEXT,\n    user_type INTEGER NOT NULL,\n    story_user_id INTEGER,\n    account_id INTEGER,\n    linked_services TEXT,\n    hidden INTEGER NOT NULL,\n    member_type INTEGER DEFAULT 0 NOT NULL, /* 1:Friend, 0:Not Freind */\n    involved_chat_ids TEXT,\n    contact_name TEXT,\n    enc INTEGER,\n    created_at INTEGER,\n    new_badge_updated_at INTEGER,\n    new_badge_seen_at INTEGER\n)");
        database.j2("CREATE UNIQUE INDEX IF NOT EXISTS friends_index1 ON friends(id)");
        database.j2("CREATE INDEX IF NOT EXISTS friends_index2 ON friends(name)");
        database.j2("CREATE INDEX IF NOT EXISTS friends_index3 ON friends(phone_number)");
        database.j2("CREATE INDEX IF NOT EXISTS friends_index4 ON friends(contact_id)");
        database.j2("CREATE INDEX IF NOT EXISTS friends_index5 ON friends(brand_new)");
        database.j2("CREATE INDEX IF NOT EXISTS friends_index6 ON friends(position)");
        database.j2("CREATE INDEX IF NOT EXISTS friends_index7 ON friends(member_type)");
        database.j2("CREATE TABLE IF NOT EXISTS recently_emoticons (\n    emoticon_id\tINTEGER PRIMARY KEY, /*item_resource._id or DefaultEmoticonRes*/\n    last_used_at\tINTEGER,\n    count_used\tINTEGER,\n    v TEXT,\n    item_id TEXT DEFAULT 0/*item.id*/\n)");
    }

    public final t5.b[] C1(Context context, String masterDatabaseName) {
        Intrinsics.j(context, "context");
        Intrinsics.j(masterDatabaseName, "masterDatabaseName");
        b bVar = new b(context, masterDatabaseName);
        C1403B c1403b = MIGRATION_2_3;
        return new t5.b[]{MIGRATION_1_2, c1403b, c1403b, bVar, MIGRATION_4_5, MIGRATION_5_6, MIGRATION_6_7, MIGRATION_7_8, MIGRATION_8_9, MIGRATION_9_10, MIGRATION_10_11, MIGRATION_11_12, MIGRATION_12_13, MIGRATION_13_14, MIGRATION_14_15, MIGRATION_15_16, MIGRATION_16_17, MIGRATION_17_18, MIGRATION_18_19, MIGRATION_19_20, MIGRATION_20_21, MIGRATION_21_22, MIGRATION_22_23, MIGRATION_23_24, MIGRATION_24_25, MIGRATION_25_26, MIGRATION_26_27, MIGRATION_27_28, MIGRATION_28_29, MIGRATION_29_30, MIGRATION_30_31, MIGRATION_31_32, MIGRATION_32_33, MIGRATION_33_34, MIGRATION_34_35, MIGRATION_35_36, MIGRATION_36_37, MIGRATION_37_38, MIGRATION_38_39, MIGRATION_39_40, MIGRATION_40_41, MIGRATION_41_42, MIGRATION_42_43, MIGRATION_43_44, MIGRATION_44_45, MIGRATION_45_46, MIGRATION_46_47, MIGRATION_47_48, MIGRATION_48_49, MIGRATION_49_50, MIGRATION_50_51, MIGRATION_51_52, MIGRATION_52_53, MIGRATION_53_54, MIGRATION_54_55, MIGRATION_55_56, MIGRATION_56_57, MIGRATION_57_58, MIGRATION_58_59, MIGRATION_59_60, MIGRATION_60_61, MIGRATION_61_62, MIGRATION_62_63, MIGRATION_63_64, MIGRATION_64_65, MIGRATION_65_66, MIGRATION_66_67, MIGRATION_67_68, MIGRATION_68_69, MIGRATION_69_70, MIGRATION_70_71, MIGRATION_71_72, MIGRATION_72_73, MIGRATION_73_74, MIGRATION_74_75, MIGRATION_75_76, MIGRATION_76_77, MIGRATION_77_78, MIGRATION_78_79};
    }
}
