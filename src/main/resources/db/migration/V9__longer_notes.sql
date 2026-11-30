-- The domain caps notes in characters, and utf8mb4 spends up to four bytes on one: text holds
-- 65,535 bytes, too few for the cap at its widest, mediumtext 16 MB. The table's charset and
-- collation carry over, as they did for text.
alter table task
    modify notes mediumtext;
