#!/usr/bin/env bash
# Compare an already fetched release mirror with the committed SDK package.
set -euo pipefail

if [[ $# -lt 2 || $# -gt 4 ]]; then
  echo "usage: scripts/check-mirror.sh go|php|swift /path/to/mirror [mirror-ref] [sdk-ref]" >&2
  exit 2
fi
language="$1"
mirror="$2"
mirror_ref="${3:-main}"
sdk_ref="${4:-HEAD}"
case "$language" in
  go|php|swift) ;;
  *) echo "unknown client: $language" >&2; exit 2 ;;
esac

root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
[[ "$(git -C "$root" cat-file -t "$sdk_ref:packages/$language")" == tree ]]
git -C "$mirror" cat-file -e "$mirror_ref^{tree}"

# The sync replaces any package .gitignore with the mirror template.
diff -u \
  <(git -C "$root" ls-tree -r "$sdk_ref:packages/$language" | awk -F '\t' '$2 != ".gitignore"') \
  <(git -C "$mirror" ls-tree -r "$mirror_ref" | awk -F '\t' '$2 != ".gitignore"')
expected="$(git -C "$root" rev-parse "$sdk_ref:scripts/mirror.gitignore")"
actual="$(git -C "$mirror" rev-parse "$mirror_ref:.gitignore")"
if [[ "$expected" != "$actual" ]]; then
  echo "release mirror .gitignore differs" >&2
  exit 1
fi

echo "opensms-$language matches $sdk_ref"
