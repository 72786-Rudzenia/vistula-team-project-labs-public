"""Summarize local Maven Surefire reports. Run outside the untrusted student sandbox."""
import csv
import pathlib
import sys
import xml.etree.ElementTree as ET

if len(sys.argv) != 2:
    raise SystemExit("Usage: python tools/summarize-tests.py PATH_TO_EXPORTED_REPORTS")
root = pathlib.Path(sys.argv[1])
writer = csv.writer(sys.stdout)
writer.writerow(["module", "class", "test", "result", "seconds"])
for path in sorted(root.rglob("TEST-*.xml")):
    if path.stat().st_size > 5_000_000:
        continue
    try:
        tree = ET.parse(path)
    except ET.ParseError:
        continue
    module = str(path.parent.parent.parent.relative_to(root)) if len(path.relative_to(root).parts) >= 4 else str(path.parent.relative_to(root))
    for case in tree.iter("testcase"):
        result = "error" if case.find("error") is not None else "failed" if case.find("failure") is not None else "skipped" if case.find("skipped") is not None else "passed"
        def safe(value):
            value = str(value)
            return "'" + value if value.startswith(("=", "+", "-", "@", "\t", "\r")) else value
        writer.writerow([safe(module),safe(case.get("classname","")),safe(case.get("name","")),result,safe(case.get("time",""))])
