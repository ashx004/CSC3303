import System.Environment (getArgs)

average :: [Int] -> Float -- float matches the precision shown in the assignment pdf  
average list =  (fromIntegral (foldl (+) 0 list)) / (fromIntegral $ length list)

formatList :: [Int] -> Int -> String -> String
formatList [] _ string = string ++ "]" -- list is shorter than 20 elements and we have hit the n'th element
formatList _ 20 string = string ++ ",...]" -- we have already added the `list !! 19` element, doesnt matter what is left
formatList (x:xs) n string -- recursive steps
    | n == 0 = formatList xs (n + 1) (string ++ show x)
    | otherwise = formatList xs (n + 1) (string ++ "," ++ show x)

generateNextList :: [Int] -> Int -> [Int]
generateNextList [] _  = [] -- 
generateNextList list@(x:xs) counter
    | (length list) == 1 = [counter, x]
    | x /= (head xs) = [counter, x] ++ (generateNextList xs 1) 
    | otherwise = generateNextList xs (counter + 1)

lookAndSay :: [Int] -> Int -> String
lookAndSay list count
    | count > 30 = ""
    | otherwise = (formatList list 0 "[") ++ " : " ++ (show $ average list) ++ "\n" ++ (lookAndSay nextList (count + 1))
        where nextList = generateNextList list 1 -- returns one huge string with all the information we need to see

runWithArgs :: [String] -> IO() -- can't do guard conditions in main, so i factored this out into its own function
runWithArgs args
    | (length args) > 0 = putStrLn $ lookAndSay (map read args :: [Int]) 1 -- converts args from [String] to [Int]
    | otherwise = putStrLn $ lookAndSay [1] 1

main :: IO()
main = do
    args <- getArgs
    runWithArgs args -- it can indeed be done in 35 lines