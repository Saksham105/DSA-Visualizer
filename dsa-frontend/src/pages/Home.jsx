import { useState } from 'react'
import { motion, AnimatePresence } from 'framer-motion'
import ArrayIllustration from '../components/illustrations/ArrayIllustration.jsx'
import LinkedListIllustration from '../components/illustrations/LinkedListIllustration.jsx'
import StackIllustration from '../components/illustrations/StackIllustration.jsx'
import QueueIllustration from '../components/illustrations/QueueIllustration.jsx'
import HashSetIllustration from '../components/illustrations/HashSetIllustration.jsx'
import TreeMapIllustration from '../components/illustrations/TreeMapIllustration.jsx'

const STRUCTURES = [
  { id: 'arraylist', label: 'Array', number: 1, ready: true },
  { id: 'linkedlist', label: 'Linked List', number: 2, ready: true },
  { id: 'stack', label: 'Stack', number: 3, ready: true },
  { id: 'queue', label: 'Queue', number: 4, ready: true },
  { id: 'hashset', label: 'Hashing', number: 5, ready: true },
  { id: 'treemap', label: 'Tree', number: 6, ready: true },
]

export default function Home({ onSelect }) {
  const [showInfo, setShowInfo] = useState(true)

  return (
    <div className="mx-auto flex max-w-6xl flex-col gap-10 px-4 py-16 sm:px-8">
      <header className="flex flex-col gap-4">
        {/* App name is the clear visual anchor of the page */}
        <h1 className="font-mono text-5xl font-extrabold leading-none tracking-tight text-mist-100 sm:text-7xl">
          DSA-VISUALIZER
        </h1>

        <p className="font-mono text-xs uppercase tracking-widest text-cell-success">
          - imagination to reality
        </p>
      </header>
      
      <button
        onClick={() => setShowInfo(true)}
        className="mt-2 flex w-fit items-center gap-2 rounded-md border border-graphite-600
          bg-graphite-800 px-3 py-1.5 font-mono text-xs text-mist-300 transition-colors
          hover:border-cell-shift/60 hover:text-mist-100"
      >
        <span className="inline-flex h-4 w-4 items-center justify-center rounded-full border
          border-mist-400 text-[10px] font-bold">
          i
        </span>
        Info
      </button>

      <AnimatePresence>
        {showInfo && (
          <motion.div
            className="fixed inset-0 z-50 flex items-center justify-center bg-black/70 px-4 py-6"
            initial={{ opacity: 0 }}
            animate={{ opacity: 1 }}
            exit={{ opacity: 0 }}
            transition={{ duration: 0.5}}
            onClick={() => setShowInfo(false)}
          >
            <motion.div
              role="dialog"
              aria-modal="true"
              aria-labelledby="info-title"
              initial={{ opacity: 0, scale: 0.95, y: 12 }}
              animate={{ opacity: 1, scale: 1, y: 0 }}
              exit={{ opacity: 0, scale: 0.95, y: 12 }}
              transition={{ duration: 0.2 }}
              onClick={(e) => e.stopPropagation()}
              className="relative w-full max-w-2xl max-h-[85vh] overflow-y-auto
                rounded-xl border border-graphite-600 bg-graphite-900
                p-6 shadow-2xl sm:p-8"
            >
              {/* Close button */}
              <button
                onClick={() => setShowInfo(false)}
                aria-label="Close information"
                className="absolute right-5 top-5 flex h-8 w-8 items-center
                  justify-center rounded-md border border-graphite-600
                  text-mist-400 transition-colors hover:border-cell-shift
                  hover:text-mist-100"
              >
                <span className="text-xl leading-none">&times;</span>
              </button>

              {/* Heading */}
              <h2
                id="info-title"
                className="mb-2 font-mono text-xl font-bold tracking-wide
                  text-mist-100"
              >
                ABOUT DSA-VISUALIZER
              </h2>

              {/* Description */}
              <p className="mb-7 font-mono text-sm leading-relaxed text-mist-200">
                DSA-Visualizer is a learning application developed to help students
                visualize Data Structures in memory and understand how different
                operations affect their internal representation.
              </p>

              {/* Guide */}
              <h3 className="mb-3 font-mono text-sm font-bold uppercase
                tracking-widest text-cell-success">
                Guide
              </h3>

              <ol className="mb-8 list-inside list-decimal space-y-3
                font-mono text-sm leading-relaxed text-mist-200">
                <li>Select a Data Structure from the homepage.</li>
                <li>
                  Inside the visualization window, explore the memory model of
                  the selected Data Structure.
                </li>
                <li>
                  You can either use standard demonstration operations by
                  clicking the 'Use Default Operations' button, or create
                  your own custom operation sequence.
                </li>
                <li>
                  To create a custom sequence, select an operation from the
                  given list, enter its required arguments, and click
                  'Add to Queue'.
                </li>
                <li>
                  Once you have added the desired operations, click
                  'Execute' to analyze their execution.
                </li>
              </ol>

              {/* Developers */}
              <div className="border-t border-graphite-600 pt-5">
                <h3 className="mb-3 font-mono text-sm font-bold uppercase
                  tracking-widest text-cell-danger">
                  Developers
                </h3>

                <div className="space-y-0 font-mono text-sm text-cell-success">
                  <p>~ Saksham Ratnaparkhi</p>
                  <p>~ Kirti Dhangeji</p>
                </div>
              </div>
            </motion.div>
          </motion.div>
        )}
      </AnimatePresence>

      <section>
        <p className="mb-1 font-mono text-[14px] uppercase tracking-wide text-mist-400">
          Data Structures:-
        </p>
        <div className="grid grid-cols-2 gap-3">
          {STRUCTURES.map((s, i) => (
            <motion.button
              key={s.id}
              disabled={!s.ready}
              onClick={() => s.ready && onSelect(s.id)}
              initial={{ opacity: 0, y: 8 }}
              animate={{ opacity: 1, y: 0 }}
              transition={{ delay: 0.05, duration: 0.1 }}
              whileHover={s.ready ? { y: -2 } : undefined}
              className={`group relative flex flex-col items-start gap-3 rounded-lg border p-4 text-left
                transition-colors
                ${
                  s.ready
                    ? 'border-graphite-600 bg-graphite-800 hover:border-cell-success/60 cursor-pointer'
                    : 'border-graphite-700 bg-graphite-800/40 cursor-not-allowed'
                }`}
            >
              <div className="flex items-center gap-10">
                <span className="font-mono text-[11px] text-mist-400">
                  [{s.number}]
                </span>
                <span
                  className={`font-mono text-base font-semibold ${
                    s.ready ? 'text-mist-100' : 'text-mist-400'
                  }`}
                >
                  {s.label}
                </span>

                {s.id === 'arraylist' && <ArrayIllustration />}
                {s.id === 'linkedlist' && <LinkedListIllustration />}
                {s.id === 'stack' && <StackIllustration />}
                {s.id === 'queue' && <QueueIllustration />}
                {s.id === 'hashset' && <HashSetIllustration />}
                {s.id === 'treemap' && <TreeMapIllustration />}
              </div>
              {!s.ready && (
                <span className="font-mono text-[10px] uppercase tracking-wide text-mist-400">
                  coming soon
                </span>
              )}
              {s.ready && (
                <span className="absolute right-3 top-3 h-1.5 w-1.5 rounded-full bg-cell-success" />
              )}
            </motion.button>
          ))}
        </div>
      </section>
    </div>
  )
}
