/* ============================================================
   Hostel Complaint Management System — Frontend JS
   ============================================================ */

// ── Password visibility toggle ───────────────────────────────
function togglePassword(inputId, toggleEl) {
    const input = document.getElementById(inputId);
    if (!input) return;
    if (input.type === 'password') {
        input.type = 'text';
        toggleEl.textContent = '🙈';
    } else {
        input.type = 'password';
        toggleEl.textContent = '👁';
    }
}

// ── Registration role tabs ────────────────────────────────────
function switchRegRole(role) {
    const roles = ['student', 'staff', 'warden', 'admin'];
    roles.forEach(function (r) {
        const form = document.getElementById('form-' + r);
        const tab  = document.getElementById('tab-' + r);
        if (form) form.style.display = (r === role) ? 'flex' : 'none';
        if (tab)  tab.classList.toggle('tab-active', r === role);
    });
}

// ── Tab switching (admin/warden dashboards) ─────────────────────────
function showTab(tabId, btnEl) {
    document.querySelectorAll('.tab-panel').forEach(p => p.style.display = 'none');
    document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('tab-active'));
    const panel = document.getElementById(tabId);
    if (panel) panel.style.display = 'block';
    if (btnEl) btnEl.classList.add('tab-active');
}

// ── Auto-dismiss alerts ──────────────────────────────────────
document.addEventListener('DOMContentLoaded', function () {
    // Auto-hide success alerts after 4 seconds
    document.querySelectorAll('.alert-success').forEach(function (el) {
        setTimeout(function () {
            el.style.transition = 'opacity 0.5s';
            el.style.opacity = '0';
            setTimeout(function () { el.remove(); }, 500);
        }, 4000);
    });

    // Room number validation feedback (student registration form)
    const roomInput = document.getElementById('s-room');
    if (roomInput) {
        const checkRoom = function () {
            const existing = document.getElementById('roomValidationMsg');
            if (existing) existing.remove();
            const v = roomInput.value;
            if (!v) { roomInput.style.borderColor = ''; return; }
            const valid = /^[1-9][0-9]*$/.test(v);
            if (!valid) {
                const msg = document.createElement('span');
                msg.id = 'roomValidationMsg';
                msg.className = 'field-error';
                msg.textContent = 'Room number must be a positive number';
                const hint = roomInput.parentElement.querySelector('.form-hint');
                (hint ? hint : roomInput).after(msg);
                roomInput.style.borderColor = '#dc2626';
            } else {
                roomInput.style.borderColor = '#16a34a';
            }
        };
        roomInput.addEventListener('input', checkRoom);
        roomInput.addEventListener('blur', checkRoom);
    }

    // Password match check (all registration forms)
    [['s-pass','s-pass2'],['t-pass','t-pass2'],['w-pass','w-pass2'],['a-pass','a-pass2']].forEach(function (pair) {
        const pw = document.getElementById(pair[0]);
        const cf = document.getElementById(pair[1]);
        if (!pw || !cf) return;
        function checkMatch() {
            const group = cf.closest('.form-group');
            if (!group) return;
            const existing = group.querySelector('.js-error');
            if (existing) existing.remove();
            if (cf.value && pw.value !== cf.value) {
                const err = document.createElement('span');
                err.className = 'field-error js-error';
                err.textContent = 'Passwords do not match';
                group.appendChild(err);
            }
        }
        cf.addEventListener('input', checkMatch);
        pw.addEventListener('input', checkMatch);
    });
});

// ── Login: merge role + name into the hidden combined key ────
function combineLoginKey() {
    const roleEl = document.getElementById('loginRole');
    const nameEl = document.getElementById('loginName');
    const userEl = document.getElementById('username');
    if (!roleEl || !nameEl || !userEl) return false;
    const name = nameEl.value.trim();
    if (!roleEl.value || !name) return false;
    userEl.value = roleEl.value + '|' + name;
    return true;
}

// Role-aware login hint text
document.addEventListener('DOMContentLoaded', function () {
    const roleEl  = document.getElementById('loginRole');
    const nameEl = document.getElementById('loginName');
    const hintEl = document.getElementById('loginHint');
    if (roleEl && nameEl && hintEl) {
        const updateHint = function () {
            if (roleEl.value === 'STUDENT') {
                hintEl.textContent = 'Students log in with the college register number.';
                nameEl.placeholder  = 'Your register number, e.g. 44120055';
            } else {
                hintEl.textContent = 'Log in with the name you registered with.';
                nameEl.placeholder  = 'Your registered name';
            }
        };
        roleEl.addEventListener('change', updateHint);
        updateHint();
    }
});

// ── Confirm status update ────────────────────────────────────
document.addEventListener('DOMContentLoaded', function () {
    document.querySelectorAll('.status-update-form').forEach(function (form) {
        form.addEventListener('submit', function (e) {
            const select = form.querySelector('select[name="status"]');
            if (select && select.value === 'Resolved') {
                if (!confirm('Mark this complaint as Resolved?')) {
                    e.preventDefault();
                }
            }
        });
    });
});
